package com.citibox.ble.data.factories

import com.citibox.ble.data.datasources.scan.ScannerDataSource

interface BleScannerFactory {
    fun build(): ScannerDataSource
}
