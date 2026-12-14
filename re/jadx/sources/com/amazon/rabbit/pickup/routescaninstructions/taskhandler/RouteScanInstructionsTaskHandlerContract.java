package com.amazon.rabbit.pickup.routescaninstructions.taskhandler;

import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteScanInstructionsTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/pickup/routescaninstructions/taskhandler/RouteScanInstructionsTaskHandlerContract;", "", "routeInterval", "", "sessionId", "", "<init>", "(JLjava/lang/String;)V", "getRouteInterval", "()J", "getSessionId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteScanInstructionsTaskHandlerContract {
    private final long routeInterval;
    private final String sessionId;

    public RouteScanInstructionsTaskHandlerContract(long j2, String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.routeInterval = j2;
        this.sessionId = sessionId;
    }

    public static /* synthetic */ RouteScanInstructionsTaskHandlerContract copy$default(RouteScanInstructionsTaskHandlerContract routeScanInstructionsTaskHandlerContract, long j2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = routeScanInstructionsTaskHandlerContract.routeInterval;
        }
        if ((i2 & 2) != 0) {
            str = routeScanInstructionsTaskHandlerContract.sessionId;
        }
        return routeScanInstructionsTaskHandlerContract.copy(j2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getRouteInterval() {
        return this.routeInterval;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    public final RouteScanInstructionsTaskHandlerContract copy(long routeInterval, String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new RouteScanInstructionsTaskHandlerContract(routeInterval, sessionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteScanInstructionsTaskHandlerContract)) {
            return false;
        }
        RouteScanInstructionsTaskHandlerContract routeScanInstructionsTaskHandlerContract = (RouteScanInstructionsTaskHandlerContract) other;
        return this.routeInterval == routeScanInstructionsTaskHandlerContract.routeInterval && Intrinsics.areEqual(this.sessionId, routeScanInstructionsTaskHandlerContract.sessionId);
    }

    public final long getRouteInterval() {
        return this.routeInterval;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        return this.sessionId.hashCode() + (Long.hashCode(this.routeInterval) * 31);
    }

    public String toString() {
        StringBuilder sbM = MuxerUtil$$ExternalSyntheticOutline0.m(this.routeInterval, "RouteScanInstructionsTaskHandlerContract(routeInterval=", ", sessionId=", this.sessionId);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
