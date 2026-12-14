package com.amazon.rabbit.android.onroad.core.securedelivery;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.nebulasdk.gateways.model.ActionStatus;
import com.amazon.nebulasdk.gateways.model.LockAction;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockActionTask.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/securedelivery/LockActionTaskStatus;", "", "actionStatus", "Lcom/amazon/nebulasdk/gateways/model/ActionStatus;", "lockAction", "Lcom/amazon/nebulasdk/gateways/model/LockAction;", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", "<init>", "(Lcom/amazon/nebulasdk/gateways/model/ActionStatus;Lcom/amazon/nebulasdk/gateways/model/LockAction;Ljava/lang/String;)V", "getActionStatus", "()Lcom/amazon/nebulasdk/gateways/model/ActionStatus;", "getLockAction", "()Lcom/amazon/nebulasdk/gateways/model/LockAction;", "getAccessPointId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockActionTaskStatus {
    private final String accessPointId;
    private final ActionStatus actionStatus;
    private final LockAction lockAction;

    public LockActionTaskStatus(ActionStatus actionStatus, LockAction lockAction, String accessPointId) {
        Intrinsics.checkNotNullParameter(actionStatus, "actionStatus");
        Intrinsics.checkNotNullParameter(lockAction, "lockAction");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        this.actionStatus = actionStatus;
        this.lockAction = lockAction;
        this.accessPointId = accessPointId;
    }

    public static /* synthetic */ LockActionTaskStatus copy$default(LockActionTaskStatus lockActionTaskStatus, ActionStatus actionStatus, LockAction lockAction, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            actionStatus = lockActionTaskStatus.actionStatus;
        }
        if ((i2 & 2) != 0) {
            lockAction = lockActionTaskStatus.lockAction;
        }
        if ((i2 & 4) != 0) {
            str = lockActionTaskStatus.accessPointId;
        }
        return lockActionTaskStatus.copy(actionStatus, lockAction, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ActionStatus getActionStatus() {
        return this.actionStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LockAction getLockAction() {
        return this.lockAction;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccessPointId() {
        return this.accessPointId;
    }

    public final LockActionTaskStatus copy(ActionStatus actionStatus, LockAction lockAction, String accessPointId) {
        Intrinsics.checkNotNullParameter(actionStatus, "actionStatus");
        Intrinsics.checkNotNullParameter(lockAction, "lockAction");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        return new LockActionTaskStatus(actionStatus, lockAction, accessPointId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LockActionTaskStatus)) {
            return false;
        }
        LockActionTaskStatus lockActionTaskStatus = (LockActionTaskStatus) other;
        return this.actionStatus == lockActionTaskStatus.actionStatus && this.lockAction == lockActionTaskStatus.lockAction && Intrinsics.areEqual(this.accessPointId, lockActionTaskStatus.accessPointId);
    }

    public final String getAccessPointId() {
        return this.accessPointId;
    }

    public final ActionStatus getActionStatus() {
        return this.actionStatus;
    }

    public final LockAction getLockAction() {
        return this.lockAction;
    }

    public int hashCode() {
        return this.accessPointId.hashCode() + ((this.lockAction.hashCode() + (this.actionStatus.hashCode() * 31)) * 31);
    }

    public String toString() {
        ActionStatus actionStatus = this.actionStatus;
        LockAction lockAction = this.lockAction;
        String str = this.accessPointId;
        StringBuilder sb = new StringBuilder("LockActionTaskStatus(actionStatus=");
        sb.append(actionStatus);
        sb.append(", lockAction=");
        sb.append(lockAction);
        sb.append(", accessPointId=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
