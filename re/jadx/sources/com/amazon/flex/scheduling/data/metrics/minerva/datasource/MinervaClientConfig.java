package com.amazon.flex.scheduling.data.metrics.minerva.datasource;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MinervaClientConfig.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/data/metrics/minerva/datasource/MinervaClientConfig;", "", "metricLimit", "", "<init>", "(I)V", "getMetricLimit", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MinervaClientConfig {
    public static final int $stable = 0;
    private static final int RECORD_METRIC_LIMIT = 150;
    private final int metricLimit;

    public MinervaClientConfig() {
        this(0, 1, null);
    }

    public MinervaClientConfig(int i2) {
        this.metricLimit = i2;
    }

    public /* synthetic */ MinervaClientConfig(int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 150 : i2);
    }

    public static /* synthetic */ MinervaClientConfig copy$default(MinervaClientConfig minervaClientConfig, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = minervaClientConfig.metricLimit;
        }
        return minervaClientConfig.copy(i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMetricLimit() {
        return this.metricLimit;
    }

    public final MinervaClientConfig copy(int metricLimit) {
        return new MinervaClientConfig(metricLimit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MinervaClientConfig) && this.metricLimit == ((MinervaClientConfig) other).metricLimit;
    }

    public final int getMetricLimit() {
        return this.metricLimit;
    }

    public int hashCode() {
        return Integer.hashCode(this.metricLimit);
    }

    public String toString() {
        return Transition$$ExternalSyntheticLambda2.m(this.metricLimit, "MinervaClientConfig(metricLimit=", CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
