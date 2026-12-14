package com.citibox.ble.data.datasources.scan

import android.annotation.SuppressLint
import android.bluetooth.BluetoothAdapter
import android.bluetooth.le.ScanCallback
import android.bluetooth.le.ScanResult
import com.citibox.ble.data.exceptions.BleExceptions
import com.citibox.ble.data.mappers.toData
import com.citibox.ble.models.ScanData
import com.citibox.common.domain.extensions.timeout
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.buffer
import kotlinx.coroutines.flow.callbackFlow

@SuppressLint("MissingPermission")
class ScannerDataSourceImpl(
    bluetoothAdapter: BluetoothAdapter,
) : ScannerDataSource {

    private val scanner = bluetoothAdapter.bluetoothLeScanner

    override fun scan(): Flow<ScanData> = callbackFlow {
        if (scanner == null) {
            close(IllegalStateException("Bluetooth is not supported or enabled on this device."))
            return@callbackFlow
        }

        val scanCallback = object : ScanCallback() {
            override fun onScanResult(callbackType: Int, result: ScanResult) {
                trySend(result.toData())
            }

            override fun onScanFailed(errorCode: Int) {
                close(BleExceptions.BleScanFailed("BLE Scan failed with error code: $errorCode"))
            }
        }

        scanner.startScan(scanCallback)

        awaitClose {
            scanner.stopScan(scanCallback)
        }
    }.timeout(SCAN_TIMEOUT_MS)
     .buffer()

    companion object {
        private const val SCAN_TIMEOUT_MS = 10_000L
    }
}
