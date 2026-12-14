package com.citibox.ble.data.datasources.device

import com.citibox.ble.models.Priority
import com.citibox.ble.log.LogMessage
import com.citibox.ble.models.ConnectionState
import com.citibox.ble.models.WriteType
import java.util.UUID
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow

interface DeviceResource {
    val logs: Channel<LogMessage>
    val mtu: Int

    suspend fun write(
        service: UUID,
        characteristic: UUID,
        data: ByteArray,
        writeType: WriteType = WriteType.WithResponse,
        timeout: Long = DEFAULT_OPERATION_TIMEOUT,
    )

    suspend fun rawWrite(
        service: UUID,
        characteristic: UUID,
        data: ByteArray,
        writeType: WriteType = WriteType.WithResponse,
        timeout: Long = DEFAULT_OPERATION_TIMEOUT,
    )

    suspend fun read(
        service: UUID,
        characteristic: UUID,
        timeout: Long = DEFAULT_OPERATION_TIMEOUT,
    ): ByteArray

    suspend fun receiveNotifications(
        service: UUID,
        characteristic: UUID,
        timeout: Long = DEFAULT_OPERATION_TIMEOUT,
        onSubscription: suspend () -> Unit = {},
    ): Flow<ByteArray>

    suspend fun connect(
        timeout: Long = DEFAULT_CONNECTION_TIMEOUT,
    )


    suspend fun disconnect(
        timeout: Long = DEFAULT_OPERATION_TIMEOUT,
    )

    suspend fun readRssi(timeout: Long = DEFAULT_OPERATION_TIMEOUT): Int

    fun connectionState(): Flow<ConnectionState>
    suspend fun requestConnectionPriority(
        timeout: Long = DEFAULT_OPERATION_TIMEOUT,
        priority: Priority,
    ): Boolean

    companion object {
        const val DEFAULT_CONNECTION_TIMEOUT = 30_000L
        const val DEFAULT_OPERATION_TIMEOUT = 15_000L
    }
}
