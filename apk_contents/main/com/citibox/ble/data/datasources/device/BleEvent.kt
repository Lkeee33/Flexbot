package com.citibox.ble.data.datasources.device

import com.citibox.ble.log.LogLevel
import com.citibox.ble.models.WriteType
import java.util.UUID

internal sealed class BleEvent {

    enum class Severity { Info, Warn, Error }

    abstract val mac: String
    abstract val minLevel: LogLevel
    abstract val severity: Severity
    open val throwable: Throwable? = null
    abstract fun render(): String

    data class TryingToConnect(override val mac: String) : BleEvent() {
        override val minLevel = LogLevel.Events
        override val severity = Severity.Info
        override fun render() = "[$mac] Trying to connect to the device"
    }

    data class AlreadyConnected(override val mac: String) : BleEvent() {
        override val minLevel = LogLevel.Events
        override val severity = Severity.Warn
        override fun render() = "[$mac] Already connected to the device"
    }

    data class Connecting(override val mac: String) : BleEvent() {
        override val minLevel = LogLevel.Events
        override val severity = Severity.Info
        override fun render() = "[$mac] Connecting to the device"
    }

    data class Connected(override val mac: String) : BleEvent() {
        override val minLevel = LogLevel.Events
        override val severity = Severity.Info
        override fun render() = "[$mac] Connected to the device"
    }

    data class ConnectionFailed(
        override val mac: String,
        override val throwable: Throwable,
    ) : BleEvent() {
        override val minLevel = LogLevel.Warnings
        override val severity = Severity.Error
        override fun render() = "[$mac] Failed to connect to the device"
    }

    data class Disconnected(
        override val mac: String,
        override val throwable: Throwable,
    ) : BleEvent() {
        override val minLevel = LogLevel.Warnings
        override val severity = Severity.Warn
        override fun render() = "[$mac] Disconnected from the device"
    }

    data class ServicesDiscovered(
        override val mac: String,
        val services: List<UUID>,
    ) : BleEvent() {
        override val minLevel = LogLevel.Events
        override val severity = Severity.Info
        override fun render() = "[$mac] Services discovered: $services"
    }

    data class ServiceDiscoveryFailed(
        override val mac: String,
        override val throwable: Throwable,
    ) : BleEvent() {
        override val minLevel = LogLevel.Warnings
        override val severity = Severity.Error
        override fun render() = "[$mac] Service discovery failed"
    }

    data class RequestingMtu(override val mac: String, val targetMtu: Int) : BleEvent() {
        override val minLevel = LogLevel.Events
        override val severity = Severity.Info
        override fun render() = "[$mac] Requesting MTU of $targetMtu"
    }

    data class RequestingMtuResult(override val mac: String, val success: Boolean) : BleEvent() {
        override val minLevel = LogLevel.Events
        override val severity = Severity.Info
        override fun render() = "[$mac] Requesting MTU result for the device, success: $success"
    }

    data class MtuChanged(override val mac: String, val mtu: Int) : BleEvent() {
        override val minLevel = LogLevel.Events
        override val severity = Severity.Info
        override fun render() = "[$mac] MTU changed, mtu: $mtu"
    }

    data class MtuChangeFailed(
        override val mac: String,
        override val throwable: Throwable,
    ) : BleEvent() {
        override val minLevel = LogLevel.Warnings
        override val severity = Severity.Error
        override fun render() = "[$mac] Failed to change MTU"
    }

    data class ConnectionRequiredForOperation(
        override val mac: String,
        val service: UUID,
        val characteristic: UUID,
        override val throwable: Throwable,
    ) : BleEvent() {
        override val minLevel = LogLevel.Warnings
        override val severity = Severity.Error
        override fun render() = "[$mac] Connection required for operation, " +
            "service: $service, characteristic: $characteristic"
    }

    data class ServiceNotFoundForOperation(
        override val mac: String,
        val service: UUID,
        val characteristic: UUID,
        override val throwable: Throwable,
    ) : BleEvent() {
        override val minLevel = LogLevel.Warnings
        override val severity = Severity.Error
        override fun render() = "[$mac] Service not found for operation, " +
            "service: $service, characteristic: $characteristic"
    }

    data class CharacteristicNotFoundForOperation(
        override val mac: String,
        val service: UUID,
        val characteristic: UUID,
        override val throwable: Throwable,
    ) : BleEvent() {
        override val minLevel = LogLevel.Warnings
        override val severity = Severity.Error
        override fun render() = "[$mac] Characteristic not found for operation, " +
            "service: $service, characteristic: $characteristic"
    }

