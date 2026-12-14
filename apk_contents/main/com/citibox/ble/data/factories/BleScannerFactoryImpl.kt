package com.citibox.ble.data.factories

import android.bluetooth.BluetoothAdapter
import com.citibox.ble.data.datasources.scan.ScannerDataSource
import com.citibox.ble.data.datasources.scan.ScannerDataSourceImpl

class BleScannerFactoryImpl(
    private val bluetoothAdapter: BluetoothAdapter,
) : BleScannerFactory {
    override fun build(): ScannerDataSource = ScannerDataSourceImpl(bluetoothAdapter)
}
