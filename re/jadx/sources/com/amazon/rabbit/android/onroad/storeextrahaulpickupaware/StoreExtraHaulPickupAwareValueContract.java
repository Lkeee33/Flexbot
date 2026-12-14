package com.amazon.rabbit.android.onroad.storeextrahaulpickupaware;

import a.D$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StoreExtraHaulPickupAwareValueContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/onroad/storeextrahaulpickupaware/StoreExtraHaulPickupAwareValueContract;", "", "workflowKey", "", "reason", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getWorkflowKey", "()Ljava/lang/String;", "getReason", "getScannableIds", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StoreExtraHaulPickupAwareValueContract {
    private final String reason;
    private final List<String> scannableIds;
    private final String workflowKey;

    public StoreExtraHaulPickupAwareValueContract(String workflowKey, String reason, List<String> scannableIds) {
        Intrinsics.checkNotNullParameter(workflowKey, "workflowKey");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        this.workflowKey = workflowKey;
        this.reason = reason;
        this.scannableIds = scannableIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoreExtraHaulPickupAwareValueContract copy$default(StoreExtraHaulPickupAwareValueContract storeExtraHaulPickupAwareValueContract, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = storeExtraHaulPickupAwareValueContract.workflowKey;
        }
        if ((i2 & 2) != 0) {
            str2 = storeExtraHaulPickupAwareValueContract.reason;
        }
        if ((i2 & 4) != 0) {
            list = storeExtraHaulPickupAwareValueContract.scannableIds;
        }
        return storeExtraHaulPickupAwareValueContract.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWorkflowKey() {
        return this.workflowKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    public final List<String> component3() {
        return this.scannableIds;
    }

    public final StoreExtraHaulPickupAwareValueContract copy(String workflowKey, String reason, List<String> scannableIds) {
        Intrinsics.checkNotNullParameter(workflowKey, "workflowKey");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        return new StoreExtraHaulPickupAwareValueContract(workflowKey, reason, scannableIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreExtraHaulPickupAwareValueContract)) {
            return false;
        }
        StoreExtraHaulPickupAwareValueContract storeExtraHaulPickupAwareValueContract = (StoreExtraHaulPickupAwareValueContract) other;
        return Intrinsics.areEqual(this.workflowKey, storeExtraHaulPickupAwareValueContract.workflowKey) && Intrinsics.areEqual(this.reason, storeExtraHaulPickupAwareValueContract.reason) && Intrinsics.areEqual(this.scannableIds, storeExtraHaulPickupAwareValueContract.scannableIds);
    }

    public final String getReason() {
        return this.reason;
    }

    public final List<String> getScannableIds() {
        return this.scannableIds;
    }

    public final String getWorkflowKey() {
        return this.workflowKey;
    }

    public int hashCode() {
        return this.scannableIds.hashCode() + c$$ExternalSyntheticOutline0.m(this.workflowKey.hashCode() * 31, 31, this.reason);
    }

    public String toString() {
        String str = this.workflowKey;
        String str2 = this.reason;
        return D$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("StoreExtraHaulPickupAwareValueContract(workflowKey=", str, ", reason=", str2, ", scannableIds="), this.scannableIds, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
