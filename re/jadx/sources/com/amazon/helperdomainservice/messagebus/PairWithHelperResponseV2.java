package com.amazon.helperdomainservice.messagebus;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PairWithHelperResponseV2.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/PairWithHelperResponseV2;", "", "records", "", "Lcom/amazon/helperdomainservice/messagebus/PairWithHelperResponseRecordV2;", "failureReason", "Lcom/amazon/helperdomainservice/messagebus/PairWithHelperAggregatedFailureReason;", "(Ljava/util/List;Lcom/amazon/helperdomainservice/messagebus/PairWithHelperAggregatedFailureReason;)V", "getFailureReason", "()Lcom/amazon/helperdomainservice/messagebus/PairWithHelperAggregatedFailureReason;", "getRecords", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class PairWithHelperResponseV2 {
    private final PairWithHelperAggregatedFailureReason failureReason;
    private final List<PairWithHelperResponseRecordV2> records;

    /* JADX WARN: Multi-variable type inference failed */
    public PairWithHelperResponseV2(List<PairWithHelperResponseRecordV2> list) {
        this(list, null, 2, 0 == true ? 1 : 0);
    }

    public PairWithHelperResponseV2(List<PairWithHelperResponseRecordV2> records, PairWithHelperAggregatedFailureReason pairWithHelperAggregatedFailureReason) {
        Intrinsics.checkParameterIsNotNull(records, "records");
        this.records = records;
        this.failureReason = pairWithHelperAggregatedFailureReason;
    }

    public /* synthetic */ PairWithHelperResponseV2(List list, PairWithHelperAggregatedFailureReason pairWithHelperAggregatedFailureReason, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? null : pairWithHelperAggregatedFailureReason);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PairWithHelperResponseV2 copy$default(PairWithHelperResponseV2 pairWithHelperResponseV2, List list, PairWithHelperAggregatedFailureReason pairWithHelperAggregatedFailureReason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = pairWithHelperResponseV2.records;
        }
        if ((i2 & 2) != 0) {
            pairWithHelperAggregatedFailureReason = pairWithHelperResponseV2.failureReason;
        }
        return pairWithHelperResponseV2.copy(list, pairWithHelperAggregatedFailureReason);
    }

    public final List<PairWithHelperResponseRecordV2> component1() {
        return this.records;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PairWithHelperAggregatedFailureReason getFailureReason() {
        return this.failureReason;
    }

    public final PairWithHelperResponseV2 copy(List<PairWithHelperResponseRecordV2> records, PairWithHelperAggregatedFailureReason failureReason) {
        Intrinsics.checkParameterIsNotNull(records, "records");
        return new PairWithHelperResponseV2(records, failureReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PairWithHelperResponseV2)) {
            return false;
        }
        PairWithHelperResponseV2 pairWithHelperResponseV2 = (PairWithHelperResponseV2) other;
        return Intrinsics.areEqual(this.records, pairWithHelperResponseV2.records) && Intrinsics.areEqual(this.failureReason, pairWithHelperResponseV2.failureReason);
    }

    public final PairWithHelperAggregatedFailureReason getFailureReason() {
        return this.failureReason;
    }

    public final List<PairWithHelperResponseRecordV2> getRecords() {
        return this.records;
    }

    public int hashCode() {
        List<PairWithHelperResponseRecordV2> list = this.records;
        int iHashCode = (list != null ? list.hashCode() : 0) * 31;
        PairWithHelperAggregatedFailureReason pairWithHelperAggregatedFailureReason = this.failureReason;
        return iHashCode + (pairWithHelperAggregatedFailureReason != null ? pairWithHelperAggregatedFailureReason.hashCode() : 0);
    }

    public String toString() {
        return "PairWithHelperResponseV2(records=" + this.records + ", failureReason=" + this.failureReason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
