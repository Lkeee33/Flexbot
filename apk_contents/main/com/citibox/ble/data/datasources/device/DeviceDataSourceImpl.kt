package com.citibox.ble.data.datasources.device

import android.annotation.SuppressLint
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothDevice.TRANSPORT_LE
import android.bluetooth.BluetoothGatt
import android.bluetooth.BluetoothGattCharacteristic
import android.bluetooth.BluetoothGattDescriptor
import android.bluetooth.BluetoothGattService
import android.bluetooth.BluetoothManager
import android.bluetooth.BluetoothProfile
import android.bluetooth.BluetoothStatusCodes
import android.content.Context
import android.os.Build
import com.citibox.ble.data.exceptions.BleExceptions
import com.citibox.ble.data.mappers.toBleType
import com.citibox.ble.data.mappers.toSource
import com.citibox.ble.models.ConnectionState
import com.citibox.ble.models.Priority
import com.citibox.ble.models.WriteType
import java.util.UUID
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.cancellable
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withTimeout

@SuppressLint("MissingPermission")
@Suppress("DEPRECATION")
internal class DeviceDataSourceImpl(
    private val mac: String,
    private val context: Context,
    private val bluetoothAdapter: BluetoothAdapter,
    private val logger: DeviceDataSourceLogger,
) : DeviceDataSource {

    @Volatile
    private var device: BluetoothDevice? = null

    @Volatile
    private var disconnectRequested = false

    private val guard = Mutex()

    private val gattCallback = DeviceGattCallback(mac, logger)

    override val state: StateFlow<ConnectionState> = gattCallback.connectionState

    override val mtu: Int
        get() = (gattCallback.currentMtu - MTU_HEADERS)
            .coerceAtLeast(1)
            .coerceAtMost(MTU_MAX_LENGTH)

    private val bluetoothManager =
        context.getSystemService(Context.BLUETOOTH_SERVICE) as BluetoothManager

    private fun BluetoothGatt.refresh(): Boolean = try {
        javaClass.getMethod("refresh").invoke(this) as? Boolean ?: false
    } catch (_: Exception) {
        false
    }

    private fun ensureBluetoothEnabled() {
        if (!bluetoothAdapter.isEnabled) {
            gattCallback.connectionState.value = ConnectionState.Disconnected
            val exception = BleExceptions.UnmetRequirementException("Bluetooth is not enabled")
            logger.log(BleEvent.ConnectionFailed(mac, exception))
            throw exception
        }
    }

    override suspend fun connect(timeout: Long) {
        val preWarmer = GattPreWarmer(
            context = context,
            device = bluetoothAdapter.getRemoteDevice(mac),
        )

        executeBleOperation(timeout + preWarmer.totalDelay) {
            logger.log(BleEvent.TryingToConnect(mac))

            ensureBluetoothEnabled()

            if (gattCallback.connectionState.value == ConnectionState.Connected) {
                logger.log(BleEvent.AlreadyConnected(mac))
                return@executeBleOperation
            }

            preWarmer.preWarm()

            var attemptIndex = 0

            while (true) {
                if (disconnectRequested) {
                    gattCallback.connectionState.value = ConnectionState.Disconnected
                    throw BleExceptions.NotConnectedException("Connection aborted: disconnect was called")
                }
                try {
                    attemptGattConnect(refreshCache = attemptIndex == 2)
                    break
                } catch (_: DeviceGattCallback.Gatt133Exception) {
                    if (attemptIndex >= RETRY_DELAYS.size) {
                        gattCallback.connectionState.value = ConnectionState.Disconnected
                        val exception = BleExceptions.UnmetRequirementException(
                            "Connection failed with GATT error 133 after ${RETRY_DELAYS.size} retries. Toggle Bluetooth OFF then ON.",
                        )
                        logger.log(BleEvent.ConnectionFailed(mac, exception))
                        throw exception
                    }
                    val delayMs = RETRY_DELAYS[attemptIndex]
                    logger.log(BleEvent.Connection133Retrying(mac, attemptIndex + 1, delayMs))
                    val gattRef = gattCallback.gatt
                    gattCallback.gatt = null
                    device = null
                    gattRef?.disconnect()
                    gattRef?.close()
                    delay(delayMs)
                    attemptIndex++
                }
            }

            gattCallback.currentMtu = requestMtu(MTU_REQUEST_LENGTH)
        }
    }

    private suspend fun attemptGattConnect(refreshCache: Boolean) {
        suspendCancellableCoroutine { cont ->
            gattCallback.connectionState.value = ConnectionState.Connecting
            logger.log(BleEvent.Connecting(mac))

            gattCallback.connectContinuation.set(cont)
            device = bluetoothAdapter.getRemoteDevice(mac)
            gattCallback.gatt = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                device?.connectGatt(context, false, gattCallback, TRANSPORT_LE)
            } else {
                device?.connectGatt(context, false, gattCallback)
            }
            if (refreshCache) {
                gattCallback.gatt?.refresh()
            }

            cont.invokeOnCancellation {
                gattCallback.gatt?.disconnect()
                gattCallback.gatt?.close()
                gattCallback.connectionState.value = ConnectionState.Disconnected
                gattCallback.connectContinuation.clearIfMatch(cont)
                gattCallback.gatt = null
                device = null
            }
        }
    }

    override suspend fun disconnect() {
        disconnectRequested = true
        try {
            guard.withLock {
                if (gattCallback.connectionState.value != ConnectionState.Disconnected) {
                    gattCallback.connectionState.value = ConnectionState.Disconnecting
                    gattCallback.cancelAllContinuations()

                    gattCallback.gatt?.disconnect()
                    gattCallback.gatt?.close()
                }
                gattCallback.gatt = null
                device = null
                gattCallback.connectionState.value = ConnectionState.Disconnected
            }
        } finally {
            disconnectRequested = false
        }
    }

    override suspend fun write(
        service: UUID,
        characteristic: UUID,
        data: ByteArray,
        writeType: WriteType,
        timeout: Long,
    ) = executeBleOperation(timeout) {
        suspendCancellableCoroutine { cont ->
            gattCallback.writeContinuation.set(cont)
            cont.invokeOnCancellation {
                gattCallback.writeContinuation.clearIfMatch(cont)
            }

            logger.log(BleEvent.WritingCharacteristic(mac, service, characteristic, data, writeType))
            val handlers = cont.connectionOrResumeWithException(service, characteristic).getOrElse {
                gattCallback.writeContinuation.clearIfMatch(cont)
                return@suspendCancellableCoroutine
            }

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                if (handlers.gatt.writeCharacteristic(
                        handlers.characteristicObj,
                        data,
                        writeType.toBleType(),
                    ) != BluetoothStatusCodes.SUCCESS
                ) {
                    cont.safeResumeWithException(
                        BleExceptions.BluetoothGenericException(
                            "Failed to initiate write operation",
                            null,
                        ),
                    )
                    gattCallback.writeContinuation.clearIfMatch(cont)
                    return@suspendCancellableCoroutine
                }
            } else {
                handlers.characteristicObj.writeType = writeType.toBleType()
                handlers.characteristicObj.value = data
                if (!handlers.gatt.writeCharacteristic(handlers.characteristicObj)) {
                    cont.safeResumeWithException(
                        BleExceptions.BluetoothGenericException(
                            "Failed to initiate write operation",
                            null,
                        ),
                    )
                    gattCallback.writeContinuation.clearIfMatch(cont)
                    return@suspendCancellableCoroutine
                }
            }
        }
    }

    override suspend fun read(
        service: UUID,
        characteristic: UUID,
        timeout: Long,
    ): ByteArray = executeBleOperation(timeout) {
        suspendCancellableCoroutine { cont ->
            gattCallback.readContinuation.set(cont)
            cont.invokeOnCancellation {
                gattCallback.readContinuation.clearIfMatch(cont)
            }

            val handlers = cont.connectionOrResumeWithException(service, characteristic).getOrElse {
                gattCallback.readContinuation.clearIfMatch(cont)
                return@suspendCancellableCoroutine
            }

            if (!handlers.gatt.readCharacteristic(handlers.characteristicObj)) {
                cont.safeResumeWithException(
                    BleExceptions.BluetoothGenericException(
                        "Failed to initiate read operation",
                        null,
                    ),
                )
                gattCallback.readContinuation.clearIfMatch(cont)
                return@suspendCancellableCoroutine
            }
        }
    }

    private suspend fun enableNotifications(
        service: UUID,
        characteristic: UUID,
        timeout: Long,
        enable: Boolean,
    ) = executeBleOperation(timeout) {
        val handlers = connectionOrException(service, characteristic).getOrThrow()

        val localSuccess = handlers.gatt.setCharacteristicNotification(
            handlers.characteristicObj,
            enable,
        )

        if (!localSuccess) {
            throw BleExceptions.BluetoothGenericException(
                "Failed to enable notifications locally.",
            )
        }

        val cccdUuid = UUID.fromString(CCCD_DESCRIPTOR_UUID)
        val descriptor = handlers.characteristicObj.getDescriptor(cccdUuid)
            ?: throw BleExceptions.BluetoothGenericException(
                "CCCD Descriptor not found on this characteristic.",
            )

        suspendCancellableCoroutine { cont ->
            gattCallback.descriptorWriteContinuation.set(cont)
            cont.invokeOnCancellation {
                gattCallback.descriptorWriteContinuation.clearIfMatch(cont)
            }

            val value = if (enable) {
                BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE
            } else {
                BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE
            }
            val writeSuccess = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                handlers.gatt.writeDescriptor(
                    descriptor,
                    value,
                ) == BluetoothStatusCodes.SUCCESS
            } else {
                descriptor.value = value
                handlers.gatt.writeDescriptor(descriptor)
            }

            if (!writeSuccess) {
                cont.safeResumeWithException(
                    BleExceptions.BluetoothGenericException(
                        "Failed to initiate descriptor write.",
                    ),
                )
                gattCallback.descriptorWriteContinuation.clearIfMatch(cont)
            }
        }
    }

    override suspend fun receiveNotifications(
        service: UUID,
        characteristic: UUID,
        timeout: Long,
        onSubscription: suspend () -> Unit,
    ): Flow<ByteArray> {
        enableNotifications(service, characteristic, timeout, true)
        onSubscription()

        return gattCallback.notificationFlow
            .filter { it.first == characteristic }
            .map { it.second }
            .cancellable()
            .onCompletion {
                try {
                    enableNotifications(service, characteristic, timeout, false)
                } catch (_: Exception) {
                    // Swallow exceptions on cleanup to avoid crashing the app
                }
            }
    }

    override suspend fun rssi(timeout: Long): Int = executeBleOperation(timeout) {
        suspendCancellableCoroutine { cont ->
            gattCallback.readRssiContinuation.set(cont)
            cont.invokeOnCancellation {
                gattCallback.readRssiContinuation.clearIfMatch(cont)
            }

            val success = gattCallback.gatt?.readRemoteRssi() == true
            if (!success) {
                cont.safeResumeWithException(
                    BleExceptions.BluetoothGenericException("Failed to initiate RSSI read"),
                )
                gattCallback.readRssiContinuation.clearIfMatch(cont)
            }
        }
    }

    override suspend fun requestConnectionPriority(timeout: Long, priority: Priority): Boolean =
        executeBleOperation(timeout) {
            val gattPriority = priority.toSource()
            return@executeBleOperation gattCallback.gatt?.requestConnectionPriority(gattPriority) == true
        }

    private suspend fun requestMtu(targetMtu: Int): Int = suspendCancellableCoroutine { cont ->
        gattCallback.mtuContinuation.set(cont)
        cont.invokeOnCancellation {
            gattCallback.mtuContinuation.clearIfMatch(cont)
        }

        logger.log(BleEvent.RequestingMtu(mac, targetMtu))
        val success = gattCallback.gatt?.requestMtu(targetMtu) == true

        logger.log(BleEvent.RequestingMtuResult(mac, success))
        if (!success) {
            cont.safeResumeWithException(
                BleExceptions.UnmetRequirementException("Failed to initiate MTU request"),
            )
            gattCallback.mtuContinuation.clearIfMatch(cont)
        }
    }

    private fun <T> CancellableContinuation<T>.connectionOrResumeWithException(
        service: UUID,
        characteristic: UUID,
    ): Result<BleHandlers> {
        if (isActive) {
            val result = connectionOrException(service, characteristic)
            if (result.isFailure) {
                safeResumeWithException(result.exceptionOrNull()!!)
            }
            return result
        }

        return Result.failure(BleExceptions.UnknownException("Coroutine is not active"))
    }

    private fun connectionOrException(
        service: UUID,
        characteristic: UUID,
    ): Result<BleHandlers> {
        val checkDevice = device
        if (checkDevice == null || !isConnected(checkDevice)) {
            val exception = BleExceptions.NotConnectedException("Not connected")
            logger.log(BleEvent.ConnectionRequiredForOperation(mac, service, characteristic, exception))
            return Result.failure(exception)
        }

        if (gattCallback.connectionState.value != ConnectionState.Connected) {
            val exception = BleExceptions.NotConnectedException("Not connected")
            logger.log(BleEvent.ConnectionRequiredForOperation(mac, service, characteristic, exception))
            return Result.failure(exception)
        }

        val gatt = gattCallback.gatt ?: run {
            val exception = BleExceptions.NotConnectedException("Not connected")
            logger.log(BleEvent.ConnectionRequiredForOperation(mac, service, characteristic, exception))
            return Result.failure(exception)
        }

        val serviceObj = gatt.getService(service) ?: run {
            val exception = BleExceptions.GattStatusException("Service not found: $service")
            logger.log(BleEvent.ServiceNotFoundForOperation(mac, service, characteristic, exception))
            return Result.failure(exception)
        }
        val characteristicObj = serviceObj.getCharacteristic(characteristic) ?: run {
            val exception = BleExceptions.GattRequestRejectedException(
                "Characteristic not found: $characteristic",
            )
            logger.log(BleEvent.CharacteristicNotFoundForOperation(mac, service, characteristic, exception))
            return Result.failure(exception)
        }

        return Result.success(BleHandlers(gatt, serviceObj, characteristicObj))
    }

    private data class BleHandlers(
        val gatt: BluetoothGatt,
        val serviceObj: BluetoothGattService,
        val characteristicObj: BluetoothGattCharacteristic,
    )

    private suspend fun <T> executeBleOperation(timeout: Long, block: suspend () -> T): T {
        return try {
            val waitingStart = System.currentTimeMillis()
            withTimeout(timeout) {
                guard.withLock {
                    val waitingEnd = System.currentTimeMillis()
                    val waitingDuration = waitingEnd - waitingStart
                    logger.log(BleEvent.WaitingForLockDuration(mac, waitingDuration))
                    block()
                }
            }
        } catch (e: Exception) {
            if (e is TimeoutCancellationException) {
                logger.log(BleEvent.WaitingForLockDurationTimeout(mac, timeout))
            }
            throw e
        }
    }

    fun isConnected(device: BluetoothDevice): Boolean {
        val connectionState = bluetoothManager.getConnectionState(device, BluetoothProfile.GATT)
        return connectionState == BluetoothProfile.STATE_CONNECTED
    }

    companion object {
        private const val CCCD_DESCRIPTOR_UUID = "00002902-0000-1000-8000-00805f9b34fb"
        private const val MTU_REQUEST_LENGTH = 512
        const val MTU_HEADERS = 3

        /* Some devices fails when the package is too long see
        https://github.com/NordicSemiconductor/Android-DFU-Library/issues/339#issuecomment-1746658931
         */
        const val MTU_MAX_LENGTH = 27
        val RETRY_DELAYS = longArrayOf(500L, 1000L, 2000L)
    }
}
