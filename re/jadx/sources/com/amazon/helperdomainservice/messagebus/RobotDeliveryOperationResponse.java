package com.amazon.helperdomainservice.messagebus;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RobotDeliveryOperationResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/RobotDeliveryOperationResponse;", "", "status", "Lcom/amazon/helperdomainservice/messagebus/ResponseStatus;", "failureReason", "Lcom/amazon/helperdomainservice/messagebus/RobotDeliveryOperationFailureReason;", "missionId", "", "(Lcom/amazon/helperdomainservice/messagebus/ResponseStatus;Lcom/amazon/helperdomainservice/messagebus/RobotDeliveryOperationFailureReason;Ljava/lang/String;)V", "getFailureReason", "()Lcom/amazon/helperdomainservice/messagebus/RobotDeliveryOperationFailureReason;", "getMissionId", "()Ljava/lang/String;", "getStatus", "()Lcom/amazon/helperdomainservice/messagebus/ResponseStatus;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class RobotDeliveryOperationResponse {
    private final RobotDeliveryOperationFailureReason failureReason;
    private final String missionId;
    private final ResponseStatus status;

    public RobotDeliveryOperationResponse(ResponseStatus responseStatus) {
        this(responseStatus, null, null, 6, null);
    }

    public RobotDeliveryOperationResponse(ResponseStatus responseStatus, RobotDeliveryOperationFailureReason robotDeliveryOperationFailureReason) {
        this(responseStatus, robotDeliveryOperationFailureReason, null, 4, null);
    }

    public RobotDeliveryOperationResponse(ResponseStatus status, RobotDeliveryOperationFailureReason robotDeliveryOperationFailureReason, String str) {
        Intrinsics.checkParameterIsNotNull(status, "status");
        this.status = status;
        this.failureReason = robotDeliveryOperationFailureReason;
        this.missionId = str;
    }

    public /* synthetic */ RobotDeliveryOperationResponse(ResponseStatus responseStatus, RobotDeliveryOperationFailureReason robotDeliveryOperationFailureReason, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(responseStatus, (i2 & 2) != 0 ? null : robotDeliveryOperationFailureReason, (i2 & 4) != 0 ? null : str);
    }

    public static /* synthetic */ RobotDeliveryOperationResponse copy$default(RobotDeliveryOperationResponse robotDeliveryOperationResponse, ResponseStatus responseStatus, RobotDeliveryOperationFailureReason robotDeliveryOperationFailureReason, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            responseStatus = robotDeliveryOperationResponse.status;
        }
        if ((i2 & 2) != 0) {
            robotDeliveryOperationFailureReason = robotDeliveryOperationResponse.failureReason;
        }
        if ((i2 & 4) != 0) {
            str = robotDeliveryOperationResponse.missionId;
        }
        return robotDeliveryOperationResponse.copy(responseStatus, robotDeliveryOperationFailureReason, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResponseStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RobotDeliveryOperationFailureReason getFailureReason() {
        return this.failureReason;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMissionId() {
        return this.missionId;
    }

    public final RobotDeliveryOperationResponse copy(ResponseStatus status, RobotDeliveryOperationFailureReason failureReason, String missionId) {
        Intrinsics.checkParameterIsNotNull(status, "status");
        return new RobotDeliveryOperationResponse(status, failureReason, missionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotDeliveryOperationResponse)) {
            return false;
        }
        RobotDeliveryOperationResponse robotDeliveryOperationResponse = (RobotDeliveryOperationResponse) other;
        return Intrinsics.areEqual(this.status, robotDeliveryOperationResponse.status) && Intrinsics.areEqual(this.failureReason, robotDeliveryOperationResponse.failureReason) && Intrinsics.areEqual(this.missionId, robotDeliveryOperationResponse.missionId);
    }

    public final RobotDeliveryOperationFailureReason getFailureReason() {
        return this.failureReason;
    }

    public final String getMissionId() {
        return this.missionId;
    }

    public final ResponseStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        ResponseStatus responseStatus = this.status;
        int iHashCode = (responseStatus != null ? responseStatus.hashCode() : 0) * 31;
        RobotDeliveryOperationFailureReason robotDeliveryOperationFailureReason = this.failureReason;
        int iHashCode2 = (iHashCode + (robotDeliveryOperationFailureReason != null ? robotDeliveryOperationFailureReason.hashCode() : 0)) * 31;
        String str = this.missionId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RobotDeliveryOperationResponse(status=");
        sb.append(this.status);
        sb.append(", failureReason=");
        sb.append(this.failureReason);
        sb.append(", missionId=");
        return G$$ExternalSyntheticOutline0.m(sb, this.missionId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
