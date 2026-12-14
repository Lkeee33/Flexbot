package com.citibox.ble.data.mappers

import android.annotation.SuppressLint
import android.bluetooth.le.ScanResult
import com.citibox.ble.models.ScanData

@SuppressLint("MissingPermission")
fun ScanResult.toData() = ScanData(
    rssi = rssi,
    mac = device.address,
    name = device.name
        ?: scanRecord?.deviceName
)
