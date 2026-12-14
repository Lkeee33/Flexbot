package com.amazon.rabbit.android.onroad.getscannedgenericlabels;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.scanpackages.FulfillmentGenericPair;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetScannedGenericLabelsContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0006HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/onroad/getscannedgenericlabels/GetScannedGenericLabelsOutput;", "", "scannedGenericLabels", "", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/FulfillmentGenericPair;", "notScannedFulfillmentIds", "", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getScannedGenericLabels", "()Ljava/util/List;", "getNotScannedFulfillmentIds", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetScannedGenericLabelsOutput {
    private final List<String> notScannedFulfillmentIds;
    private final List<FulfillmentGenericPair> scannedGenericLabels;

    public GetScannedGenericLabelsOutput(List<FulfillmentGenericPair> scannedGenericLabels, List<String> notScannedFulfillmentIds) {
        Intrinsics.checkNotNullParameter(scannedGenericLabels, "scannedGenericLabels");
        Intrinsics.checkNotNullParameter(notScannedFulfillmentIds, "notScannedFulfillmentIds");
        this.scannedGenericLabels = scannedGenericLabels;
        this.notScannedFulfillmentIds = notScannedFulfillmentIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetScannedGenericLabelsOutput copy$default(GetScannedGenericLabelsOutput getScannedGenericLabelsOutput, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = getScannedGenericLabelsOutput.scannedGenericLabels;
        }
        if ((i2 & 2) != 0) {
            list2 = getScannedGenericLabelsOutput.notScannedFulfillmentIds;
        }
        return getScannedGenericLabelsOutput.copy(list, list2);
    }

    public final List<FulfillmentGenericPair> component1() {
        return this.scannedGenericLabels;
    }

    public final List<String> component2() {
        return this.notScannedFulfillmentIds;
    }

    public final GetScannedGenericLabelsOutput copy(List<FulfillmentGenericPair> scannedGenericLabels, List<String> notScannedFulfillmentIds) {
        Intrinsics.checkNotNullParameter(scannedGenericLabels, "scannedGenericLabels");
        Intrinsics.checkNotNullParameter(notScannedFulfillmentIds, "notScannedFulfillmentIds");
        return new GetScannedGenericLabelsOutput(scannedGenericLabels, notScannedFulfillmentIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetScannedGenericLabelsOutput)) {
            return false;
        }
        GetScannedGenericLabelsOutput getScannedGenericLabelsOutput = (GetScannedGenericLabelsOutput) other;
        return Intrinsics.areEqual(this.scannedGenericLabels, getScannedGenericLabelsOutput.scannedGenericLabels) && Intrinsics.areEqual(this.notScannedFulfillmentIds, getScannedGenericLabelsOutput.notScannedFulfillmentIds);
    }

    public final List<String> getNotScannedFulfillmentIds() {
        return this.notScannedFulfillmentIds;
    }

    public final List<FulfillmentGenericPair> getScannedGenericLabels() {
        return this.scannedGenericLabels;
    }

    public int hashCode() {
        return this.notScannedFulfillmentIds.hashCode() + (this.scannedGenericLabels.hashCode() * 31);
    }

    public String toString() {
        return CascadingMenuPopup$$ExternalSyntheticOutline0.m("GetScannedGenericLabelsOutput(scannedGenericLabels=", ", notScannedFulfillmentIds=", CrashDetailKeys.CLOSED_PARENTHESIS, this.scannedGenericLabels, this.notScannedFulfillmentIds);
    }
}
