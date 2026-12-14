package com.citibox.ble.data.datasources.device

internal interface DeviceDataSourceLogger {
    fun log(event: BleEvent)
}
