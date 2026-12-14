package com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LivenessSessionRequest.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessSessionRequest;", "", "requestId", "", "request", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest;", "deviceInfo", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/DeviceInfo;", "reservationId", "<init>", "(Ljava/lang/String;Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest;Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/DeviceInfo;Ljava/lang/String;)V", "getRequestId", "()Ljava/lang/String;", "getRequest", "()Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest;", "getDeviceInfo", "()Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/DeviceInfo;", "getReservationId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LivenessSessionRequest {
    public static final int $stable = 0;
    private final DeviceInfo deviceInfo;
    private final LivenessRequest request;
    private final String requestId;
    private final String reservationId;

    public LivenessSessionRequest(String requestId, LivenessRequest request, DeviceInfo deviceInfo, String str) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        this.requestId = requestId;
        this.request = request;
        this.deviceInfo = deviceInfo;
        this.reservationId = str;
    }

    public /* synthetic */ LivenessSessionRequest(String str, LivenessRequest livenessRequest, DeviceInfo deviceInfo, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, livenessRequest, deviceInfo, (i2 & 8) != 0 ? null : str2);
    }

    public static /* synthetic */ LivenessSessionRequest copy$default(LivenessSessionRequest livenessSessionRequest, String str, LivenessRequest livenessRequest, DeviceInfo deviceInfo, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = livenessSessionRequest.requestId;
        }
        if ((i2 & 2) != 0) {
            livenessRequest = livenessSessionRequest.request;
        }
        if ((i2 & 4) != 0) {
            deviceInfo = livenessSessionRequest.deviceInfo;
        }
        if ((i2 & 8) != 0) {
            str2 = livenessSessionRequest.reservationId;
        }
        return livenessSessionRequest.copy(str, livenessRequest, deviceInfo, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LivenessRequest getRequest() {
        return this.request;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReservationId() {
        return this.reservationId;
    }

    public final LivenessSessionRequest copy(String requestId, LivenessRequest request, DeviceInfo deviceInfo, String reservationId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        return new LivenessSessionRequest(requestId, request, deviceInfo, reservationId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LivenessSessionRequest)) {
            return false;
        }
        LivenessSessionRequest livenessSessionRequest = (LivenessSessionRequest) other;
        return Intrinsics.areEqual(this.requestId, livenessSessionRequest.requestId) && Intrinsics.areEqual(this.request, livenessSessionRequest.request) && Intrinsics.areEqual(this.deviceInfo, livenessSessionRequest.deviceInfo) && Intrinsics.areEqual(this.reservationId, livenessSessionRequest.reservationId);
    }

    public final DeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    public final LivenessRequest getRequest() {
        return this.request;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getReservationId() {
        return this.reservationId;
    }

    public int hashCode() {
        int iHashCode = (this.deviceInfo.hashCode() + ((this.request.hashCode() + (this.requestId.hashCode() * 31)) * 31)) * 31;
        String str = this.reservationId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LivenessSessionRequest(requestId=" + this.requestId + ", request=" + this.request + ", deviceInfo=" + this.deviceInfo + ", reservationId=" + this.reservationId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
