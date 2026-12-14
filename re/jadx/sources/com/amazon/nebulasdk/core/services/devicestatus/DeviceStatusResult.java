package com.amazon.nebulasdk.core.services.devicestatus;

import com.amazon.nebulasdk.gateways.model.DeviceStatus;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureAccessDeviceStatusService.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/core/services/devicestatus/DeviceStatusResult;", "", CommunicationMetricFailedReason.SUCCESS, "InvalidInput", "Failure", "Lcom/amazon/nebulasdk/core/services/devicestatus/DeviceStatusResult$Failure;", "Lcom/amazon/nebulasdk/core/services/devicestatus/DeviceStatusResult$InvalidInput;", "Lcom/amazon/nebulasdk/core/services/devicestatus/DeviceStatusResult$Success;", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeviceStatusResult {

    /* JADX INFO: compiled from: SecureAccessDeviceStatusService.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/nebulasdk/core/services/devicestatus/DeviceStatusResult$Failure;", "Lcom/amazon/nebulasdk/core/services/devicestatus/DeviceStatusResult;", "retriable", "", "<init>", "(Z)V", "getRetriable", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failure implements DeviceStatusResult {
        private final boolean retriable;

        public Failure(boolean z2) {
            this.retriable = z2;
        }

        public static /* synthetic */ Failure copy$default(Failure failure, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = failure.retriable;
            }
            return failure.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getRetriable() {
            return this.retriable;
        }

        public final Failure copy(boolean retriable) {
            return new Failure(retriable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failure) && this.retriable == ((Failure) other).retriable;
        }

        public final boolean getRetriable() {
            return this.retriable;
        }

        public int hashCode() {
            return Boolean.hashCode(this.retriable);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Failure(retriable=", CrashDetailKeys.CLOSED_PARENTHESIS, this.retriable);
        }
    }

    /* JADX INFO: compiled from: SecureAccessDeviceStatusService.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/nebulasdk/core/services/devicestatus/DeviceStatusResult$InvalidInput;", "Lcom/amazon/nebulasdk/core/services/devicestatus/DeviceStatusResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InvalidInput implements DeviceStatusResult {
        public static final InvalidInput INSTANCE = new InvalidInput();

        private InvalidInput() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof InvalidInput);
        }

        public int hashCode() {
            return 1861420935;
        }

        public String toString() {
            return "InvalidInput";
        }
    }

    /* JADX INFO: compiled from: SecureAccessDeviceStatusService.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/nebulasdk/core/services/devicestatus/DeviceStatusResult$Success;", "Lcom/amazon/nebulasdk/core/services/devicestatus/DeviceStatusResult;", "status", "Lcom/amazon/nebulasdk/gateways/model/DeviceStatus;", "<init>", "(Lcom/amazon/nebulasdk/gateways/model/DeviceStatus;)V", "getStatus", "()Lcom/amazon/nebulasdk/gateways/model/DeviceStatus;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success implements DeviceStatusResult {
        private final DeviceStatus status;

        public Success(DeviceStatus status) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
        }

        public static /* synthetic */ Success copy$default(Success success, DeviceStatus deviceStatus, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                deviceStatus = success.status;
            }
            return success.copy(deviceStatus);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DeviceStatus getStatus() {
            return this.status;
        }

        public final Success copy(DeviceStatus status) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new Success(status);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && this.status == ((Success) other).status;
        }

        public final DeviceStatus getStatus() {
            return this.status;
        }

        public int hashCode() {
            return this.status.hashCode();
        }

        public String toString() {
            return "Success(status=" + this.status + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }
}
