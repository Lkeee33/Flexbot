package com.amazon.rabbit.android.itinerary.brics.ewaybilldetails;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EWayBillDetailsContract.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/EWayBillData;", "", "eligibleScannablesCount", "", "data", "", "Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/EWayBillFSPayload;", "<init>", "(ILjava/util/List;)V", "getEligibleScannablesCount", "()I", "getData", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EWayBillData {
    private final List<EWayBillFSPayload> data;
    private final int eligibleScannablesCount;

    public EWayBillData(int i2, List<EWayBillFSPayload> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.eligibleScannablesCount = i2;
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EWayBillData copy$default(EWayBillData eWayBillData, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = eWayBillData.eligibleScannablesCount;
        }
        if ((i3 & 2) != 0) {
            list = eWayBillData.data;
        }
        return eWayBillData.copy(i2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getEligibleScannablesCount() {
        return this.eligibleScannablesCount;
    }

    public final List<EWayBillFSPayload> component2() {
        return this.data;
    }

    public final EWayBillData copy(int eligibleScannablesCount, List<EWayBillFSPayload> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new EWayBillData(eligibleScannablesCount, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EWayBillData)) {
            return false;
        }
        EWayBillData eWayBillData = (EWayBillData) other;
        return this.eligibleScannablesCount == eWayBillData.eligibleScannablesCount && Intrinsics.areEqual(this.data, eWayBillData.data);
    }

    public final List<EWayBillFSPayload> getData() {
        return this.data;
    }

    public final int getEligibleScannablesCount() {
        return this.eligibleScannablesCount;
    }

    public int hashCode() {
        return this.data.hashCode() + (Integer.hashCode(this.eligibleScannablesCount) * 31);
    }

    public String toString() {
        return "EWayBillData(eligibleScannablesCount=" + this.eligibleScannablesCount + ", data=" + this.data + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
