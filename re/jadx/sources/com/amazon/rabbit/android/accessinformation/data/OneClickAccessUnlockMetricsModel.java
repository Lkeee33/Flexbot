package com.amazon.rabbit.android.accessinformation.data;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneClickAccessUnlockMetricsModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/data/OneClickAccessUnlockMetricsModel;", "", "actionUuid", "", "amazonAccessExitElapsedTime", "", "<init>", "(Ljava/lang/String;Ljava/lang/Long;)V", "getActionUuid", "()Ljava/lang/String;", "getAmazonAccessExitElapsedTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/amazon/rabbit/android/accessinformation/data/OneClickAccessUnlockMetricsModel;", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OneClickAccessUnlockMetricsModel {
    public static final int $stable = 0;
    private final String actionUuid;
    private final Long amazonAccessExitElapsedTime;

    public OneClickAccessUnlockMetricsModel(String actionUuid, Long l2) {
        Intrinsics.checkNotNullParameter(actionUuid, "actionUuid");
        this.actionUuid = actionUuid;
        this.amazonAccessExitElapsedTime = l2;
    }

    public static /* synthetic */ OneClickAccessUnlockMetricsModel copy$default(OneClickAccessUnlockMetricsModel oneClickAccessUnlockMetricsModel, String str, Long l2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = oneClickAccessUnlockMetricsModel.actionUuid;
        }
        if ((i2 & 2) != 0) {
            l2 = oneClickAccessUnlockMetricsModel.amazonAccessExitElapsedTime;
        }
        return oneClickAccessUnlockMetricsModel.copy(str, l2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActionUuid() {
        return this.actionUuid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getAmazonAccessExitElapsedTime() {
        return this.amazonAccessExitElapsedTime;
    }

    public final OneClickAccessUnlockMetricsModel copy(String actionUuid, Long amazonAccessExitElapsedTime) {
        Intrinsics.checkNotNullParameter(actionUuid, "actionUuid");
        return new OneClickAccessUnlockMetricsModel(actionUuid, amazonAccessExitElapsedTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneClickAccessUnlockMetricsModel)) {
            return false;
        }
        OneClickAccessUnlockMetricsModel oneClickAccessUnlockMetricsModel = (OneClickAccessUnlockMetricsModel) other;
        return Intrinsics.areEqual(this.actionUuid, oneClickAccessUnlockMetricsModel.actionUuid) && Intrinsics.areEqual(this.amazonAccessExitElapsedTime, oneClickAccessUnlockMetricsModel.amazonAccessExitElapsedTime);
    }

    public final String getActionUuid() {
        return this.actionUuid;
    }

    public final Long getAmazonAccessExitElapsedTime() {
        return this.amazonAccessExitElapsedTime;
    }

    public int hashCode() {
        int iHashCode = this.actionUuid.hashCode() * 31;
        Long l2 = this.amazonAccessExitElapsedTime;
        return iHashCode + (l2 == null ? 0 : l2.hashCode());
    }

    public String toString() {
        return "OneClickAccessUnlockMetricsModel(actionUuid=" + this.actionUuid + ", amazonAccessExitElapsedTime=" + this.amazonAccessExitElapsedTime + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
