package com.amazon.helperdomainservice.messagebus;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnPairWithHelperResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/UnPairWithHelperResponse;", "", "records", "", "Lcom/amazon/helperdomainservice/messagebus/UnPairWithHelperResponseRecord;", "failureReason", "Lcom/amazon/helperdomainservice/messagebus/UnPairWithHelperAggregatedFailureReason;", "(Ljava/util/List;Lcom/amazon/helperdomainservice/messagebus/UnPairWithHelperAggregatedFailureReason;)V", "getFailureReason", "()Lcom/amazon/helperdomainservice/messagebus/UnPairWithHelperAggregatedFailureReason;", "getRecords", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class UnPairWithHelperResponse {
    private final UnPairWithHelperAggregatedFailureReason failureReason;
    private final List<UnPairWithHelperResponseRecord> records;

    /* JADX WARN: Multi-variable type inference failed */
    public UnPairWithHelperResponse(List<UnPairWithHelperResponseRecord> list) {
        this(list, null, 2, 0 == true ? 1 : 0);
    }

    public UnPairWithHelperResponse(List<UnPairWithHelperResponseRecord> records, UnPairWithHelperAggregatedFailureReason unPairWithHelperAggregatedFailureReason) {
        Intrinsics.checkParameterIsNotNull(records, "records");
        this.records = records;
        this.failureReason = unPairWithHelperAggregatedFailureReason;
    }

    public /* synthetic */ UnPairWithHelperResponse(List list, UnPairWithHelperAggregatedFailureReason unPairWithHelperAggregatedFailureReason, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? null : unPairWithHelperAggregatedFailureReason);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UnPairWithHelperResponse copy$default(UnPairWithHelperResponse unPairWithHelperResponse, List list, UnPairWithHelperAggregatedFailureReason unPairWithHelperAggregatedFailureReason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = unPairWithHelperResponse.records;
        }
        if ((i2 & 2) != 0) {
            unPairWithHelperAggregatedFailureReason = unPairWithHelperResponse.failureReason;
        }
        return unPairWithHelperResponse.copy(list, unPairWithHelperAggregatedFailureReason);
    }

    public final List<UnPairWithHelperResponseRecord> component1() {
        return this.records;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UnPairWithHelperAggregatedFailureReason getFailureReason() {
        return this.failureReason;
    }

    public final UnPairWithHelperResponse copy(List<UnPairWithHelperResponseRecord> records, UnPairWithHelperAggregatedFailureReason failureReason) {
        Intrinsics.checkParameterIsNotNull(records, "records");
        return new UnPairWithHelperResponse(records, failureReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnPairWithHelperResponse)) {
            return false;
        }
        UnPairWithHelperResponse unPairWithHelperResponse = (UnPairWithHelperResponse) other;
        return Intrinsics.areEqual(this.records, unPairWithHelperResponse.records) && Intrinsics.areEqual(this.failureReason, unPairWithHelperResponse.failureReason);
    }

    public final UnPairWithHelperAggregatedFailureReason getFailureReason() {
        return this.failureReason;
    }

    public final List<UnPairWithHelperResponseRecord> getRecords() {
        return this.records;
    }

    public int hashCode() {
        List<UnPairWithHelperResponseRecord> list = this.records;
        int iHashCode = (list != null ? list.hashCode() : 0) * 31;
        UnPairWithHelperAggregatedFailureReason unPairWithHelperAggregatedFailureReason = this.failureReason;
        return iHashCode + (unPairWithHelperAggregatedFailureReason != null ? unPairWithHelperAggregatedFailureReason.hashCode() : 0);
    }

    public String toString() {
        return "UnPairWithHelperResponse(records=" + this.records + ", failureReason=" + this.failureReason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
