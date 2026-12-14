package com.amazon.rabbit.android.onroad.core.splitfulfillments;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.lastmile.itinerary.models.bundles.FulfillmentBundle;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SplitFulfillmentsContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\f\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003HÆ\u0003J\u0013\u0010\r\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003HÆ\u0003J1\u0010\u000e\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u00032\u0012\b\u0002\u0010\u0006\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0006\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/splitfulfillments/SplitFulfillmentsResult;", "", "actionableFulfillments", "", "Lcom/amazon/lastmile/itinerary/models/bundles/FulfillmentBundle;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentBundle;", "completedFulfillments", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getActionableFulfillments", "()Ljava/util/List;", "getCompletedFulfillments", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SplitFulfillmentsResult {
    private final List<FulfillmentBundle> actionableFulfillments;
    private final List<FulfillmentBundle> completedFulfillments;

    public SplitFulfillmentsResult(List<FulfillmentBundle> actionableFulfillments, List<FulfillmentBundle> completedFulfillments) {
        Intrinsics.checkNotNullParameter(actionableFulfillments, "actionableFulfillments");
        Intrinsics.checkNotNullParameter(completedFulfillments, "completedFulfillments");
        this.actionableFulfillments = actionableFulfillments;
        this.completedFulfillments = completedFulfillments;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SplitFulfillmentsResult copy$default(SplitFulfillmentsResult splitFulfillmentsResult, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = splitFulfillmentsResult.actionableFulfillments;
        }
        if ((i2 & 2) != 0) {
            list2 = splitFulfillmentsResult.completedFulfillments;
        }
        return splitFulfillmentsResult.copy(list, list2);
    }

    public final List<FulfillmentBundle> component1() {
        return this.actionableFulfillments;
    }

    public final List<FulfillmentBundle> component2() {
        return this.completedFulfillments;
    }

    public final SplitFulfillmentsResult copy(List<FulfillmentBundle> actionableFulfillments, List<FulfillmentBundle> completedFulfillments) {
        Intrinsics.checkNotNullParameter(actionableFulfillments, "actionableFulfillments");
        Intrinsics.checkNotNullParameter(completedFulfillments, "completedFulfillments");
        return new SplitFulfillmentsResult(actionableFulfillments, completedFulfillments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SplitFulfillmentsResult)) {
            return false;
        }
        SplitFulfillmentsResult splitFulfillmentsResult = (SplitFulfillmentsResult) other;
        return Intrinsics.areEqual(this.actionableFulfillments, splitFulfillmentsResult.actionableFulfillments) && Intrinsics.areEqual(this.completedFulfillments, splitFulfillmentsResult.completedFulfillments);
    }

    public final List<FulfillmentBundle> getActionableFulfillments() {
        return this.actionableFulfillments;
    }

    public final List<FulfillmentBundle> getCompletedFulfillments() {
        return this.completedFulfillments;
    }

    public int hashCode() {
        return this.completedFulfillments.hashCode() + (this.actionableFulfillments.hashCode() * 31);
    }

    public String toString() {
        return CascadingMenuPopup$$ExternalSyntheticOutline0.m("SplitFulfillmentsResult(actionableFulfillments=", ", completedFulfillments=", CrashDetailKeys.CLOSED_PARENTHESIS, this.actionableFulfillments, this.completedFulfillments);
    }
}
