package com.citibox.devices.domain.models;

import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinishedReason.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00072\u00020\u0001:\b\u0007\b\t\n\u000b\f\r\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0007\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/citibox/devices/domain/models/FinishedReason;", "", "", "state", "Ljava/lang/String;", "getState", "()Ljava/lang/String;", "Companion", "DeviceDisconnected", "ErrorBleNotAvailable", "ErrorConnection", "ErrorDevice", "ErrorPermissions", "GrantedPermissions", "UnknownError", "Lcom/citibox/devices/domain/models/FinishedReason$DeviceDisconnected;", "Lcom/citibox/devices/domain/models/FinishedReason$ErrorBleNotAvailable;", "Lcom/citibox/devices/domain/models/FinishedReason$ErrorConnection;", "Lcom/citibox/devices/domain/models/FinishedReason$ErrorDevice;", "Lcom/citibox/devices/domain/models/FinishedReason$ErrorPermissions;", "Lcom/citibox/devices/domain/models/FinishedReason$GrantedPermissions;", "Lcom/citibox/devices/domain/models/FinishedReason$UnknownError;", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class FinishedReason {
    public static final String BLE_NOT_AVAILABLE = "ble_not_available";
    public static final String BLE_PERMISSIONS_DENIED = "ble_permissions_denied";
    public static final String BLE_PERMISSIONS_GRANTED = "ble_permissions_granted";
    public static final String DISCONNECTED = "disconnected";
    public static final String ERROR_CONNECTION = "error_connection";
    public static final String ERROR_DEVICE = "error_device";
    public static final String UNKNOWN_ERROR = "unknown_error";
    public final String state;

    /* JADX INFO: compiled from: FinishedReason.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/citibox/devices/domain/models/FinishedReason$DeviceDisconnected;", "Lcom/citibox/devices/domain/models/FinishedReason;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class DeviceDisconnected extends FinishedReason {
        public static final DeviceDisconnected INSTANCE = new DeviceDisconnected();

        private DeviceDisconnected() {
            super(FinishedReason.DISCONNECTED, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DeviceDisconnected);
        }

        public int hashCode() {
            return 1598518739;
        }

        public String toString() {
            return "DeviceDisconnected";
        }
    }

    /* JADX INFO: compiled from: FinishedReason.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/citibox/devices/domain/models/FinishedReason$ErrorBleNotAvailable;", "Lcom/citibox/devices/domain/models/FinishedReason;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ErrorBleNotAvailable extends FinishedReason {
        public static final ErrorBleNotAvailable INSTANCE = new ErrorBleNotAvailable();

        private ErrorBleNotAvailable() {
            super(FinishedReason.BLE_NOT_AVAILABLE, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ErrorBleNotAvailable);
        }

        public int hashCode() {
            return 1578358955;
        }

        public String toString() {
            return "ErrorBleNotAvailable";
        }
    }

    /* JADX INFO: compiled from: FinishedReason.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/citibox/devices/domain/models/FinishedReason$ErrorConnection;", "Lcom/citibox/devices/domain/models/FinishedReason;", "error", "", EzetapConstants.CODE, "", "(Ljava/lang/String;I)V", "getCode", "()I", "getError", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ErrorConnection extends FinishedReason {
        public final int code;
        public final String error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorConnection(String error, int i2) {
            super(FinishedReason.ERROR_CONNECTION, null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
            this.code = i2;
        }

        public static /* synthetic */ ErrorConnection copy$default(ErrorConnection errorConnection, String str, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = errorConnection.error;
            }
            if ((i3 & 2) != 0) {
                i2 = errorConnection.code;
            }
            return errorConnection.copy(str, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        public final ErrorConnection copy(String error, int code) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new ErrorConnection(error, code);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorConnection)) {
                return false;
            }
            ErrorConnection errorConnection = (ErrorConnection) other;
            return Intrinsics.areEqual(this.error, errorConnection.error) && this.code == errorConnection.code;
        }

        public final int getCode() {
            return this.code;
        }

        public final String getError() {
            return this.error;
        }

        public int hashCode() {
            return Integer.hashCode(this.code) + (this.error.hashCode() * 31);
        }

        public String toString() {
            return AudioConfigUtil$$ExternalSyntheticOutline0.m(this.code, "ErrorConnection(error=", this.error, ", code=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: FinishedReason.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/citibox/devices/domain/models/FinishedReason$ErrorDevice;", "Lcom/citibox/devices/domain/models/FinishedReason;", "error", "", "(Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ErrorDevice extends FinishedReason {
        public final String error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorDevice(String error) {
            super(FinishedReason.ERROR_DEVICE, null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public static /* synthetic */ ErrorDevice copy$default(ErrorDevice errorDevice, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = errorDevice.error;
            }
            return errorDevice.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final ErrorDevice copy(String error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new ErrorDevice(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorDevice) && Intrinsics.areEqual(this.error, ((ErrorDevice) other).error);
        }

        public final String getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ErrorDevice(error=", this.error, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: FinishedReason.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/citibox/devices/domain/models/FinishedReason$ErrorPermissions;", "Lcom/citibox/devices/domain/models/FinishedReason;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ErrorPermissions extends FinishedReason {
        public static final ErrorPermissions INSTANCE = new ErrorPermissions();

        private ErrorPermissions() {
            super(FinishedReason.BLE_PERMISSIONS_DENIED, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ErrorPermissions);
        }

        public int hashCode() {
            return -205194242;
        }

        public String toString() {
            return "ErrorPermissions";
        }
    }

    /* JADX INFO: compiled from: FinishedReason.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/citibox/devices/domain/models/FinishedReason$GrantedPermissions;", "Lcom/citibox/devices/domain/models/FinishedReason;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class GrantedPermissions extends FinishedReason {
        public static final GrantedPermissions INSTANCE = new GrantedPermissions();

        private GrantedPermissions() {
            super(FinishedReason.BLE_PERMISSIONS_GRANTED, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof GrantedPermissions);
        }

        public int hashCode() {
            return -157951765;
        }

        public String toString() {
            return "GrantedPermissions";
        }
    }

    /* JADX INFO: compiled from: FinishedReason.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/citibox/devices/domain/models/FinishedReason$UnknownError;", "Lcom/citibox/devices/domain/models/FinishedReason;", "error", "", "(Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class UnknownError extends FinishedReason {
        public final String error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnknownError(String error) {
            super(FinishedReason.UNKNOWN_ERROR, null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public static /* synthetic */ UnknownError copy$default(UnknownError unknownError, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = unknownError.error;
            }
            return unknownError.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final UnknownError copy(String error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new UnknownError(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UnknownError) && Intrinsics.areEqual(this.error, ((UnknownError) other).error);
        }

        public final String getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("UnknownError(error=", this.error, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public FinishedReason(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this.state = str;
    }

    public final String getState() {
        return this.state;
    }
}
