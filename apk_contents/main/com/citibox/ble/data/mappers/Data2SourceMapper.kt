package com.citibox.ble.data.mappers

import android.bluetooth.BluetoothGatt
import android.bluetooth.BluetoothGattCharacteristic.WRITE_TYPE_DEFAULT
import android.bluetooth.BluetoothGattCharacteristic.WRITE_TYPE_NO_RESPONSE
import com.citibox.ble.models.Priority
import com.citibox.ble.models.WriteType

fun Priority.toSource(): Int = when (this) {
    Priority.LOW -> BluetoothGatt.CONNECTION_PRIORITY_LOW_POWER
    Priority.BALANCED -> BluetoothGatt.CONNECTION_PRIORITY_BALANCED
    Priority.HIGH -> BluetoothGatt.CONNECTION_PRIORITY_HIGH
}

internal fun WriteType.toBleType(): Int = when (this) {
    WriteType.WithResponse -> WRITE_TYPE_DEFAULT
    WriteType.WithoutResponse -> WRITE_TYPE_NO_RESPONSE
}
