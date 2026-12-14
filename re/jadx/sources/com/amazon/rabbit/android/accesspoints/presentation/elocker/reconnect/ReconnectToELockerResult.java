package com.amazon.rabbit.android.accesspoints.presentation.elocker.reconnect;

import com.amazon.rabbit.android.accesspoints.data.elockers.ELockerConnectionStatus;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReconnectToELockerContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/elocker/reconnect/ReconnectToELockerResult;", "", "connectionStatus", "Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerConnectionStatus;", "attemptsCount", "", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerConnectionStatus;I)V", "getConnectionStatus$RabbitAndroidAccessPoints_release", "()Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerConnectionStatus;", "getAttemptsCount$RabbitAndroidAccessPoints_release", "()I", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReconnectToELockerResult {
    private final int attemptsCount;
    private final ELockerConnectionStatus connectionStatus;

    public ReconnectToELockerResult(ELockerConnectionStatus connectionStatus, int i2) {
        Intrinsics.checkNotNullParameter(connectionStatus, "connectionStatus");
        this.connectionStatus = connectionStatus;
        this.attemptsCount = i2;
    }

    public static /* synthetic */ ReconnectToELockerResult copy$default(ReconnectToELockerResult reconnectToELockerResult, ELockerConnectionStatus eLockerConnectionStatus, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            eLockerConnectionStatus = reconnectToELockerResult.connectionStatus;
        }
        if ((i3 & 2) != 0) {
            i2 = reconnectToELockerResult.attemptsCount;
        }
        return reconnectToELockerResult.copy(eLockerConnectionStatus, i2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
    public final ELockerConnectionStatus getConnectionStatus() {
        return this.connectionStatus;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
    public final int getAttemptsCount() {
        return this.attemptsCount;
    }

    public final ReconnectToELockerResult copy(ELockerConnectionStatus connectionStatus, int attemptsCount) {
        Intrinsics.checkNotNullParameter(connectionStatus, "connectionStatus");
        return new ReconnectToELockerResult(connectionStatus, attemptsCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReconnectToELockerResult)) {
            return false;
        }
        ReconnectToELockerResult reconnectToELockerResult = (ReconnectToELockerResult) other;
        return this.connectionStatus == reconnectToELockerResult.connectionStatus && this.attemptsCount == reconnectToELockerResult.attemptsCount;
    }

    public final int getAttemptsCount$RabbitAndroidAccessPoints_release() {
        return this.attemptsCount;
    }

    public final ELockerConnectionStatus getConnectionStatus$RabbitAndroidAccessPoints_release() {
        return this.connectionStatus;
    }

    public int hashCode() {
        return Integer.hashCode(this.attemptsCount) + (this.connectionStatus.hashCode() * 31);
    }

    public String toString() {
        return "ReconnectToELockerResult(connectionStatus=" + this.connectionStatus + ", attemptsCount=" + this.attemptsCount + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
