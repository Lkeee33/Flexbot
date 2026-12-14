package com.amazon.rabbit.android.accesspoints.business.counters.selectfulfillmentforupdate;

import com.amazon.lastmile.itinerary.models.ExtraHaulPickupWorkflowConstruct;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectFulfillmentForUpdateResult.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\r\u0010\u000e\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/counters/selectfulfillmentforupdate/SelectFulfillmentForUpdateResult;", "", "fulfillmentId", "", "extraHaulPickupWorkflowConstruct", "Lcom/amazon/lastmile/itinerary/models/ExtraHaulPickupWorkflowConstruct;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/ExtraHaulPickupWorkflowConstruct;", "<init>", "(Ljava/lang/String;Lcom/amazon/lastmile/itinerary/models/ExtraHaulPickupWorkflowConstruct;)V", "getFulfillmentId", "()Ljava/lang/String;", "getExtraHaulPickupWorkflowConstruct", "()Lcom/amazon/lastmile/itinerary/models/ExtraHaulPickupWorkflowConstruct;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SelectFulfillmentForUpdateResult {
    private final ExtraHaulPickupWorkflowConstruct extraHaulPickupWorkflowConstruct;
    private final String fulfillmentId;

    public SelectFulfillmentForUpdateResult(String fulfillmentId, ExtraHaulPickupWorkflowConstruct extraHaulPickupWorkflowConstruct) {
        Intrinsics.checkNotNullParameter(fulfillmentId, "fulfillmentId");
        Intrinsics.checkNotNullParameter(extraHaulPickupWorkflowConstruct, "extraHaulPickupWorkflowConstruct");
        this.fulfillmentId = fulfillmentId;
        this.extraHaulPickupWorkflowConstruct = extraHaulPickupWorkflowConstruct;
    }

    public static /* synthetic */ SelectFulfillmentForUpdateResult copy$default(SelectFulfillmentForUpdateResult selectFulfillmentForUpdateResult, String str, ExtraHaulPickupWorkflowConstruct extraHaulPickupWorkflowConstruct, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = selectFulfillmentForUpdateResult.fulfillmentId;
        }
        if ((i2 & 2) != 0) {
            extraHaulPickupWorkflowConstruct = selectFulfillmentForUpdateResult.extraHaulPickupWorkflowConstruct;
        }
        return selectFulfillmentForUpdateResult.copy(str, extraHaulPickupWorkflowConstruct);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFulfillmentId() {
        return this.fulfillmentId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ExtraHaulPickupWorkflowConstruct getExtraHaulPickupWorkflowConstruct() {
        return this.extraHaulPickupWorkflowConstruct;
    }

    public final SelectFulfillmentForUpdateResult copy(String fulfillmentId, ExtraHaulPickupWorkflowConstruct extraHaulPickupWorkflowConstruct) {
        Intrinsics.checkNotNullParameter(fulfillmentId, "fulfillmentId");
        Intrinsics.checkNotNullParameter(extraHaulPickupWorkflowConstruct, "extraHaulPickupWorkflowConstruct");
        return new SelectFulfillmentForUpdateResult(fulfillmentId, extraHaulPickupWorkflowConstruct);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectFulfillmentForUpdateResult)) {
            return false;
        }
        SelectFulfillmentForUpdateResult selectFulfillmentForUpdateResult = (SelectFulfillmentForUpdateResult) other;
        return Intrinsics.areEqual(this.fulfillmentId, selectFulfillmentForUpdateResult.fulfillmentId) && Intrinsics.areEqual(this.extraHaulPickupWorkflowConstruct, selectFulfillmentForUpdateResult.extraHaulPickupWorkflowConstruct);
    }

    public final ExtraHaulPickupWorkflowConstruct getExtraHaulPickupWorkflowConstruct() {
        return this.extraHaulPickupWorkflowConstruct;
    }

    public final String getFulfillmentId() {
        return this.fulfillmentId;
    }

    public int hashCode() {
        return this.extraHaulPickupWorkflowConstruct.hashCode() + (this.fulfillmentId.hashCode() * 31);
    }

    public String toString() {
        return "SelectFulfillmentForUpdateResult(fulfillmentId=" + this.fulfillmentId + ", extraHaulPickupWorkflowConstruct=" + this.extraHaulPickupWorkflowConstruct + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
