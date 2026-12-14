package com.amazon.rabbit.android.bunny;

import a.c$$ExternalSyntheticOutline0;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.business.navigation.Reason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitLastActionTracker.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/bunny/LastActivatedStop;", "", "lastActionTimeStamp", "", "stopId", "", "reason", "Lcom/amazon/rabbit/android/business/navigation/Reason;", "<init>", "(JLjava/lang/String;Lcom/amazon/rabbit/android/business/navigation/Reason;)V", "getLastActionTimeStamp", "()J", "getStopId", "()Ljava/lang/String;", "getReason", "()Lcom/amazon/rabbit/android/business/navigation/Reason;", "getRelativeLastActionTime", "latestRabbitConnectTime", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitBunnyIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LastActivatedStop {
    private final long lastActionTimeStamp;
    private final Reason reason;
    private final String stopId;

    public LastActivatedStop() {
        this(0L, null, null, 7, null);
    }

    public LastActivatedStop(long j2, String stopId, Reason reason) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.lastActionTimeStamp = j2;
        this.stopId = stopId;
        this.reason = reason;
    }

    public /* synthetic */ LastActivatedStop(long j2, String str, Reason reason, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? Reason.DEFAULT : reason);
    }

    public static /* synthetic */ LastActivatedStop copy$default(LastActivatedStop lastActivatedStop, long j2, String str, Reason reason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = lastActivatedStop.lastActionTimeStamp;
        }
        if ((i2 & 2) != 0) {
            str = lastActivatedStop.stopId;
        }
        if ((i2 & 4) != 0) {
            reason = lastActivatedStop.reason;
        }
        return lastActivatedStop.copy(j2, str, reason);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getLastActionTimeStamp() {
        return this.lastActionTimeStamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Reason getReason() {
        return this.reason;
    }

    public final LastActivatedStop copy(long lastActionTimeStamp, String stopId, Reason reason) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new LastActivatedStop(lastActionTimeStamp, stopId, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LastActivatedStop)) {
            return false;
        }
        LastActivatedStop lastActivatedStop = (LastActivatedStop) other;
        return this.lastActionTimeStamp == lastActivatedStop.lastActionTimeStamp && Intrinsics.areEqual(this.stopId, lastActivatedStop.stopId) && this.reason == lastActivatedStop.reason;
    }

    public final long getLastActionTimeStamp() {
        return this.lastActionTimeStamp;
    }

    public final Reason getReason() {
        return this.reason;
    }

    public final long getRelativeLastActionTime(long latestRabbitConnectTime) {
        long j2 = this.lastActionTimeStamp;
        if (j2 > 0) {
            return latestRabbitConnectTime - j2;
        }
        return 0L;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public int hashCode() {
        return this.reason.hashCode() + c$$ExternalSyntheticOutline0.m(Long.hashCode(this.lastActionTimeStamp) * 31, 31, this.stopId);
    }

    public String toString() {
        long j2 = this.lastActionTimeStamp;
        String str = this.stopId;
        Reason reason = this.reason;
        StringBuilder sbM = MuxerUtil$$ExternalSyntheticOutline0.m(j2, "LastActivatedStop(lastActionTimeStamp=", ", stopId=", str);
        sbM.append(", reason=");
        sbM.append(reason);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
