package com.citibox.ble.data.factories

import com.citibox.ble.log.LogLevel
import com.citibox.ble.data.datasources.device.DeviceResource

interface BlePeripheralFactory {
    fun buildPeripheral(
        mac: String,
        logLevel: LogLevel = LogLevel.Warnings,
    ): DeviceResource
}
