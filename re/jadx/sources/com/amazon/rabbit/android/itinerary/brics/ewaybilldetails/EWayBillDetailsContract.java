package com.amazon.rabbit.android.itinerary.brics.ewaybilldetails;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EWayBillDetailsContract.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/EWayBillDetailsContract;", "", "eWayBillData", "Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/EWayBillData;", "selectedIndex", "", "<init>", "(Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/EWayBillData;I)V", "getEWayBillData", "()Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/EWayBillData;", "getSelectedIndex", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EWayBillDetailsContract {
    private final EWayBillData eWayBillData;
    private final int selectedIndex;

    public EWayBillDetailsContract(EWayBillData eWayBillData, int i2) {
        Intrinsics.checkNotNullParameter(eWayBillData, "eWayBillData");
        this.eWayBillData = eWayBillData;
        this.selectedIndex = i2;
    }

    public static /* synthetic */ EWayBillDetailsContract copy$default(EWayBillDetailsContract eWayBillDetailsContract, EWayBillData eWayBillData, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            eWayBillData = eWayBillDetailsContract.eWayBillData;
        }
        if ((i3 & 2) != 0) {
            i2 = eWayBillDetailsContract.selectedIndex;
        }
        return eWayBillDetailsContract.copy(eWayBillData, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EWayBillData getEWayBillData() {
        return this.eWayBillData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public final EWayBillDetailsContract copy(EWayBillData eWayBillData, int selectedIndex) {
        Intrinsics.checkNotNullParameter(eWayBillData, "eWayBillData");
        return new EWayBillDetailsContract(eWayBillData, selectedIndex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EWayBillDetailsContract)) {
            return false;
        }
        EWayBillDetailsContract eWayBillDetailsContract = (EWayBillDetailsContract) other;
        return Intrinsics.areEqual(this.eWayBillData, eWayBillDetailsContract.eWayBillData) && this.selectedIndex == eWayBillDetailsContract.selectedIndex;
    }

    public final EWayBillData getEWayBillData() {
        return this.eWayBillData;
    }

    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public int hashCode() {
        return Integer.hashCode(this.selectedIndex) + (this.eWayBillData.hashCode() * 31);
    }

    public String toString() {
        return "EWayBillDetailsContract(eWayBillData=" + this.eWayBillData + ", selectedIndex=" + this.selectedIndex + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
