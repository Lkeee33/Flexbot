package com.citibox.ble.log

import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.channels.Channel

class ChannelLogEngineImpl : ChannelLogEngine {
    override val logs = Channel<LogMessage>(
        capacity = LOG_BUFFER_CAPACITY,
        onBufferOverflow = BufferOverflow.DROP_OLDEST,
    )

    override fun assert(
        throwable: Throwable?,
        tag: String,
        message: String,
    ) {
        logs.trySend(
            LogMessage.Assert(throwable, tag, message),
        )
    }

    override fun debug(
        throwable: Throwable?,
        tag: String,
        message: String,
    ) {
        logs.trySend(
            LogMessage.Debug(throwable, tag, message),
        )
    }

    override fun error(
        throwable: Throwable?,
        tag: String,
        message: String,
    ) {
        logs.trySend(
            LogMessage.Error(throwable, tag, message),
        )
    }

    override fun info(
        throwable: Throwable?,
        tag: String,
        message: String,
    ) {
        logs.trySend(
            LogMessage.Info(throwable, tag, message),
        )
    }

    override fun verbose(
        throwable: Throwable?,
        tag: String,
        message: String,
    ) {
        logs.trySend(
            LogMessage.Verbose(throwable, tag, message),
        )
    }

    override fun warn(
        throwable: Throwable?,
        tag: String,
        message: String,
    ) {
        logs.trySend(
            LogMessage.Warning(throwable, tag, message),
        )
    }

    private companion object {
        const val LOG_BUFFER_CAPACITY = 64
    }
}
