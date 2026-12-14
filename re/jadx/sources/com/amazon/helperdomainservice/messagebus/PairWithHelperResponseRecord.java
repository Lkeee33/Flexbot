package com.amazon.helperdomainservice.messagebus;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PairWithHelperResponseRecord.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/PairWithHelperResponseRecord;", "", "helperShortSessionId", "", "status", "Lcom/amazon/helperdomainservice/messagebus/ResponseStatus;", "failureReason", "Lcom/amazon/helperdomainservice/messagebus/PairWithHelperFailureReason;", "helperDeviceId", "helperTransporterId", "(Ljava/lang/String;Lcom/amazon/helperdomainservice/messagebus/ResponseStatus;Lcom/amazon/helperdomainservice/messagebus/PairWithHelperFailureReason;Ljava/lang/String;Ljava/lang/String;)V", "getFailureReason", "()Lcom/amazon/helperdomainservice/messagebus/PairWithHelperFailureReason;", "getHelperDeviceId", "()Ljava/lang/String;", "getHelperShortSessionId", "getHelperTransporterId", "getStatus", "()Lcom/amazon/helperdomainservice/messagebus/ResponseStatus;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class PairWithHelperResponseRecord {
    private final PairWithHelperFailureReason failureReason;
    private final String helperDeviceId;
    private final String helperShortSessionId;
    private final String helperTransporterId;
    private final ResponseStatus status;

    public PairWithHelperResponseRecord(String str, ResponseStatus responseStatus) {
        this(str, responseStatus, null, null, null, 28, null);
    }

    public PairWithHelperResponseRecord(String str, ResponseStatus responseStatus, PairWithHelperFailureReason pairWithHelperFailureReason) {
        this(str, responseStatus, pairWithHelperFailureReason, null, null, 24, null);
    }

    public PairWithHelperResponseRecord(String str, ResponseStatus responseStatus, PairWithHelperFailureReason pairWithHelperFailureReason, String str2) {
        this(str, responseStatus, pairWithHelperFailureReason, str2, null, 16, null);
    }

    public PairWithHelperResponseRecord(String helperShortSessionId, ResponseStatus status, PairWithHelperFailureReason pairWithHelperFailureReason, String str, String str2) {
        Intrinsics.checkParameterIsNotNull(helperShortSessionId, "helperShortSessionId");
        Intrinsics.checkParameterIsNotNull(status, "status");
        this.helperShortSessionId = helperShortSessionId;
        this.status = status;
        this.failureReason = pairWithHelperFailureReason;
        this.helperDeviceId = str;
        this.helperTransporterId = str2;
    }

    public /* synthetic */ PairWithHelperResponseRecord(String str, ResponseStatus responseStatus, PairWithHelperFailureReason pairWithHelperFailureReason, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, responseStatus, (i2 & 4) != 0 ? null : pairWithHelperFailureReason, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : str3);
    }

    public static /* synthetic */ PairWithHelperResponseRecord copy$default(PairWithHelperResponseRecord pairWithHelperResponseRecord, String str, ResponseStatus responseStatus, PairWithHelperFailureReason pairWithHelperFailureReason, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pairWithHelperResponseRecord.helperShortSessionId;
        }
        if ((i2 & 2) != 0) {
            responseStatus = pairWithHelperResponseRecord.status;
        }
        if ((i2 & 4) != 0) {
            pairWithHelperFailureReason = pairWithHelperResponseRecord.failureReason;
        }
        if ((i2 & 8) != 0) {
            str2 = pairWithHelperResponseRecord.helperDeviceId;
        }
        if ((i2 & 16) != 0) {
            str3 = pairWithHelperResponseRecord.helperTransporterId;
        }
        String str4 = str3;
        PairWithHelperFailureReason pairWithHelperFailureReason2 = pairWithHelperFailureReason;
        return pairWithHelperResponseRecord.copy(str, responseStatus, pairWithHelperFailureReason2, str2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHelperShortSessionId() {
        return this.helperShortSessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ResponseStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PairWithHelperFailureReason getFailureReason() {
        return this.failureReason;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHelperDeviceId() {
        return this.helperDeviceId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHelperTransporterId() {
        return this.helperTransporterId;
    }

    public final PairWithHelperResponseRecord copy(String helperShortSessionId, ResponseStatus status, PairWithHelperFailureReason failureReason, String helperDeviceId, String helperTransporterId) {
        Intrinsics.checkParameterIsNotNull(helperShortSessionId, "helperShortSessionId");
        Intrinsics.checkParameterIsNotNull(status, "status");
        return new PairWithHelperResponseRecord(helperShortSessionId, status, failureReason, helperDeviceId, helperTransporterId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PairWithHelperResponseRecord)) {
            return false;
        }
        PairWithHelperResponseRecord pairWithHelperResponseRecord = (PairWithHelperResponseRecord) other;
        return Intrinsics.areEqual(this.helperShortSessionId, pairWithHelperResponseRecord.helperShortSessionId) && Intrinsics.areEqual(this.status, pairWithHelperResponseRecord.status) && Intrinsics.areEqual(this.failureReason, pairWithHelperResponseRecord.failureReason) && Intrinsics.areEqual(this.helperDeviceId, pairWithHelperResponseRecord.helperDeviceId) && Intrinsics.areEqual(this.helperTransporterId, pairWithHelperResponseRecord.helperTransporterId);
    }

    public final PairWithHelperFailureReason getFailureReason() {
        return this.failureReason;
    }

    public final String getHelperDeviceId() {
        return this.helperDeviceId;
    }

    public final String getHelperShortSessionId() {
        return this.helperShortSessionId;
    }

    public final String getHelperTransporterId() {
        return this.helperTransporterId;
    }

    public final ResponseStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.helperShortSessionId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        ResponseStatus responseStatus = this.status;
        int iHashCode2 = (iHashCode + (responseStatus != null ? responseStatus.hashCode() : 0)) * 31;
        PairWithHelperFailureReason pairWithHelperFailureReason = this.failureReason;
        int iHashCode3 = (iHashCode2 + (pairWithHelperFailureReason != null ? pairWithHelperFailureReason.hashCode() : 0)) * 31;
        String str2 = this.helperDeviceId;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.helperTransporterId;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PairWithHelperResponseRecord(helperShortSessionId=");
        sb.append(this.helperShortSessionId);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", failureReason=");
        sb.append(this.failureReason);
        sb.append(", helperDeviceId=");
        sb.append(this.helperDeviceId);
        sb.append(", helperTransporterId=");
        return G$$ExternalSyntheticOutline0.m(sb, this.helperTransporterId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
