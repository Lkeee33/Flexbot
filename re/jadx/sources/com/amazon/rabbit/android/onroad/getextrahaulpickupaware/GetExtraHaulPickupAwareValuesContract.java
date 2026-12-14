package com.amazon.rabbit.android.onroad.getextrahaulpickupaware;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetExtraHaulPickupAwareValuesContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/onroad/getextrahaulpickupaware/GetExtraHaulPickupAwareValuesContract;", "", "workflowKey", "", "filterNonNullReasonCodes", "", "<init>", "(Ljava/lang/String;Z)V", "getWorkflowKey", "()Ljava/lang/String;", "getFilterNonNullReasonCodes", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetExtraHaulPickupAwareValuesContract {
    private final boolean filterNonNullReasonCodes;
    private final String workflowKey;

    public GetExtraHaulPickupAwareValuesContract(String workflowKey, boolean z2) {
        Intrinsics.checkNotNullParameter(workflowKey, "workflowKey");
        this.workflowKey = workflowKey;
        this.filterNonNullReasonCodes = z2;
    }

    public static /* synthetic */ GetExtraHaulPickupAwareValuesContract copy$default(GetExtraHaulPickupAwareValuesContract getExtraHaulPickupAwareValuesContract, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = getExtraHaulPickupAwareValuesContract.workflowKey;
        }
        if ((i2 & 2) != 0) {
            z2 = getExtraHaulPickupAwareValuesContract.filterNonNullReasonCodes;
        }
        return getExtraHaulPickupAwareValuesContract.copy(str, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWorkflowKey() {
        return this.workflowKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getFilterNonNullReasonCodes() {
        return this.filterNonNullReasonCodes;
    }

    public final GetExtraHaulPickupAwareValuesContract copy(String workflowKey, boolean filterNonNullReasonCodes) {
        Intrinsics.checkNotNullParameter(workflowKey, "workflowKey");
        return new GetExtraHaulPickupAwareValuesContract(workflowKey, filterNonNullReasonCodes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetExtraHaulPickupAwareValuesContract)) {
            return false;
        }
        GetExtraHaulPickupAwareValuesContract getExtraHaulPickupAwareValuesContract = (GetExtraHaulPickupAwareValuesContract) other;
        return Intrinsics.areEqual(this.workflowKey, getExtraHaulPickupAwareValuesContract.workflowKey) && this.filterNonNullReasonCodes == getExtraHaulPickupAwareValuesContract.filterNonNullReasonCodes;
    }

    public final boolean getFilterNonNullReasonCodes() {
        return this.filterNonNullReasonCodes;
    }

    public final String getWorkflowKey() {
        return this.workflowKey;
    }

    public int hashCode() {
        return Boolean.hashCode(this.filterNonNullReasonCodes) + (this.workflowKey.hashCode() * 31);
    }

    public String toString() {
        return FloatFloatMap$$ExternalSyntheticOutline1.m("GetExtraHaulPickupAwareValuesContract(workflowKey=", this.workflowKey, ", filterNonNullReasonCodes=", CrashDetailKeys.CLOSED_PARENTHESIS, this.filterNonNullReasonCodes);
    }
}
