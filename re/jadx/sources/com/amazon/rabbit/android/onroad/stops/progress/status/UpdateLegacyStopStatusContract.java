package com.amazon.rabbit.android.onroad.stops.progress.status;

import com.amazon.rabbit.android.data.stops.model.StopProgressStatus;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateLegacyStopStatusContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/onroad/stops/progress/status/UpdateLegacyStopStatusContract;", "", "stopId", "", "status", "Lcom/amazon/rabbit/android/data/stops/model/StopProgressStatus;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/data/stops/model/StopProgressStatus;)V", "getStopId$RabbitAndroidOnRoad_release", "()Ljava/lang/String;", "getStatus$RabbitAndroidOnRoad_release", "()Lcom/amazon/rabbit/android/data/stops/model/StopProgressStatus;", "component1", "component1$RabbitAndroidOnRoad_release", "component2", "component2$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UpdateLegacyStopStatusContract {
    private final StopProgressStatus status;
    private final String stopId;

    public UpdateLegacyStopStatusContract(String stopId, StopProgressStatus status) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(status, "status");
        this.stopId = stopId;
        this.status = status;
    }

    public static /* synthetic */ UpdateLegacyStopStatusContract copy$default(UpdateLegacyStopStatusContract updateLegacyStopStatusContract, String str, StopProgressStatus stopProgressStatus, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = updateLegacyStopStatusContract.stopId;
        }
        if ((i2 & 2) != 0) {
            stopProgressStatus = updateLegacyStopStatusContract.status;
        }
        return updateLegacyStopStatusContract.copy(str, stopProgressStatus);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidOnRoad_release, reason: from getter */
    public final StopProgressStatus getStatus() {
        return this.status;
    }

    public final UpdateLegacyStopStatusContract copy(String stopId, StopProgressStatus status) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(status, "status");
        return new UpdateLegacyStopStatusContract(stopId, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateLegacyStopStatusContract)) {
            return false;
        }
        UpdateLegacyStopStatusContract updateLegacyStopStatusContract = (UpdateLegacyStopStatusContract) other;
        return Intrinsics.areEqual(this.stopId, updateLegacyStopStatusContract.stopId) && this.status == updateLegacyStopStatusContract.status;
    }

    public final StopProgressStatus getStatus$RabbitAndroidOnRoad_release() {
        return this.status;
    }

    public final String getStopId$RabbitAndroidOnRoad_release() {
        return this.stopId;
    }

    public int hashCode() {
        return this.status.hashCode() + (this.stopId.hashCode() * 31);
    }

    public String toString() {
        return "UpdateLegacyStopStatusContract(stopId=" + this.stopId + ", status=" + this.status + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