    data class CharacteristicReadSuccess(
        override val mac: String,
        val value: ByteArray,
    ) : BleEvent() {
        override val minLevel = LogLevel.Data
        override val severity = Severity.Info
        override fun render() = "[$mac] read value: ${value.decodeToString()}"

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other !is CharacteristicReadSuccess) return false
            return mac == other.mac && value.contentEquals(other.value)
        }

        override fun hashCode(): Int = 31 * mac.hashCode() + value.contentHashCode()
    }

    data class CharacteristicReadFailed(
        override val mac: String,
        override val throwable: Throwable,
    ) : BleEvent() {
        override val minLevel = LogLevel.Warnings
        override val severity = Severity.Error
        override fun render() = "[$mac] Failed to read characteristic"
    }

    data class CharacteristicWriteSuccess(override val mac: String) : BleEvent() {
        override val minLevel = LogLevel.Events
        override val severity = Severity.Info
        override fun render() = "[$mac] Characteristic write success"
    }

    data class CharacteristicWriteFailed(
        override val mac: String,
        override val throwable: Throwable,
    ) : BleEvent() {
        override val minLevel = LogLevel.Warnings
        override val severity = Severity.Error
        override fun render() = "[$mac] Failed to write characteristic"
    }

    data class CharacteristicChanged(
        override val mac: String,
        val uuid: UUID,
        val value: ByteArray,
    ) : BleEvent() {
        override val minLevel = LogLevel.Events
        override val severity = Severity.Info
        override fun render() =
            "[$mac] Characteristic changed, uuid: $uuid, value: ${value.decodeToString()}"

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other !is CharacteristicChanged) return false
            return mac == other.mac && uuid == other.uuid && value.contentEquals(other.value)
        }

        override fun hashCode(): Int {
            var result = mac.hashCode()
            result = 31 * result + uuid.hashCode()
            result = 31 * result + value.contentHashCode()
            return result
        }
    }

    data class WritingCharacteristic(
        override val mac: String,
        val service: UUID,
        val characteristic: UUID,
        val data: ByteArray,
        val writeType: WriteType,
    ) : BleEvent() {
        override val minLevel = LogLevel.Data
        override val severity = Severity.Info
        override fun render() = "[$mac] Writing characteristic, " +
            "service: $service, characteristic: $characteristic, " +
            "data: ${data.decodeToString()}, writeType: $writeType"

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other !is WritingCharacteristic) return false
            return mac == other.mac &&
                service == other.service &&
                characteristic == other.characteristic &&
                data.contentEquals(other.data) &&
                writeType == other.writeType
        }

        override fun hashCode(): Int {
            var result = mac.hashCode()
            result = 31 * result + service.hashCode()
            result = 31 * result + characteristic.hashCode()
            result = 31 * result + data.contentHashCode()
            result = 31 * result + writeType.hashCode()
            return result
        }
    }

    data class DescriptorWriteSuccess(
        override val mac: String,
        val uuid: UUID,
    ) : BleEvent() {
        override val minLevel = LogLevel.Events
        override val severity = Severity.Info
        override fun render() = "[$mac] Descriptor write success, uuid: $uuid"
    }

    data class DescriptorWriteFailed(
        override val mac: String,
        val uuid: UUID,
        override val throwable: Throwable,
    ) : BleEvent() {
        override val minLevel = LogLevel.Warnings
        override val severity = Severity.Error
        override fun render() = "[$mac] Failed to write descriptor, uuid: $uuid"
    }

    data class RssiReadSuccess(override val mac: String, val rssi: Int) : BleEvent() {
        override val minLevel = LogLevel.Events
        override val severity = Severity.Info
        override fun render() = "[$mac] RSSI read success, rssi: $rssi"
    }

    data class RssiReadFailed(
        override val mac: String,
        override val throwable: Throwable,
    ) : BleEvent() {
        override val minLevel = LogLevel.Warnings
        override val severity = Severity.Error
        override fun render() = "[$mac] Failed to read RSSI"
    }

    data class WaitingForLockDuration(
        override val mac: String,
        val duration: Long,
    ) : BleEvent() {
        override val minLevel = LogLevel.Events
        override val severity = Severity.Info
        override fun render() = "[$mac] Waiting for lock duration, duration: $duration ms"
    }

    data class WaitingForLockDurationTimeout(
        override val mac: String,
        val timeout: Long,
    ) : BleEvent() {
        override val minLevel = LogLevel.Events
        override val severity = Severity.Warn
        override fun render() = "[$mac] Waiting for lock duration timeout of $timeout ms"
    }

    data class Connection133Retrying(
        override val mac: String,
        val attempt: Int,
        val delayMs: Long,
    ) : BleEvent() {
        override val minLevel = LogLevel.Warnings
        override val severity = Severity.Warn
        override fun render() = "[$mac] GATT error 133, retrying (attempt $attempt) in ${delayMs}ms"
    }
}
