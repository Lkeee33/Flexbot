package com.citibox.ble.models

data class ScanData(
    val rssi: Int,
    val mac: String,
    val name: String?
)
