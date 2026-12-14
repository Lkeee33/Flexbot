package com.amazon.rabbit.android.securedelivery.enhancedprecheck;

import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchAccessFeasibilityTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0004HÀ\u0003¢\u0006\u0002\b\u000fJ#\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0004HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/enhancedprecheck/FetchAccessFeasibilityTaskHandlerContract;", "", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", "", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getTrIds$RabbitAndroidSecureDelivery_release", "()Ljava/util/List;", "getAccessPointId$RabbitAndroidSecureDelivery_release", "()Ljava/lang/String;", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FetchAccessFeasibilityTaskHandlerContract {
    private final String accessPointId;
    private final List<String> trIds;

    public FetchAccessFeasibilityTaskHandlerContract(List<String> trIds, String accessPointId) {
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        this.trIds = trIds;
        this.accessPointId = accessPointId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FetchAccessFeasibilityTaskHandlerContract copy$default(FetchAccessFeasibilityTaskHandlerContract fetchAccessFeasibilityTaskHandlerContract, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = fetchAccessFeasibilityTaskHandlerContract.trIds;
        }
        if ((i2 & 2) != 0) {
            str = fetchAccessFeasibilityTaskHandlerContract.accessPointId;
        }
        return fetchAccessFeasibilityTaskHandlerContract.copy(list, str);
    }

    public final List<String> component1$RabbitAndroidSecureDelivery_release() {
        return this.trIds;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getAccessPointId() {
        return this.accessPointId;
    }

    public final FetchAccessFeasibilityTaskHandlerContract copy(List<String> trIds, String accessPointId) {
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        return new FetchAccessFeasibilityTaskHandlerContract(trIds, accessPointId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchAccessFeasibilityTaskHandlerContract)) {
            return false;
        }
        FetchAccessFeasibilityTaskHandlerContract fetchAccessFeasibilityTaskHandlerContract = (FetchAccessFeasibilityTaskHandlerContract) other;
        return Intrinsics.areEqual(this.trIds, fetchAccessFeasibilityTaskHandlerContract.trIds) && Intrinsics.areEqual(this.accessPointId, fetchAccessFeasibilityTaskHandlerContract.accessPointId);
    }

    public final String getAccessPointId$RabbitAndroidSecureDelivery_release() {
        return this.accessPointId;
    }

    public final List<String> getTrIds$RabbitAndroidSecureDelivery_release() {
        return this.trIds;
    }

    public int hashCode() {
        return this.accessPointId.hashCode() + (this.trIds.hashCode() * 31);
    }

    public String toString() {
        return Fragment$$ExternalSyntheticOutline0.m("FetchAccessFeasibilityTaskHandlerContract(trIds=", ", accessPointId=", this.accessPointId, CrashDetailKeys.CLOSED_PARENTHESIS, this.trIds);
    }
}
