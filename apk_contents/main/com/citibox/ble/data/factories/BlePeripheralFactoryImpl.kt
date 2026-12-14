package com.citibox.ble.data.factories

import android.bluetooth.BluetoothAdapter
import android.content.Context
import com.citibox.ble.data.datasources.device.DeviceDataSource
import com.citibox.ble.data.datasources.device.DeviceDataSourceImpl
import com.citibox.ble.data.datasources.device.DeviceDataSourceLoggerImpl
import com.citibox.ble.data.datasources.device.DeviceResource
import com.citibox.ble.data.datasources.device.DeviceResourceImpl
import com.citibox.ble.log.ChannelLogEngine
import com.citibox.ble.log.ChannelLogEngineImpl
import com.citibox.ble.log.LogLevel

class BlePeripheralFactoryImpl(
    private val context: Context,
    private val bluetoothAdapter: BluetoothAdapter,
) : BlePeripheralFactory {

    override fun buildPeripheral(
        mac: String,
        logLevel: LogLevel,
    ): DeviceResource {
        val channelLogEngine = ChannelLogEngineImpl()

        val dataSource = buildDataSource(
            mac,
            logLevel,
            channelLogEngine,
        )

        return DeviceResourceImpl(
            source = dataSource,
            channelLogEngine = channelLogEngine,
        )
    }

    private fun buildDataSource(
        mac: String,
        logLevel: LogLevel,
        channelLogEngine: ChannelLogEngine,
    ): DeviceDataSource {
        val deviceDataSourceLogger = DeviceDataSourceLoggerImpl(
            channelLogEngine = channelLogEngine,
            logLevel = logLevel,
        )

        return DeviceDataSourceImpl(
            mac = mac,
            context = context,
            bluetoothAdapter = bluetoothAdapter,
            logger = deviceDataSourceLogger,
        )
    }
}
