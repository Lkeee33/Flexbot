package com.citibox.ble.data.datasources.device

import android.annotation.SuppressLint
import android.bluetooth.BluetoothGatt
import android.bluetooth.BluetoothGattCallback
import android.bluetooth.BluetoothGattCharacteristic
import android.bluetooth.BluetoothGattDescriptor
import android.bluetooth.BluetoothProfile
import com.citibox.ble.data.exceptions.BleExceptions
import com.citibox.ble.models.ConnectionState
import java.util.UUID
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow

@SuppressLint("MissingPermission")
@Suppress("DEPRECATION")
internal class DeviceGattCallback(
    private val mac: String,
    private val logger: DeviceDataSourceLogger,
) : BluetoothGattCallback() {

    internal class Gatt133Exception : Exception()

    @Volatile
    var gatt: BluetoothGatt? = null

    val connectContinuation = PendingOperation<Unit>()
    val readContinuation = PendingOperation<ByteArray>()
    val writeContinuation = PendingOperation<Unit>()
    val descriptorWriteContinuation = PendingOperation<Unit>()
    val readRssiContinuation = PendingOperation<Int>()
    val mtuContinuation = PendingOperation<Int>()

    val connectionState = MutableStateFlow(ConnectionState.Disconnected)

    val notificationFlow = MutableSharedFlow<Pair<UUID, ByteArray>>(
        extraBufferCapacity = 64,
        onBufferOverflow = BufferOverflow.DROP_OLDEST,
    )

    @Volatile
    var currentMtu: Int = DeviceDataSourceImpl.MTU_MAX_LENGTH

    fun cancelAllContinuations() {
        connectContinuation.cancelAndClear()
        readContinuation.cancelAndClear()
        writeContinuation.cancelAndClear()
        descriptorWriteContinuation.cancelAndClear()
        readRssiContinuation.cancelAndClear()
        mtuContinuation.cancelAndClear()
    }

    override fun onConnectionStateChange(gatt: BluetoothGatt, status: Int, newState: Int) {
        if (newState == BluetoothProfile.STATE_CONNECTED) {
            if (status == BluetoothGatt.GATT_SUCCESS) {
                connectionState.value = ConnectionState.Connected
                logger.log(BleEvent.Connected(mac))
                gatt.requestConnectionPriority(BluetoothGatt.CONNECTION_PRIORITY_HIGH)
                gatt.discoverServices()
            } else {
                connectionState.value = ConnectionState.Disconnected
                val cont = connectContinuation.consume()
                val gattRef = this.gatt
                this.gatt = null
                gattRef?.disconnect()
                gattRef?.close()
                if (status == GATT_ERROR) {
                    cont?.safeResumeWithException(Gatt133Exception())
                } else {
                    val exception = BleExceptions.GattStatusException(
                        "Connection failed with status: $status",
                    )
                    logger.log(BleEvent.ConnectionFailed(mac, exception))
                    cont?.safeResumeWithException(exception)
                }
            }
        } else if (newState == BluetoothProfile.STATE_DISCONNECTED) {
            connectionState.value = ConnectionState.Disconnected
            val cont = connectContinuation.consume()

            if (status == GATT_ERROR) {
                // Null out before close to prevent a double-close race with the retry loop
                val gattRef = this.gatt
                this.gatt = null
                gattRef?.close()
                cont?.safeResumeWithException(Gatt133Exception())
            } else {
                val exception = BleExceptions.BluetoothGenericException(
                    "Disconnected with status: $status",
                )
                logger.log(BleEvent.Disconnected(mac, exception))
                cont?.safeResumeWithException(exception)
                this.gatt?.close()
                this.gatt = null
            }
        }
    }

    override fun onServicesDiscovered(gatt: BluetoothGatt, status: Int) {
        val cont = connectContinuation.consume()
        if (status == BluetoothGatt.GATT_SUCCESS) {
            logger.log(BleEvent.ServicesDiscovered(mac, gatt.services.map { it.uuid }))
            cont?.safeResume(Unit)
        } else {
            val exception = BleExceptions.BluetoothGenericException(
                "Service discovery failed with status: $status",
            )
            logger.log(BleEvent.ServiceDiscoveryFailed(mac, exception))
            cont?.safeResumeWithException(exception)
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onCharacteristicRead(
        gatt: BluetoothGatt,
        characteristic: BluetoothGattCharacteristic,
        status: Int,
    ) {
        handleReadResult(characteristic.value, status)
    }

    override fun onCharacteristicRead(
        gatt: BluetoothGatt,
        characteristic: BluetoothGattCharacteristic,
        value: ByteArray,
        status: Int,
    ) {
        handleReadResult(value, status)
    }

    private fun handleReadResult(value: ByteArray?, status: Int) {
        val cont = readContinuation.consume()
        if (status == BluetoothGatt.GATT_SUCCESS && value != null) {
            val copiedValue = value.copyOf()
            logger.log(BleEvent.CharacteristicReadSuccess(mac, copiedValue))
            cont?.safeResume(copiedValue)
        } else {
            val exception = BleExceptions.BluetoothGenericException(
                "Read failed with status: $status",
            )
            logger.log(BleEvent.CharacteristicReadFailed(mac, exception))
            cont?.safeResumeWithException(exception)
        }
    }

    override fun onCharacteristicWrite(
        gatt: BluetoothGatt,
        characteristic: BluetoothGattCharacteristic,
        status: Int,
    ) {
        val cont = writeContinuation.consume()
        if (status == BluetoothGatt.GATT_SUCCESS) {
            logger.log(BleEvent.CharacteristicWriteSuccess(mac))
            cont?.safeResume(Unit)
        } else {
            val exception = BleExceptions.BluetoothGenericException(
                "Write failed with status: $status",
            )
            logger.log(BleEvent.CharacteristicWriteFailed(mac, exception))
            cont?.safeResumeWithException(exception)
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onCharacteristicChanged(
        gatt: BluetoothGatt,
        characteristic: BluetoothGattCharacteristic,
    ) {
        val value = characteristic.value?.copyOf() ?: return
        logger.log(BleEvent.CharacteristicChanged(mac, characteristic.uuid, value))
        notificationFlow.tryEmit(characteristic.uuid to value)
    }

    override fun onCharacteristicChanged(
        gatt: BluetoothGatt,
        characteristic: BluetoothGattCharacteristic,
        value: ByteArray,
    ) {
        val copiedValue = value.copyOf()
        logger.log(BleEvent.CharacteristicChanged(mac, characteristic.uuid, copiedValue))
        notificationFlow.tryEmit(characteristic.uuid to copiedValue)
    }

    override fun onDescriptorWrite(
        gatt: BluetoothGatt,
        descriptor: BluetoothGattDescriptor,
        status: Int,
    ) {
        val cont = descriptorWriteContinuation.consume()
        if (status == BluetoothGatt.GATT_SUCCESS) {
            logger.log(BleEvent.DescriptorWriteSuccess(mac, descriptor.uuid))
            cont?.safeResume(Unit)
        } else {
            val exception = BleExceptions.BluetoothGenericException(
                "Descriptor write failed: $status",
            )
            logger.log(BleEvent.DescriptorWriteFailed(mac, descriptor.uuid, exception))
            cont?.safeResumeWithException(exception)
        }
    }

    override fun onReadRemoteRssi(gatt: BluetoothGatt, rssi: Int, status: Int) {
        val cont = readRssiContinuation.consume()
        if (status == BluetoothGatt.GATT_SUCCESS) {
            logger.log(BleEvent.RssiReadSuccess(mac, rssi))
            cont?.safeResume(rssi)
        } else {
            val exception = BleExceptions.BluetoothGenericException(
                "RSSI read failed with status: $status",
            )
            logger.log(BleEvent.RssiReadFailed(mac, exception))
            cont?.safeResumeWithException(exception)
        }
    }

    override fun onMtuChanged(gatt: BluetoothGatt?, mtu: Int, status: Int) {
        super.onMtuChanged(gatt, mtu, status)
        val cont = mtuContinuation.consume()
        if (status == BluetoothGatt.GATT_SUCCESS) {
            currentMtu = mtu
            logger.log(BleEvent.MtuChanged(mac, mtu))
            cont?.safeResume(mtu)
        } else {
            val exception = BleExceptions.BluetoothGenericException(
                "MTU request failed with status: $status",
            )
            logger.log(BleEvent.MtuChangeFailed(mac, exception))
            cont?.safeResumeWithException(exception)
        }
    }

    companion object {
        private const val GATT_ERROR = 133
    }
}
