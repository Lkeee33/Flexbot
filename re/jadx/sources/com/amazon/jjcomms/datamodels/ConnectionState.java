package com.amazon.jjcomms.datamodels;

import com.amazon.rabbit.android.accessinformation.citibox.CitiboxSdkWrapperImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: States.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\b\u0002\u0003\u0004\u0005\u0006\u0007\b\t\u0082\u0001\u0007\n\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/jjcomms/datamodels/ConnectionState;", "", "NoPairedDevice", "Disconnected", "DisconnectedManually", "Pairing", "Connecting", "Connected", "Error", "ConnectionError", "Lcom/amazon/jjcomms/datamodels/ConnectionState$Connected;", "Lcom/amazon/jjcomms/datamodels/ConnectionState$Connecting;", "Lcom/amazon/jjcomms/datamodels/ConnectionState$Disconnected;", "Lcom/amazon/jjcomms/datamodels/ConnectionState$DisconnectedManually;", "Lcom/amazon/jjcomms/datamodels/ConnectionState$Error;", "Lcom/amazon/jjcomms/datamodels/ConnectionState$NoPairedDevice;", "Lcom/amazon/jjcomms/datamodels/ConnectionState$Pairing;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ConnectionState {

    /* JADX INFO: compiled from: States.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/jjcomms/datamodels/ConnectionState$Connected;", "Lcom/amazon/jjcomms/datamodels/ConnectionState;", "deviceInfo", "Lcom/amazon/jjcomms/datamodels/DeviceInfo;", "attempts", "", "<init>", "(Lcom/amazon/jjcomms/datamodels/DeviceInfo;I)V", "getDeviceInfo", "()Lcom/amazon/jjcomms/datamodels/DeviceInfo;", "getAttempts", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Connected implements ConnectionState {
        private final int attempts;
        private final DeviceInfo deviceInfo;

        /* JADX WARN: Multi-variable type inference failed */
        public Connected() {
            this(null, 0, 3, 0 == true ? 1 : 0);
        }

        public Connected(DeviceInfo deviceInfo, int i2) {
            this.deviceInfo = deviceInfo;
            this.attempts = i2;
        }

        public /* synthetic */ Connected(DeviceInfo deviceInfo, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? null : deviceInfo, (i3 & 2) != 0 ? 0 : i2);
        }

        public static /* synthetic */ Connected copy$default(Connected connected, DeviceInfo deviceInfo, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                deviceInfo = connected.deviceInfo;
            }
            if ((i3 & 2) != 0) {
                i2 = connected.attempts;
            }
            return connected.copy(deviceInfo, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DeviceInfo getDeviceInfo() {
            return this.deviceInfo;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getAttempts() {
            return this.attempts;
        }

        public final Connected copy(DeviceInfo deviceInfo, int attempts) {
            return new Connected(deviceInfo, attempts);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Connected)) {
                return false;
            }
            Connected connected = (Connected) other;
            return Intrinsics.areEqual(this.deviceInfo, connected.deviceInfo) && this.attempts == connected.attempts;
        }

        public final int getAttempts() {
            return this.attempts;
        }

        public final DeviceInfo getDeviceInfo() {
            return this.deviceInfo;
        }

        public int hashCode() {
            DeviceInfo deviceInfo = this.deviceInfo;
            return Integer.hashCode(this.attempts) + ((deviceInfo == null ? 0 : deviceInfo.hashCode()) * 31);
        }

        public String toString() {
            return "Connected(deviceInfo=" + this.deviceInfo + ", attempts=" + this.attempts + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: States.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/jjcomms/datamodels/ConnectionState$Connecting;", "Lcom/amazon/jjcomms/datamodels/ConnectionState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Connecting implements ConnectionState {
        public static final Connecting INSTANCE = new Connecting();

        private Connecting() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Connecting);
        }

        public int hashCode() {
            return -1165830167;
        }

        public String toString() {
            return "Connecting";
        }
    }

    /* JADX INFO: compiled from: States.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError;", "", "DeviceNotFound", "ConnectionFailed", CitiboxSdkWrapperImpl.TIMEOUT_REASON, "PermissionDenied", "BluetoothOff", "ExceptionThrown", "Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError$BluetoothOff;", "Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError$ConnectionFailed;", "Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError$DeviceNotFound;", "Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError$ExceptionThrown;", "Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError$PermissionDenied;", "Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError$Timeout;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ConnectionError {

        /* JADX INFO: compiled from: States.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError$BluetoothOff;", "Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class BluetoothOff implements ConnectionError {
            public static final BluetoothOff INSTANCE = new BluetoothOff();

            private BluetoothOff() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof BluetoothOff);
            }

            public int hashCode() {
                return 612881558;
            }

            public String toString() {
                return "BluetoothOff";
            }
        }

        /* JADX INFO: compiled from: States.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError$ConnectionFailed;", "Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ConnectionFailed implements ConnectionError {
            public static final ConnectionFailed INSTANCE = new ConnectionFailed();

            private ConnectionFailed() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ConnectionFailed);
            }

            public int hashCode() {
                return 1646593776;
            }

            public String toString() {
                return "ConnectionFailed";
            }
        }

        /* JADX INFO: compiled from: States.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError$DeviceNotFound;", "Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError;", "deviceName", "", "<init>", "(Ljava/lang/String;)V", "getDeviceName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class DeviceNotFound implements ConnectionError {
            private final String deviceName;

            public DeviceNotFound(String deviceName) {
                Intrinsics.checkNotNullParameter(deviceName, "deviceName");
                this.deviceName = deviceName;
            }

            public static /* synthetic */ DeviceNotFound copy$default(DeviceNotFound deviceNotFound, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = deviceNotFound.deviceName;
                }
                return deviceNotFound.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getDeviceName() {
                return this.deviceName;
            }

            public final DeviceNotFound copy(String deviceName) {
                Intrinsics.checkNotNullParameter(deviceName, "deviceName");
                return new DeviceNotFound(deviceName);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DeviceNotFound) && Intrinsics.areEqual(this.deviceName, ((DeviceNotFound) other).deviceName);
            }

            public final String getDeviceName() {
                return this.deviceName;
            }

            public int hashCode() {
                return this.deviceName.hashCode();
            }

            public String toString() {
                return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("DeviceNotFound(deviceName=", this.deviceName, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        /* JADX INFO: compiled from: States.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError$ExceptionThrown;", "Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "getException", "()Ljava/lang/Exception;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class ExceptionThrown implements ConnectionError {
            private final Exception exception;

            public ExceptionThrown(Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.exception = exception;
            }

            public final Exception getException() {
                return this.exception;
            }
        }

        /* JADX INFO: compiled from: States.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError$PermissionDenied;", "Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class PermissionDenied implements ConnectionError {
            public static final PermissionDenied INSTANCE = new PermissionDenied();

            private PermissionDenied() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof PermissionDenied);
            }

            public int hashCode() {
                return 1653111935;
            }

            public String toString() {
                return "PermissionDenied";
            }
        }

        /* JADX INFO: compiled from: States.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError$Timeout;", "Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Timeout implements ConnectionError {
            public static final Timeout INSTANCE = new Timeout();

            private Timeout() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Timeout);
            }

            public int hashCode() {
                return -53581940;
            }

            public String toString() {
                return CitiboxSdkWrapperImpl.TIMEOUT_REASON;
            }
        }
    }

    /* JADX INFO: compiled from: States.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/jjcomms/datamodels/ConnectionState$Disconnected;", "Lcom/amazon/jjcomms/datamodels/ConnectionState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Disconnected implements ConnectionState {
        public static final Disconnected INSTANCE = new Disconnected();

        private Disconnected() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Disconnected);
        }

        public int hashCode() {
            return 1614184236;
        }

        public String toString() {
            return "Disconnected";
        }
    }

    /* JADX INFO: compiled from: States.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/jjcomms/datamodels/ConnectionState$DisconnectedManually;", "Lcom/amazon/jjcomms/datamodels/ConnectionState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DisconnectedManually implements ConnectionState {
        public static final DisconnectedManually INSTANCE = new DisconnectedManually();

        private DisconnectedManually() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DisconnectedManually);
        }

        public int hashCode() {
            return 1163203359;
        }

        public String toString() {
            return "DisconnectedManually";
        }
    }

    /* JADX INFO: compiled from: States.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/jjcomms/datamodels/ConnectionState$Error;", "Lcom/amazon/jjcomms/datamodels/ConnectionState;", "error", "Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError;", "<init>", "(Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError;)V", "getError", "()Lcom/amazon/jjcomms/datamodels/ConnectionState$ConnectionError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Error implements ConnectionState {
        private final ConnectionError error;

        public Error(ConnectionError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public static /* synthetic */ Error copy$default(Error error, ConnectionError connectionError, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                connectionError = error.error;
            }
            return error.copy(connectionError);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ConnectionError getError() {
            return this.error;
        }

        public final Error copy(ConnectionError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Error(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.error, ((Error) other).error);
        }

        public final ConnectionError getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Error(error=" + this.error + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: States.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/jjcomms/datamodels/ConnectionState$NoPairedDevice;", "Lcom/amazon/jjcomms/datamodels/ConnectionState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NoPairedDevice implements ConnectionState {
        public static final NoPairedDevice INSTANCE = new NoPairedDevice();

        private NoPairedDevice() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NoPairedDevice);
        }

        public int hashCode() {
            return -451744319;
        }

        public String toString() {
            return "NoPairedDevice";
        }
    }

    /* JADX INFO: compiled from: States.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/jjcomms/datamodels/ConnectionState$Pairing;", "Lcom/amazon/jjcomms/datamodels/ConnectionState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Pairing implements ConnectionState {
        public static final Pairing INSTANCE = new Pairing();

        private Pairing() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Pairing);
        }

        public int hashCode() {
            return 1641786167;
        }

        public String toString() {
            return "Pairing";
        }
    }
}
