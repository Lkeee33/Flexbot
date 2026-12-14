package com.citibox.ble.log

sealed class LogMessage {
    abstract val throwable: Throwable?
    abstract val tag: String
    abstract val message: String

    data class Assert(
        override val throwable: Throwable?,
        override val tag: String,
        override val message: String,
    ) : LogMessage()

    data class Debug(
        override val throwable: Throwable?,
        override val tag: String,
        override val message: String,
    ) : LogMessage()

    data class Error(
        override val throwable: Throwable?,
        override val tag: String,
        override val message: String,
    ) : LogMessage()

    data class Info(
        override val throwable: Throwable?,
        override val tag: String,
        override val message: String,
    ) : LogMessage()

    data class Verbose(
        override val throwable: Throwable?,
        override val tag: String,
        override val message: String,
    ) : LogMessage()

    data class Warning(
        override val throwable: Throwable?,
        override val tag: String,
        override val message: String,
    ) : LogMessage()
}
