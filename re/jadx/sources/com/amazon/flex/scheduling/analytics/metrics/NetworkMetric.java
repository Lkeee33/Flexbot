package com.amazon.flex.scheduling.analytics.metrics;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: Metric.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\n\u0010\u0012\u001a\u00020\u0013H\u0096\u0080\u0004J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/amazon/flex/scheduling/analytics/metrics/NetworkMetric;", "Lcom/amazon/flex/scheduling/analytics/metrics/Metric;", EzetapConstants.CODE, "", "success", "", "latency", "operation", "", "<init>", "(JDDLjava/lang/String;)V", "getCode", "()J", "getSuccess", "()D", "getLatency", "getOperation", "()Ljava/lang/String;", "hashCode", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NetworkMetric implements Metric {
    public static final int $stable = 0;
    private final long code;
    private final double latency;
    private final String operation;
    private final double success;

    public NetworkMetric(long j2, double d2, double d3, String operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.code = j2;
        this.success = d2;
        this.latency = d3;
        this.operation = operation;
    }

    public static /* synthetic */ NetworkMetric copy$default(NetworkMetric networkMetric, long j2, double d2, double d3, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = networkMetric.code;
        }
        long j3 = j2;
        if ((i2 & 2) != 0) {
            d2 = networkMetric.success;
        }
        double d4 = d2;
        if ((i2 & 4) != 0) {
            d3 = networkMetric.latency;
        }
        double d5 = d3;
        if ((i2 & 8) != 0) {
            str = networkMetric.operation;
        }
        return networkMetric.copy(j3, d4, d5, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getLatency() {
        return this.latency;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOperation() {
        return this.operation;
    }

    public final NetworkMetric copy(long code, double success, double latency, String operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return new NetworkMetric(code, success, latency, operation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkMetric)) {
            return false;
        }
        NetworkMetric networkMetric = (NetworkMetric) other;
        return this.code == networkMetric.code && Double.compare(this.success, networkMetric.success) == 0 && Double.compare(this.latency, networkMetric.latency) == 0 && Intrinsics.areEqual(this.operation, networkMetric.operation);
    }

    public final long getCode() {
        return this.code;
    }

    public final double getLatency() {
        return this.latency;
    }

    public final String getOperation() {
        return this.operation;
    }

    public final double getSuccess() {
        return this.success;
    }

    public int hashCode() {
        return Long.hashCode(this.code) + (this.operation.hashCode() * 31);
    }

    public String toString() {
        long j2 = this.code;
        double d2 = this.success;
        double d3 = this.latency;
        String str = this.operation;
        StringBuilder sbM = CCMParameters$$ExternalSyntheticOutline0.m(j2, "NetworkMetric(code=", ", success=");
        sbM.append(d2);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d3, ", latency=", ", operation=", sbM);
        return G$$ExternalSyntheticOutline0.m(sbM, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
