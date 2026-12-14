package com.amazon.bivis.middleware.ble.peripheral;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.bivis.middleware.ble.central.KGattException;
import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KPeripheralGatt.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\r\u000e\u000f\u0010B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\n\u0082\u0001\u0004\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/amazon/bivis/middleware/ble/peripheral/KPeripheralGattEvent;", "", "status", "", "<init>", "(I)V", "getStatus", "()I", "isSuccess", "", "()Z", "assertSuccess", "", "OnMtuChanged", "OnCharacteristicWritten", "OnNotificationSent", "OnConnectionStateChange", "Lcom/amazon/bivis/middleware/ble/peripheral/KPeripheralGattEvent$OnCharacteristicWritten;", "Lcom/amazon/bivis/middleware/ble/peripheral/KPeripheralGattEvent$OnConnectionStateChange;", "Lcom/amazon/bivis/middleware/ble/peripheral/KPeripheralGattEvent$OnMtuChanged;", "Lcom/amazon/bivis/middleware/ble/peripheral/KPeripheralGattEvent$OnNotificationSent;", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class KPeripheralGattEvent {
    private final int status;

    /* JADX INFO: compiled from: KPeripheralGatt.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/bivis/middleware/ble/peripheral/KPeripheralGattEvent$OnCharacteristicWritten;", "Lcom/amazon/bivis/middleware/ble/peripheral/KPeripheralGattEvent;", "serviceUuid", "Ljava/util/UUID;", "uuid", TypedValues.CycleType.S_WAVE_OFFSET, "", "value", "", "<init>", "(Ljava/util/UUID;Ljava/util/UUID;I[B)V", "getServiceUuid", "()Ljava/util/UUID;", "getUuid", "getOffset", "()I", "getValue", "()[B", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnCharacteristicWritten extends KPeripheralGattEvent {
        private final int offset;
        private final UUID serviceUuid;
        private final UUID uuid;
        private final byte[] value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnCharacteristicWritten(UUID serviceUuid, UUID uuid, int i2, byte[] value) {
            super(0, null);
            Intrinsics.checkNotNullParameter(serviceUuid, "serviceUuid");
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            Intrinsics.checkNotNullParameter(value, "value");
            this.serviceUuid = serviceUuid;
            this.uuid = uuid;
            this.offset = i2;
            this.value = value;
        }

        public final int getOffset() {
            return this.offset;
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

    /* JADX INFO: compiled from: KPeripheralGatt.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/bivis/middleware/ble/peripheral/KPeripheralGattEvent$OnConnectionStateChange;", "Lcom/amazon/bivis/middleware/ble/peripheral/KPeripheralGattEvent;", "newState", "", "status", "<init>", "(II)V", "getNewState", "()I", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnConnectionStateChange extends KPeripheralGattEvent {
        private final int newState;

        public OnConnectionStateChange(int i2, int i3) {
            super(i3, null);
            this.newState = i2;
        }

        public final int getNewState() {
            return this.newState;
        }
    }

    /* JADX INFO: compiled from: KPeripheralGatt.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/bivis/middleware/ble/peripheral/KPeripheralGattEvent$OnMtuChanged;", "Lcom/amazon/bivis/middleware/ble/peripheral/KPeripheralGattEvent;", "mtu", "", "<init>", "(I)V", "getMtu", "()I", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnMtuChanged extends KPeripheralGattEvent {
        private final int mtu;

        public OnMtuChanged(int i2) {
            super(0, null);
            this.mtu = i2;
        }

        public final int getMtu() {
            return this.mtu;
        }
    }

    /* JADX INFO: compiled from: KPeripheralGatt.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/bivis/middleware/ble/peripheral/KPeripheralGattEvent$OnNotificationSent;", "Lcom/amazon/bivis/middleware/ble/peripheral/KPeripheralGattEvent;", "status", "", "<init>", "(I)V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnNotificationSent extends KPeripheralGattEvent {
        public OnNotificationSent(int i2) {
            super(i2, null);
        }
    }

    private KPeripheralGattEvent(int i2) {
        this.status = i2;
    }

    public /* synthetic */ KPeripheralGattEvent(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }

    private final boolean isSuccess() {
        return this.status == 0;
    }

    public final void assertSuccess() throws KGattException {
        if (isSuccess()) {
            return;
        }
        throw new KGattException(MAPAuthenticator$3$$ExternalSyntheticOutline0.m(this.status, "Operation ", getClass().getSimpleName(), " failed with status "), 0, null, 6, null);
    }

    public final int getStatus() {
        return this.status;
    }
}
