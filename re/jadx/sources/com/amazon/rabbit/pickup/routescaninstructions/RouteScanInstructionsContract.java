package com.amazon.rabbit.pickup.routescaninstructions;

import a.c$$ExternalSyntheticOutline0;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.business.metrics.PUBRMetricsHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteScanInstructionsContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/pickup/routescaninstructions/RouteScanInstructionsContract;", "", "routeInterval", "", "sessionId", "", "metricsHelper", "Lcom/amazon/rabbit/returns/business/metrics/PUBRMetricsHelper;", "<init>", "(JLjava/lang/String;Lcom/amazon/rabbit/returns/business/metrics/PUBRMetricsHelper;)V", "getRouteInterval", "()J", "getSessionId", "()Ljava/lang/String;", "getMetricsHelper", "()Lcom/amazon/rabbit/returns/business/metrics/PUBRMetricsHelper;", "setMetricsHelper", "(Lcom/amazon/rabbit/returns/business/metrics/PUBRMetricsHelper;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteScanInstructionsContract {
    private PUBRMetricsHelper metricsHelper;
    private final long routeInterval;
    private final String sessionId;

    public RouteScanInstructionsContract(long j2, String sessionId, PUBRMetricsHelper metricsHelper) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(metricsHelper, "metricsHelper");
        this.routeInterval = j2;
        this.sessionId = sessionId;
        this.metricsHelper = metricsHelper;
    }

    public static /* synthetic */ RouteScanInstructionsContract copy$default(RouteScanInstructionsContract routeScanInstructionsContract, long j2, String str, PUBRMetricsHelper pUBRMetricsHelper, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = routeScanInstructionsContract.routeInterval;
        }
        if ((i2 & 2) != 0) {
            str = routeScanInstructionsContract.sessionId;
        }
        if ((i2 & 4) != 0) {
            pUBRMetricsHelper = routeScanInstructionsContract.metricsHelper;
        }
        return routeScanInstructionsContract.copy(j2, str, pUBRMetricsHelper);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getRouteInterval() {
        return this.routeInterval;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PUBRMetricsHelper getMetricsHelper() {
        return this.metricsHelper;
    }

    public final RouteScanInstructionsContract copy(long routeInterval, String sessionId, PUBRMetricsHelper metricsHelper) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(metricsHelper, "metricsHelper");
        return new RouteScanInstructionsContract(routeInterval, sessionId, metricsHelper);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteScanInstructionsContract)) {
            return false;
        }
        RouteScanInstructionsContract routeScanInstructionsContract = (RouteScanInstructionsContract) other;
        return this.routeInterval == routeScanInstructionsContract.routeInterval && Intrinsics.areEqual(this.sessionId, routeScanInstructionsContract.sessionId) && Intrinsics.areEqual(this.metricsHelper, routeScanInstructionsContract.metricsHelper);
    }

    public final PUBRMetricsHelper getMetricsHelper() {
        return this.metricsHelper;
    }

    public final long getRouteInterval() {
        return this.routeInterval;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        return this.metricsHelper.hashCode() + c$$ExternalSyntheticOutline0.m(Long.hashCode(this.routeInterval) * 31, 31, this.sessionId);
    }

    public final void setMetricsHelper(PUBRMetricsHelper pUBRMetricsHelper) {
        Intrinsics.checkNotNullParameter(pUBRMetricsHelper, "<set-?>");
        this.metricsHelper = pUBRMetricsHelper;
    }

    public String toString() {
        long j2 = this.routeInterval;
        String str = this.sessionId;
        PUBRMetricsHelper pUBRMetricsHelper = this.metricsHelper;
        StringBuilder sbM = MuxerUtil$$ExternalSyntheticOutline0.m(j2, "RouteScanInstructionsContract(routeInterval=", ", sessionId=", str);
        sbM.append(", metricsHelper=");
        sbM.append(pUBRMetricsHelper);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
