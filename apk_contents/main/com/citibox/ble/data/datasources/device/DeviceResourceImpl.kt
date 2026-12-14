package com.citibox.ble.data.datasources.device

import com.citibox.ble.log.ChannelLogEngine
import com.citibox.ble.log.LogMessage
import com.citibox.ble.models.ConnectionState
import com.citibox.ble.models.Priority
import com.citibox.ble.models.WriteType
import java.util.UUID
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withTimeoutOrNull

internal class DeviceResourceImpl(
    private val source: DeviceDataSource,
    channelLogEngine: ChannelLogEngine,
) : DeviceResource {

    override val logs: Channel<LogMessage> = channelLogEngine.logs
    override val mtu: Int
        get() = source.mtu

    override suspend fun write(
        service: UUID,
        characteristic: UUID,
        data: ByteArray,
        writeType: WriteType,
        timeout: Long,
    ) {
        val seq = data.asSequence().chunked(mtu)
        seq.map { it.toByteArray() }
            .forEach { chunk ->
                source.write(
                    service = service,
                    characteristic = characteristic,
                    data = chunk,
                    writeType = writeType,
                    timeout = timeout,
                )
            }
    }

    override suspend fun rawWrite(
        service: UUID,
        characteristic: UUID,
        data: ByteArray,
        writeType: WriteType,
        timeout: Long,
    ) {
        source.write(
            service = service,
            characteristic = characteristic,
            data = data,
            writeType = writeType,
            timeout = timeout,
        )
    }

    override suspend fun read(
        service: UUID,
        characteristic: UUID,
        timeout: Long,
    ): ByteArray {
        return source.read(
            service = service,
            characteristic = characteristic,
            timeout = timeout,
        )
    }

    override suspend fun receiveNotifications(
        service: UUID,
        characteristic: UUID,
        timeout: Long,
        onSubscription: suspend () -> Unit,
    ): Flow<ByteArray> = source.receiveNotifications(
        service = service,
        characteristic = characteristic,
        timeout = timeout,
        onSubscription = onSubscription,
    )

    override suspend fun connect(
        timeout: Long,
    ) = source.connect(timeout)

    override suspend fun disconnect(
        timeout: Long,
    ) {
        withTimeoutOrNull(timeout) {
            source.disconnect()
        }
    }

    override suspend fun readRssi(timeout: Long) = source.rssi(timeout)

    override fun connectionState(): Flow<ConnectionState> = source.state
    override suspend fun requestConnectionPriority(
        timeout: Long,
        priority: Priority,
    ): Boolean = source.requestConnectionPriority(timeout, priority)

}
