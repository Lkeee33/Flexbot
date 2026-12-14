package com.amazon.helperdomainservice.messagebus;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PairWithHelperResponseRecordV2.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/PairWithHelperResponseRecordV2;", "", "helperShortSessionId", "", "status", "Lcom/amazon/helperdomainservice/messagebus/ResponseStatusV2;", "failureReason", "Lcom/amazon/helperdomainservice/messagebus/PairWithHelperFailureReason;", "helperDeviceId", "helperTransporterId", "(Ljava/lang/String;Lcom/amazon/helperdomainservice/messagebus/ResponseStatusV2;Lcom/amazon/helperdomainservice/messagebus/PairWithHelperFailureReason;Ljava/lang/String;Ljava/lang/String;)V", "getFailureReason", "()Lcom/amazon/helperdomainservice/messagebus/PairWithHelperFailureReason;", "getHelperDeviceId", "()Ljava/lang/String;", "getHelperShortSessionId", "getHelperTransporterId", "getStatus", "()Lcom/amazon/helperdomainservice/messagebus/ResponseStatusV2;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class PairWithHelperResponseRecordV2 {
    private final PairWithHelperFailureReason failureReason;
    private final String helperDeviceId;
    private final String helperShortSessionId;
    private final String helperTransporterId;
    private final ResponseStatusV2 status;

    public PairWithHelperResponseRecordV2(String str, ResponseStatusV2 responseStatusV2) {
        this(str, responseStatusV2, null, null, null, 28, null);
    }

    public PairWithHelperResponseRecordV2(String str, ResponseStatusV2 responseStatusV2, PairWithHelperFailureReason pairWithHelperFailureReason) {
        this(str, responseStatusV2, pairWithHelperFailureReason, null, null, 24, null);
    }

    public PairWithHelperResponseRecordV2(String str, ResponseStatusV2 responseStatusV2, PairWithHelperFailureReason pairWithHelperFailureReason, String str2) {
        this(str, responseStatusV2, pairWithHelperFailureReason, str2, null, 16, null);
    }

    public PairWithHelperResponseRecordV2(String helperShortSessionId, ResponseStatusV2 status, PairWithHelperFailureReason pairWithHelperFailureReason, String str, String str2) {
        Intrinsics.checkParameterIsNotNull(helperShortSessionId, "helperShortSessionId");
        Intrinsics.checkParameterIsNotNull(status, "status");
        this.helperShortSessionId = helperShortSessionId;
        this.status = status;
        this.failureReason = pairWithHelperFailureReason;
        this.helperDeviceId = str;
        this.helperTransporterId = str2;
    }

    public /* synthetic */ PairWithHelperResponseRecordV2(String str, ResponseStatusV2 responseStatusV2, PairWithHelperFailureReason pairWithHelperFailureReason, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, responseStatusV2, (i2 & 4) != 0 ? null : pairWithHelperFailureReason, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : str3);
    }

    public static /* synthetic */ PairWithHelperResponseRecordV2 copy$default(PairWithHelperResponseRecordV2 pairWithHelperResponseRecordV2, String str, ResponseStatusV2 responseStatusV2, PairWithHelperFailureReason pairWithHelperFailureReason, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pairWithHelperResponseRecordV2.helperShortSessionId;
        }
        if ((i2 & 2) != 0) {
            responseStatusV2 = pairWithHelperResponseRecordV2.status;
        }
        if ((i2 & 4) != 0) {
            pairWithHelperFailureReason = pairWithHelperResponseRecordV2.failureReason;
        }
        if ((i2 & 8) != 0) {
            str2 = pairWithHelperResponseRecordV2.helperDeviceId;
        }
        if ((i2 & 16) != 0) {
            str3 = pairWithHelperResponseRecordV2.helperTransporterId;
        }
        String str4 = str3;
        PairWithHelperFailureReason pairWithHelperFailureReason2 = pairWithHelperFailureReason;
        return pairWithHelperResponseRecordV2.copy(str, responseStatusV2, pairWithHelperFailureReason2, str2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHelperShortSessionId() {
        return this.helperShortSessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ResponseStatusV2 getStatus() {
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

    public final PairWithHelperResponseRecordV2 copy(String helperShortSessionId, ResponseStatusV2 status, PairWithHelperFailureReason failureReason, String helperDeviceId, String helperTransporterId) {
        Intrinsics.checkParameterIsNotNull(helperShortSessionId, "helperShortSessionId");
        Intrinsics.checkParameterIsNotNull(status, "status");
        return new PairWithHelperResponseRecordV2(helperShortSessionId, status, failureReason, helperDeviceId, helperTransporterId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PairWithHelperResponseRecordV2)) {
            return false;
        }
        PairWithHelperResponseRecordV2 pairWithHelperResponseRecordV2 = (PairWithHelperResponseRecordV2) other;
        return Intrinsics.areEqual(this.helperShortSessionId, pairWithHelperResponseRecordV2.helperShortSessionId) && Intrinsics.areEqual(this.status, pairWithHelperResponseRecordV2.status) && Intrinsics.areEqual(this.failureReason, pairWithHelperResponseRecordV2.failureReason) && Intrinsics.areEqual(this.helperDeviceId, pairWithHelperResponseRecordV2.helperDeviceId) && Intrinsics.areEqual(this.helperTransporterId, pairWithHelperResponseRecordV2.helperTransporterId);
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

    public final ResponseStatusV2 getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.helperShortSessionId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        ResponseStatusV2 responseStatusV2 = this.status;
        int iHashCode2 = (iHashCode + (responseStatusV2 != null ? responseStatusV2.hashCode() : 0)) * 31;
        PairWithHelperFailureReason pairWithHelperFailureReason = this.failureReason;
        int iHashCode3 = (iHashCode2 + (pairWithHelperFailureReason != null ? pairWithHelperFailureReason.hashCode() : 0)) * 31;
        String str2 = this.helperDeviceId;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.helperTransporterId;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PairWithHelperResponseRecordV2(helperShortSessionId=");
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
