package com.amazon.bivis.middleware.ble.central;

import android.bluetooth.BluetoothGattDescriptor;
import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KCentralGatt.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\r\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\n\u0082\u0001\r\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&¨\u0006'"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent;", "", "status", "", "<init>", "(I)V", "getStatus", "()I", "isSuccess", "", "()Z", "assertSuccess", "", "OnServicesDiscovered", "OnMtuChanged", "OnCharacteristicRead", "OnCharacteristicWrite", "OnCharacteristicChanged", "OnDescriptorWrite", "OnDescriptorRead", "OnConnectionStateChange", "OnReadRemoteRssi", "OnPhyUpdate", "OnPhyRead", "OnReliableWriteCompleted", "OnConnectionUpdated", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnCharacteristicChanged;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnCharacteristicRead;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnCharacteristicWrite;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnConnectionStateChange;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnConnectionUpdated;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnDescriptorRead;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnDescriptorWrite;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnMtuChanged;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnPhyRead;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnPhyUpdate;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnReadRemoteRssi;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnReliableWriteCompleted;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnServicesDiscovered;", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class KCentralGattEvent {
    private final int status;

    /* JADX INFO: compiled from: KCentralGatt.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnCharacteristicChanged;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent;", "serviceUuid", "Ljava/util/UUID;", "uuid", "value", "", "<init>", "(Ljava/util/UUID;Ljava/util/UUID;[B)V", "getServiceUuid", "()Ljava/util/UUID;", "getUuid", "getValue", "()[B", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnCharacteristicChanged extends KCentralGattEvent {
        private final UUID serviceUuid;
        private final UUID uuid;
        private final byte[] value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnCharacteristicChanged(UUID serviceUuid, UUID uuid, byte[] value) {
            super(0, null);
            Intrinsics.checkNotNullParameter(serviceUuid, "serviceUuid");
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            Intrinsics.checkNotNullParameter(value, "value");
            this.serviceUuid = serviceUuid;
            this.uuid = uuid;
            this.value = value;
        }

        public final UUID getServiceUuid() {
            return this.serviceUuid;
        }

        public final UUID getUuid() {
            return this.uuid;
        }

        public final byte[] getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: KCentralGatt.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnCharacteristicRead;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent;", "serviceUuid", "Ljava/util/UUID;", "uuid", "value", "", "status", "", "<init>", "(Ljava/util/UUID;Ljava/util/UUID;[BI)V", "getServiceUuid", "()Ljava/util/UUID;", "getUuid", "getValue", "()[B", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnCharacteristicRead extends KCentralGattEvent {
        private final UUID serviceUuid;
        private final UUID uuid;
        private final byte[] value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnCharacteristicRead(UUID serviceUuid, UUID uuid, byte[] value, int i2) {
            super(i2, null);
            Intrinsics.checkNotNullParameter(serviceUuid, "serviceUuid");
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            Intrinsics.checkNotNullParameter(value, "value");
            this.serviceUuid = serviceUuid;
            this.uuid = uuid;
            this.value = value;
        }

        public final UUID getServiceUuid() {
            return this.serviceUuid;
        }

        public final UUID getUuid() {
            return this.uuid;
        }

        public final byte[] getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: KCentralGatt.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnCharacteristicWrite;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent;", "status", "", "<init>", "(I)V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnCharacteristicWrite extends KCentralGattEvent {
        public OnCharacteristicWrite(int i2) {
            super(i2, null);
        }
    }

    /* JADX INFO: compiled from: KCentralGatt.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnConnectionStateChange;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent;", "status", "", "newState", "<init>", "(II)V", "getNewState", "()I", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnConnectionStateChange extends KCentralGattEvent {
        private final int newState;

        public OnConnectionStateChange(int i2, int i3) {
            super(i2, null);
            this.newState = i3;
        }

        public final int getNewState() {
            return this.newState;
        }
    }

    /* JADX INFO: compiled from: KCentralGatt.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnConnectionUpdated;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent;", "status", "", "interval", "latency", "timeout", "<init>", "(IIII)V", "getInterval", "()I", "getLatency", "getTimeout", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnConnectionUpdated extends KCentralGattEvent {
        private final int interval;
        private final int latency;
        private final int timeout;

        public OnConnectionUpdated(int i2, int i3, int i4, int i5) {
            super(i2, null);
            this.interval = i3;
            this.latency = i4;
            this.timeout = i5;
        }

        public final int getInterval() {
            return this.interval;
        }

        public final int getLatency() {
            return this.latency;
        }

        public final int getTimeout() {
            return this.timeout;
        }
    }

    /* JADX INFO: compiled from: KCentralGatt.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnDescriptorRead;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent;", "status", "", "descriptor", "Landroid/bluetooth/BluetoothGattDescriptor;", "<init>", "(ILandroid/bluetooth/BluetoothGattDescriptor;)V", "getDescriptor", "()Landroid/bluetooth/BluetoothGattDescriptor;", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnDescriptorRead extends KCentralGattEvent {
        private final BluetoothGattDescriptor descriptor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnDescriptorRead(int i2, BluetoothGattDescriptor descriptor) {
            super(i2, null);
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            this.descriptor = descriptor;
        }

        public final BluetoothGattDescriptor getDescriptor() {
            return this.descriptor;
        }
    }

    /* JADX INFO: compiled from: KCentralGatt.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnDescriptorWrite;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent;", "status", "", "descriptor", "Landroid/bluetooth/BluetoothGattDescriptor;", "<init>", "(ILandroid/bluetooth/BluetoothGattDescriptor;)V", "getDescriptor", "()Landroid/bluetooth/BluetoothGattDescriptor;", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnDescriptorWrite extends KCentralGattEvent {
        private final BluetoothGattDescriptor descriptor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnDescriptorWrite(int i2, BluetoothGattDescriptor descriptor) {
            super(i2, null);
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            this.descriptor = descriptor;
        }

        public final BluetoothGattDescriptor getDescriptor() {
            return this.descriptor;
        }
    }

    /* JADX INFO: compiled from: KCentralGatt.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnMtuChanged;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent;", "status", "", "mtu", "<init>", "(II)V", "getMtu", "()I", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnMtuChanged extends KCentralGattEvent {
        private final int mtu;

        public OnMtuChanged(int i2, int i3) {
            super(i2, null);
            this.mtu = i3;
        }

        public final int getMtu() {
            return this.mtu;
        }
    }

    /* JADX INFO: compiled from: KCentralGatt.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnPhyRead;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent;", "status", "", "txPhy", "rxPhy", "<init>", "(III)V", "getTxPhy", "()I", "getRxPhy", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnPhyRead extends KCentralGattEvent {
        private final int rxPhy;
        private final int txPhy;

        public OnPhyRead(int i2, int i3, int i4) {
            super(i2, null);
            this.txPhy = i3;
            this.rxPhy = i4;
        }

        public final int getRxPhy() {
            return this.rxPhy;
        }

        public final int getTxPhy() {
            return this.txPhy;
        }
    }

    /* JADX INFO: compiled from: KCentralGatt.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnPhyUpdate;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent;", "status", "", "txPhy", "rxPhy", "<init>", "(III)V", "getTxPhy", "()I", "getRxPhy", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnPhyUpdate extends KCentralGattEvent {
        private final int rxPhy;
        private final int txPhy;

        public OnPhyUpdate(int i2, int i3, int i4) {
            super(i2, null);
            this.txPhy = i3;
            this.rxPhy = i4;
        }

        public final int getRxPhy() {
            return this.rxPhy;
        }

        public final int getTxPhy() {
            return this.txPhy;
        }
    }

    /* JADX INFO: compiled from: KCentralGatt.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnReadRemoteRssi;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent;", "status", "", "rssi", "<init>", "(II)V", "getRssi", "()I", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnReadRemoteRssi extends KCentralGattEvent {
        private final int rssi;

        public OnReadRemoteRssi(int i2, int i3) {
            super(i2, null);
            this.rssi = i3;
        }

        public final int getRssi() {
            return this.rssi;
        }
    }

    /* JADX INFO: compiled from: KCentralGatt.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnReliableWriteCompleted;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent;", "status", "", "<init>", "(I)V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnReliableWriteCompleted extends KCentralGattEvent {
        public OnReliableWriteCompleted(int i2) {
            super(i2, null);
        }
    }

    /* JADX INFO: compiled from: KCentralGatt.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent$OnServicesDiscovered;", "Lcom/amazon/bivis/middleware/ble/central/KCentralGattEvent;", "status", "", "<init>", "(I)V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnServicesDiscovered extends KCentralGattEvent {
        public OnServicesDiscovered(int i2) {
            super(i2, null);
        }
    }

    private KCentralGattEvent(int i2) {
        this.status = i2;
    }

    public /* synthetic */ KCentralGattEvent(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }

    private final boolean isSuccess() {
        return this.status == 0;
    }

    public final void assertSuccess() throws KGattException {
        if (isSuccess()) {
            return;
        }
        throw new KGattException(MAPAuthenticator$3$$ExternalSyntheticOutline0.m(this.status, "Operation ", getClass().getSimpleName(), " failed with status "), this.status, null, 4, null);
    }

    public final int getStatus() {
        return this.status;
    }
}
