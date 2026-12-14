package com.citibox.ble.data.datasources.device

import android.annotation.SuppressLint
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothDevice.TRANSPORT_LE
import android.bluetooth.BluetoothGatt
import android.bluetooth.BluetoothGattCallback
import android.bluetooth.BluetoothProfile
import android.content.Context
import android.os.Build
import java.util.concurrent.CancellationException
import kotlinx.coroutines.delay

@SuppressLint("MissingPermission")
internal class GattPreWarmer(
    private val context: Context,
    private val device: BluetoothDevice,
) {

    private var preWarmGatt: BluetoothGatt? = null

    val totalDelay: Long = DELAY_TO_DISCONNECT + DELAY_TO_CONTINUE

    /**
     * Call this BEFORE the user triggers the real connection.
     * e.g., on screen open, on NFC tap, on button hover, etc.
     */
    suspend fun preWarm() {
        try {
            preWarmGatt = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                device.connectGatt(context, false, preWarmCallback, TRANSPORT_LE)
            } else {
                device.connectGatt(context, false, preWarmCallback)
            }

            delay(DELAY_TO_DISCONNECT)
            cancelPrewarm()
            delay(DELAY_TO_CONTINUE)
        } catch (e: CancellationException) {
            cancelPrewarm()
            throw e
        }
    }

    private val preWarmCallback = object : BluetoothGattCallback() {
        override fun onConnectionStateChange(
            gatt: BluetoothGatt, status: Int, newState: Int,
        ) {
            if (newState == BluetoothProfile.STATE_CONNECTED) {
                gatt.disconnect()
            }
        }
    }

    fun cancelPrewarm() {
        preWarmGatt?.close()
        preWarmGatt = null
    }

    companion object {
        private const val DELAY_TO_DISCONNECT = 300L
        private const val DELAY_TO_CONTINUE = 100L
    }

}
