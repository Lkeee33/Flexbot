package com.amazon.helperdomainservice.messagebus;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnPairWithHelperResponseRecord.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/UnPairWithHelperResponseRecord;", "", "helperShortSessionId", "", "status", "Lcom/amazon/helperdomainservice/messagebus/ResponseStatusV2;", "failureReason", "Lcom/amazon/helperdomainservice/messagebus/UnPairWithHelperFailureReason;", "(Ljava/lang/String;Lcom/amazon/helperdomainservice/messagebus/ResponseStatusV2;Lcom/amazon/helperdomainservice/messagebus/UnPairWithHelperFailureReason;)V", "getFailureReason", "()Lcom/amazon/helperdomainservice/messagebus/UnPairWithHelperFailureReason;", "getHelperShortSessionId", "()Ljava/lang/String;", "getStatus", "()Lcom/amazon/helperdomainservice/messagebus/ResponseStatusV2;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class UnPairWithHelperResponseRecord {
    private final UnPairWithHelperFailureReason failureReason;
    private final String helperShortSessionId;
    private final ResponseStatusV2 status;

    public UnPairWithHelperResponseRecord(String str, ResponseStatusV2 responseStatusV2) {
        this(str, responseStatusV2, null, 4, null);
    }

    public UnPairWithHelperResponseRecord(String helperShortSessionId, ResponseStatusV2 status, UnPairWithHelperFailureReason unPairWithHelperFailureReason) {
        Intrinsics.checkParameterIsNotNull(helperShortSessionId, "helperShortSessionId");
        Intrinsics.checkParameterIsNotNull(status, "status");
        this.helperShortSessionId = helperShortSessionId;
        this.status = status;
        this.failureReason = unPairWithHelperFailureReason;
    }

    public /* synthetic */ UnPairWithHelperResponseRecord(String str, ResponseStatusV2 responseStatusV2, UnPairWithHelperFailureReason unPairWithHelperFailureReason, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, responseStatusV2, (i2 & 4) != 0 ? null : unPairWithHelperFailureReason);
    }

    public static /* synthetic */ UnPairWithHelperResponseRecord copy$default(UnPairWithHelperResponseRecord unPairWithHelperResponseRecord, String str, ResponseStatusV2 responseStatusV2, UnPairWithHelperFailureReason unPairWithHelperFailureReason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = unPairWithHelperResponseRecord.helperShortSessionId;
        }
        if ((i2 & 2) != 0) {
            responseStatusV2 = unPairWithHelperResponseRecord.status;
        }
        if ((i2 & 4) != 0) {
            unPairWithHelperFailureReason = unPairWithHelperResponseRecord.failureReason;
        }
        return unPairWithHelperResponseRecord.copy(str, responseStatusV2, unPairWithHelperFailureReason);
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
    public final UnPairWithHelperFailureReason getFailureReason() {
        return this.failureReason;
    }

    public final UnPairWithHelperResponseRecord copy(String helperShortSessionId, ResponseStatusV2 status, UnPairWithHelperFailureReason failureReason) {
        Intrinsics.checkParameterIsNotNull(helperShortSessionId, "helperShortSessionId");
        Intrinsics.checkParameterIsNotNull(status, "status");
        return new UnPairWithHelperResponseRecord(helperShortSessionId, status, failureReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnPairWithHelperResponseRecord)) {
            return false;
        }
        UnPairWithHelperResponseRecord unPairWithHelperResponseRecord = (UnPairWithHelperResponseRecord) other;
        return Intrinsics.areEqual(this.helperShortSessionId, unPairWithHelperResponseRecord.helperShortSessionId) && Intrinsics.areEqual(this.status, unPairWithHelperResponseRecord.status) && Intrinsics.areEqual(this.failureReason, unPairWithHelperResponseRecord.failureReason);
    }

    public final UnPairWithHelperFailureReason getFailureReason() {
        return this.failureReason;
    }

    public final String getHelperShortSessionId() {
        return this.helperShortSessionId;
    }

    public final ResponseStatusV2 getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.helperShortSessionId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        ResponseStatusV2 responseStatusV2 = this.status;
        int iHashCode2 = (iHashCode + (responseStatusV2 != null ? responseStatusV2.hashCode() : 0)) * 31;
        UnPairWithHelperFailureReason unPairWithHelperFailureReason = this.failureReason;
        return iHashCode2 + (unPairWithHelperFailureReason != null ? unPairWithHelperFailureReason.hashCode() : 0);
    }

    public String toString() {
        return "UnPairWithHelperResponseRecord(helperShortSessionId=" + this.helperShortSessionId + ", status=" + this.status + ", failureReason=" + this.failureReason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
