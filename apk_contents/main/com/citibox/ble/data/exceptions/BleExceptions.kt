package com.citibox.ble.data.exceptions

sealed class BleExceptions(
    override val message: String,
    override val cause: Throwable?,
) : RuntimeException(message, cause) {

    class NotConnectedException(
        override val message: String,
        override val cause: Throwable? = null,
    ) : BleExceptions(message, cause)

    class GattRequestRejectedException(
        override val message: String,
        override val cause: Throwable? = null,
    ) : BleExceptions(message, cause)

    class GattStatusException(
        override val message: String,
        override val cause: Throwable? = null,
    ) : BleExceptions(message, cause)

    class UnmetRequirementException(
        override val message: String,
        override val cause: Throwable? = null,
    ) : BleExceptions(message, cause)

    class BluetoothGenericException(
        override val message: String,
        override val cause: Throwable? = null,
    ) : BleExceptions(message, cause)

    class UnknownException(
        override val message: String,
        override val cause: Throwable? = null,
    ) : BleExceptions(message, cause)

    class BleScanFailed(
        override val message: String,
        override val cause: Throwable? = null,
    ) : BleExceptions(message, cause)
}
