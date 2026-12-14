package com.citibox.ble.data.datasources.device

import com.citibox.ble.log.ChannelLogEngine
import com.citibox.ble.log.LogLevel

internal class DeviceDataSourceLoggerImpl(
    private val channelLogEngine: ChannelLogEngine,
    private val logLevel: LogLevel,
) : DeviceDataSourceLogger {

    override fun log(event: BleEvent) {
        if (logLevel < event.minLevel) return
        val message = event.render()
        when (event.severity) {
            BleEvent.Severity.Info -> channelLogEngine.info(
                message = message,
                tag = TAG,
                throwable = event.throwable,
            )
            BleEvent.Severity.Warn -> channelLogEngine.warn(
                message = message,
                tag = TAG,
                throwable = event.throwable,
            )
            BleEvent.Severity.Error -> channelLogEngine.error(
                message = message,
                tag = TAG,
                throwable = event.throwable,
            )
        }
    }

    private companion object {
        const val TAG = "DeviceDataSourceLoggerImpl"
    }
}
