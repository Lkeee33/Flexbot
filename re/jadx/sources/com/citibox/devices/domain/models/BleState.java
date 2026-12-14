package com.citibox.devices.domain.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.visualnav.internal.ui.tripsafety.TripSafetyMetricConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BleState.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00072\u00020\u0001:\u0007\u0007\b\t\n\u000b\f\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0006\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/citibox/devices/domain/models/BleState;", "", "", "state", "Ljava/lang/String;", "getState", "()Ljava/lang/String;", "Companion", "Connected", "Connecting", "DeviceEvent", "Finished", "Initialized", "Initializing", "Lcom/citibox/devices/domain/models/BleState$Connected;", "Lcom/citibox/devices/domain/models/BleState$Connecting;", "Lcom/citibox/devices/domain/models/BleState$DeviceEvent;", "Lcom/citibox/devices/domain/models/BleState$Finished;", "Lcom/citibox/devices/domain/models/BleState$Initialized;", "Lcom/citibox/devices/domain/models/BleState$Initializing;", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class BleState {

    @Deprecated
    public static final String CONNECTED = "connected";

    @Deprecated
    public static final String CONNECTING = "connecting";
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String EVENT = "event";

    @Deprecated
    public static final String FINISHED = "finished";

    @Deprecated
    public static final String INITIALIZED = "initialized";

    @Deprecated
    public static final String INITIALIZING = "initializing";
    public final String state;

    /* JADX INFO: compiled from: BleState.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/citibox/devices/domain/models/BleState$Companion;", "", "()V", "CONNECTED", "", "CONNECTING", "EVENT", TripSafetyMetricConstants.DISMISS_SOURCE_FINISHED, "INITIALIZED", "INITIALIZING", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: BleState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/citibox/devices/domain/models/BleState$Connected;", "Lcom/citibox/devices/domain/models/BleState;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Connected extends BleState {
        public static final Connected INSTANCE = new Connected();

        private Connected() {
            super(BleState.CONNECTED, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Connected);
        }

        public int hashCode() {
            return 1359873479;
        }

        public String toString() {
            return "Connected";
        }
    }

    /* JADX INFO: compiled from: BleState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/citibox/devices/domain/models/BleState$Connecting;", "Lcom/citibox/devices/domain/models/BleState;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Connecting extends BleState {
        public static final Connecting INSTANCE = new Connecting();

        private Connecting() {
            super(BleState.CONNECTING, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Connecting);
        }

        public int hashCode() {
            return -793590854;
        }

        public String toString() {
            return "Connecting";
        }
    }

    /* JADX INFO: compiled from: BleState.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/citibox/devices/domain/models/BleState$DeviceEvent;", "Lcom/citibox/devices/domain/models/BleState;", "event", "", "type", "Lcom/citibox/devices/domain/models/DeviceEventType;", "(ILcom/citibox/devices/domain/models/DeviceEventType;)V", "getEvent", "()I", "getType", "()Lcom/citibox/devices/domain/models/DeviceEventType;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class DeviceEvent extends BleState {
        public final int event;
        public final DeviceEventType type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeviceEvent(int i2, DeviceEventType type) {
            super("event", null);
            Intrinsics.checkNotNullParameter(type, "type");
            this.event = i2;
            this.type = type;
        }

        public static /* synthetic */ DeviceEvent copy$default(DeviceEvent deviceEvent, int i2, DeviceEventType deviceEventType, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = deviceEvent.event;
            }
            if ((i3 & 2) != 0) {
                deviceEventType = deviceEvent.type;
            }
            return deviceEvent.copy(i2, deviceEventType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getEvent() {
            return this.event;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final DeviceEventType getType() {
            return this.type;
        }

        public final DeviceEvent copy(int event, DeviceEventType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return new DeviceEvent(event, type);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeviceEvent)) {
                return false;
            }
            DeviceEvent deviceEvent = (DeviceEvent) other;
            return this.event == deviceEvent.event && this.type == deviceEvent.type;
        }

        public final int getEvent() {
            return this.event;
        }

        public final DeviceEventType getType() {
            return this.type;
        }

        public int hashCode() {
            return this.type.hashCode() + (Integer.hashCode(this.event) * 31);
        }

        public String toString() {
            return "DeviceEvent(event=" + this.event + ", type=" + this.type + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BleState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/citibox/devices/domain/models/BleState$Finished;", "Lcom/citibox/devices/domain/models/BleState;", "reason", "Lcom/citibox/devices/domain/models/FinishedReason;", "(Lcom/citibox/devices/domain/models/FinishedReason;)V", "getReason", "()Lcom/citibox/devices/domain/models/FinishedReason;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Finished extends BleState {
        public final FinishedReason reason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Finished(FinishedReason reason) {
            super(BleState.FINISHED, null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public static /* synthetic */ Finished copy$default(Finished finished, FinishedReason finishedReason, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                finishedReason = finished.reason;
            }
            return finished.copy(finishedReason);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FinishedReason getReason() {
            return this.reason;
        }

        public final Finished copy(FinishedReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Finished(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Finished) && Intrinsics.areEqual(this.reason, ((Finished) other).reason);
        }

        public final FinishedReason getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Finished(reason=" + this.reason + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BleState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/citibox/devices/domain/models/BleState$Initialized;", "Lcom/citibox/devices/domain/models/BleState;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Initialized extends BleState {
        public static final Initialized INSTANCE = new Initialized();

        private Initialized() {
            super(BleState.INITIALIZED, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Initialized);
        }

        public int hashCode() {
            return 677904914;
        }

        public String toString() {
            return "Initialized";
        }
    }

    /* JADX INFO: compiled from: BleState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/citibox/devices/domain/models/BleState$Initializing;", "Lcom/citibox/devices/domain/models/BleState;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Initializing extends BleState {
        public static final Initializing INSTANCE = new Initializing();

        private Initializing() {
            super(BleState.INITIALIZING, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Initializing);
        }

        public int hashCode() {
            return -459779889;
        }

        public String toString() {
            return "Initializing";
        }
    }

    public BleState(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this.state = str;
    }

    public final String getState() {
        return this.state;
    }
}
