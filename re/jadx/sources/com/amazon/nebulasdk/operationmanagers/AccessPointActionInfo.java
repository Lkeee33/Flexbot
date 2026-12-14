package com.amazon.nebulasdk.operationmanagers;

import a.B$$ExternalSyntheticOutline0;
import com.amazon.nebulasdk.gateways.model.Action;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessPointActionInfo.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003J7\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\""}, d2 = {"Lcom/amazon/nebulasdk/operationmanagers/AccessPointActionInfo;", "", "operationData", "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData;", "uniqueIds", "", "", "action", "Lcom/amazon/nebulasdk/gateways/model/Action;", "shouldPollActionStatus", "", "<init>", "(Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData;Ljava/util/List;Lcom/amazon/nebulasdk/gateways/model/Action;Z)V", "getOperationData", "()Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationData;", "getUniqueIds", "()Ljava/util/List;", "getAction", "()Lcom/amazon/nebulasdk/gateways/model/Action;", "getShouldPollActionStatus", "()Z", "actionUuid", "getActionUuid", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AccessPointActionInfo {
    private final Action action;
    private final AccessPointOperationData operationData;
    private final boolean shouldPollActionStatus;
    private final List<String> uniqueIds;

    public AccessPointActionInfo(AccessPointOperationData operationData, List<String> uniqueIds, Action action, boolean z2) {
        Intrinsics.checkNotNullParameter(operationData, "operationData");
        Intrinsics.checkNotNullParameter(uniqueIds, "uniqueIds");
        Intrinsics.checkNotNullParameter(action, "action");
        this.operationData = operationData;
        this.uniqueIds = uniqueIds;
        this.action = action;
        this.shouldPollActionStatus = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AccessPointActionInfo copy$default(AccessPointActionInfo accessPointActionInfo, AccessPointOperationData accessPointOperationData, List list, Action action, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            accessPointOperationData = accessPointActionInfo.operationData;
        }
        if ((i2 & 2) != 0) {
            list = accessPointActionInfo.uniqueIds;
        }
        if ((i2 & 4) != 0) {
            action = accessPointActionInfo.action;
        }
        if ((i2 & 8) != 0) {
            z2 = accessPointActionInfo.shouldPollActionStatus;
        }
        return accessPointActionInfo.copy(accessPointOperationData, list, action, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AccessPointOperationData getOperationData() {
        return this.operationData;
    }

    public final List<String> component2() {
        return this.uniqueIds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShouldPollActionStatus() {
        return this.shouldPollActionStatus;
    }

    public final AccessPointActionInfo copy(AccessPointOperationData operationData, List<String> uniqueIds, Action action, boolean shouldPollActionStatus) {
        Intrinsics.checkNotNullParameter(operationData, "operationData");
        Intrinsics.checkNotNullParameter(uniqueIds, "uniqueIds");
        Intrinsics.checkNotNullParameter(action, "action");
        return new AccessPointActionInfo(operationData, uniqueIds, action, shouldPollActionStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessPointActionInfo)) {
            return false;
        }
        AccessPointActionInfo accessPointActionInfo = (AccessPointActionInfo) other;
        return Intrinsics.areEqual(this.operationData, accessPointActionInfo.operationData) && Intrinsics.areEqual(this.uniqueIds, accessPointActionInfo.uniqueIds) && Intrinsics.areEqual(this.action, accessPointActionInfo.action) && this.shouldPollActionStatus == accessPointActionInfo.shouldPollActionStatus;
    }

    public final Action getAction() {
        return this.action;
    }

    public final String getActionUuid() {
        return this.operationData.getInput().getActionUuid();
    }

    public final AccessPointOperationData getOperationData() {
        return this.operationData;
    }

    public final boolean getShouldPollActionStatus() {
        return this.shouldPollActionStatus;
    }

    public final List<String> getUniqueIds() {
        return this.uniqueIds;
    }

    public int hashCode() {
        return Boolean.hashCode(this.shouldPollActionStatus) + ((this.action.hashCode() + B$$ExternalSyntheticOutline0.m(this.operationData.hashCode() * 31, 31, this.uniqueIds)) * 31);
    }

    public String toString() {
        return "AccessPointActionInfo(operationData=" + this.operationData + ", uniqueIds=" + this.uniqueIds + ", action=" + this.action + ", shouldPollActionStatus=" + this.shouldPollActionStatus + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
