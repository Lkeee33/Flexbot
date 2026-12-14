package com.amazon.rabbit.android.onroad.reasoncode.filter;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FilterReasonCodesContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/onroad/reasoncode/filter/FilterReasonCodesContract;", "", "allReasonCodes", "", "", "availableReasonCodes", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getAllReasonCodes", "()Ljava/util/List;", "getAvailableReasonCodes", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FilterReasonCodesContract {
    private final List<String> allReasonCodes;
    private final List<String> availableReasonCodes;

    public FilterReasonCodesContract(List<String> allReasonCodes, List<String> availableReasonCodes) {
        Intrinsics.checkNotNullParameter(allReasonCodes, "allReasonCodes");
        Intrinsics.checkNotNullParameter(availableReasonCodes, "availableReasonCodes");
        this.allReasonCodes = allReasonCodes;
        this.availableReasonCodes = availableReasonCodes;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FilterReasonCodesContract copy$default(FilterReasonCodesContract filterReasonCodesContract, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = filterReasonCodesContract.allReasonCodes;
        }
        if ((i2 & 2) != 0) {
            list2 = filterReasonCodesContract.availableReasonCodes;
        }
        return filterReasonCodesContract.copy(list, list2);
    }

    public final List<String> component1() {
        return this.allReasonCodes;
    }

    public final List<String> component2() {
        return this.availableReasonCodes;
    }

    public final FilterReasonCodesContract copy(List<String> allReasonCodes, List<String> availableReasonCodes) {
        Intrinsics.checkNotNullParameter(allReasonCodes, "allReasonCodes");
        Intrinsics.checkNotNullParameter(availableReasonCodes, "availableReasonCodes");
        return new FilterReasonCodesContract(allReasonCodes, availableReasonCodes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterReasonCodesContract)) {
            return false;
        }
        FilterReasonCodesContract filterReasonCodesContract = (FilterReasonCodesContract) other;
        return Intrinsics.areEqual(this.allReasonCodes, filterReasonCodesContract.allReasonCodes) && Intrinsics.areEqual(this.availableReasonCodes, filterReasonCodesContract.availableReasonCodes);
    }

    public final List<String> getAllReasonCodes() {
        return this.allReasonCodes;
    }

    public final List<String> getAvailableReasonCodes() {
        return this.availableReasonCodes;
    }

    public int hashCode() {
        return this.availableReasonCodes.hashCode() + (this.allReasonCodes.hashCode() * 31);
    }

    public String toString() {
        return CascadingMenuPopup$$ExternalSyntheticOutline0.m("FilterReasonCodesContract(allReasonCodes=", ", availableReasonCodes=", CrashDetailKeys.CLOSED_PARENTHESIS, this.allReasonCodes, this.availableReasonCodes);
    }
}
