package com.amazon.rabbit.android.securedelivery.precheck;

import a.B$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import com.amazon.ags.ProximityTypes;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SendPrecheckEventTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÀ\u0003¢\u0006\u0002\b\u0013J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÀ\u0003¢\u0006\u0002\b\u0015J/\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0006HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/precheck/SendPrecheckEventTaskHandlerContract;", "", "proximityType", "Lcom/amazon/ags/ProximityTypes;", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", "", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "<init>", "(Lcom/amazon/ags/ProximityTypes;Ljava/util/List;Ljava/lang/String;)V", "getProximityType$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/ags/ProximityTypes;", "getTrIds$RabbitAndroidSecureDelivery_release", "()Ljava/util/List;", "getAccessPointId$RabbitAndroidSecureDelivery_release", "()Ljava/lang/String;", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "component3", "component3$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SendPrecheckEventTaskHandlerContract {
    private final String accessPointId;
    private final ProximityTypes proximityType;
    private final List<String> trIds;

    public SendPrecheckEventTaskHandlerContract(ProximityTypes proximityType, List<String> trIds, String str) {
        Intrinsics.checkNotNullParameter(proximityType, "proximityType");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        this.proximityType = proximityType;
        this.trIds = trIds;
        this.accessPointId = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SendPrecheckEventTaskHandlerContract copy$default(SendPrecheckEventTaskHandlerContract sendPrecheckEventTaskHandlerContract, ProximityTypes proximityTypes, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            proximityTypes = sendPrecheckEventTaskHandlerContract.proximityType;
        }
        if ((i2 & 2) != 0) {
            list = sendPrecheckEventTaskHandlerContract.trIds;
        }
        if ((i2 & 4) != 0) {
            str = sendPrecheckEventTaskHandlerContract.accessPointId;
        }
        return sendPrecheckEventTaskHandlerContract.copy(proximityTypes, list, str);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final ProximityTypes getProximityType() {
        return this.proximityType;
    }

    public final List<String> component2$RabbitAndroidSecureDelivery_release() {
        return this.trIds;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getAccessPointId() {
        return this.accessPointId;
    }

    public final SendPrecheckEventTaskHandlerContract copy(ProximityTypes proximityType, List<String> trIds, String accessPointId) {
        Intrinsics.checkNotNullParameter(proximityType, "proximityType");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        return new SendPrecheckEventTaskHandlerContract(proximityType, trIds, accessPointId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SendPrecheckEventTaskHandlerContract)) {
            return false;
        }
        SendPrecheckEventTaskHandlerContract sendPrecheckEventTaskHandlerContract = (SendPrecheckEventTaskHandlerContract) other;
        return this.proximityType == sendPrecheckEventTaskHandlerContract.proximityType && Intrinsics.areEqual(this.trIds, sendPrecheckEventTaskHandlerContract.trIds) && Intrinsics.areEqual(this.accessPointId, sendPrecheckEventTaskHandlerContract.accessPointId);
    }

    public final String getAccessPointId$RabbitAndroidSecureDelivery_release() {
        return this.accessPointId;
    }

    public final ProximityTypes getProximityType$RabbitAndroidSecureDelivery_release() {
        return this.proximityType;
    }

    public final List<String> getTrIds$RabbitAndroidSecureDelivery_release() {
        return this.trIds;
    }

    public int hashCode() {
        int iM = B$$ExternalSyntheticOutline0.m(this.proximityType.hashCode() * 31, 31, this.trIds);
        String str = this.accessPointId;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        ProximityTypes proximityTypes = this.proximityType;
        List<String> list = this.trIds;
        String str = this.accessPointId;
        StringBuilder sb = new StringBuilder("SendPrecheckEventTaskHandlerContract(proximityType=");
        sb.append(proximityTypes);
        sb.append(", trIds=");
        sb.append(list);
        sb.append(", accessPointId=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
