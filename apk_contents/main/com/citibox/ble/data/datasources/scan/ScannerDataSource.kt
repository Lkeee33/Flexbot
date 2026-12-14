package com.citibox.ble.data.datasources.scan

import com.citibox.ble.models.ScanData
import kotlinx.coroutines.flow.Flow

interface ScannerDataSource {
    fun scan(): Flow<ScanData>
}
