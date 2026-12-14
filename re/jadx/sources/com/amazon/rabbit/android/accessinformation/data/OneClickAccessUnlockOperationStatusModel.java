package com.amazon.rabbit.android.accessinformation.data;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.nebulasdk.gateways.model.ActionStatus;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneClickAccessUnlockOperationStatusModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/data/OneClickAccessUnlockOperationStatusModel;", "", "actionStatus", "Lcom/amazon/nebulasdk/gateways/model/ActionStatus;", "<init>", "(Lcom/amazon/nebulasdk/gateways/model/ActionStatus;)V", "getActionStatus", "()Lcom/amazon/nebulasdk/gateways/model/ActionStatus;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OneClickAccessUnlockOperationStatusModel {
    public static final int $stable = 0;
    private final ActionStatus actionStatus;

    public OneClickAccessUnlockOperationStatusModel(ActionStatus actionStatus) {
        Intrinsics.checkNotNullParameter(actionStatus, "actionStatus");
        this.actionStatus = actionStatus;
    }

    public static /* synthetic */ OneClickAccessUnlockOperationStatusModel copy$default(OneClickAccessUnlockOperationStatusModel oneClickAccessUnlockOperationStatusModel, ActionStatus actionStatus, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            actionStatus = oneClickAccessUnlockOperationStatusModel.actionStatus;
        }
        return oneClickAccessUnlockOperationStatusModel.copy(actionStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ActionStatus getActionStatus() {
        return this.actionStatus;
    }

    public final OneClickAccessUnlockOperationStatusModel copy(ActionStatus actionStatus) {
        Intrinsics.checkNotNullParameter(actionStatus, "actionStatus");
        return new OneClickAccessUnlockOperationStatusModel(actionStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OneClickAccessUnlockOperationStatusModel) && this.actionStatus == ((OneClickAccessUnlockOperationStatusModel) other).actionStatus;
    }

    public final ActionStatus getActionStatus() {
        return this.actionStatus;
    }

    public int hashCode() {
        return this.actionStatus.hashCode();
    }

    public String toString() {
        return "OneClickAccessUnlockOperationStatusModel(actionStatus=" + this.actionStatus + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
