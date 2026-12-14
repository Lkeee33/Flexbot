package com.citibox.ble.data.datasources.device

import com.citibox.ble.models.ConnectionState
import com.citibox.ble.models.Priority
import com.citibox.ble.models.WriteType
import java.util.UUID
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface DeviceDataSource {

    val state: StateFlow<ConnectionState>
    val mtu: Int

    suspend fun connect(timeout: Long)

    suspend fun disconnect()

    suspend fun write(
        service: UUID,
        characteristic: UUID,
        data: ByteArray,
        writeType: WriteType,
        timeout: Long
    )

    suspend fun read(
        service: UUID,
        characteristic: UUID,
        timeout: Long
    ): ByteArray

    suspend fun receiveNotifications(
        service: UUID,
        characteristic: UUID,
        timeout: Long,
        onSubscription: suspend () -> Unit,
    ): Flow<ByteArray>

    suspend fun rssi(timeout: Long): Int

    suspend fun requestConnectionPriority(timeout: Long, priority: Priority): Boolean
}
