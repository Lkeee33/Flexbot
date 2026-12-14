package com.citibox.ble.log

enum class LogLevel {

    /** Logs warnings when unexpected failures occur. */
    Warnings,

    /** Same as [Warnings] plus all events. */
    Events,

    /** Same as [Events] plus hex representation of I/O data. */
    Data,
}
