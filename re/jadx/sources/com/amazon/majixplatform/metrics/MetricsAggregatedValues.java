package com.amazon.majixplatform.metrics;

import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import kotlin.Metadata;

/* JADX INFO: compiled from: MetricsAggregatedValues.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003Jm\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010+\u001a\u00020,HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013¨\u0006-"}, d2 = {"Lcom/amazon/majixplatform/metrics/MetricsAggregatedValues;", "", "count", "", "average", "", "stdDev", "minValue", "p25Value", "p50Value", "p75Value", "p95Value", "p99Value", "maxValue", "<init>", "(IDDDDDDDDD)V", "getCount", "()I", "getAverage", "()D", "getStdDev", "getMinValue", "getP25Value", "getP50Value", "getP75Value", "getP95Value", "getP99Value", "getMaxValue", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MetricsAggregatedValues {
    private final double average;
    private final int count;
    private final double maxValue;
    private final double minValue;
    private final double p25Value;
    private final double p50Value;
    private final double p75Value;
    private final double p95Value;
    private final double p99Value;
    private final double stdDev;

    public MetricsAggregatedValues(int i2, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10) {
        this.count = i2;
        this.average = d2;
        this.stdDev = d3;
        this.minValue = d4;
        this.p25Value = d5;
        this.p50Value = d6;
        this.p75Value = d7;
        this.p95Value = d8;
        this.p99Value = d9;
        this.maxValue = d10;
    }

    public static /* synthetic */ MetricsAggregatedValues copy$default(MetricsAggregatedValues metricsAggregatedValues, int i2, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, int i3, Object obj) {
        double d11;
        double d12;
        int i4 = (i3 & 1) != 0 ? metricsAggregatedValues.count : i2;
        double d13 = (i3 & 2) != 0 ? metricsAggregatedValues.average : d2;
        double d14 = (i3 & 4) != 0 ? metricsAggregatedValues.stdDev : d3;
        double d15 = (i3 & 8) != 0 ? metricsAggregatedValues.minValue : d4;
        double d16 = (i3 & 16) != 0 ? metricsAggregatedValues.p25Value : d5;
        double d17 = (i3 & 32) != 0 ? metricsAggregatedValues.p50Value : d6;
        double d18 = (i3 & 64) != 0 ? metricsAggregatedValues.p75Value : d7;
        int i5 = i4;
        double d19 = (i3 & 128) != 0 ? metricsAggregatedValues.p95Value : d8;
        double d20 = (i3 & 256) != 0 ? metricsAggregatedValues.p99Value : d9;
        if ((i3 & 512) != 0) {
            d12 = d20;
            d11 = metricsAggregatedValues.maxValue;
        } else {
            d11 = d10;
            d12 = d20;
        }
        return metricsAggregatedValues.copy(i5, d13, d14, d15, d16, d17, d18, d19, d12, d11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final double getMaxValue() {
        return this.maxValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getAverage() {
        return this.average;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getStdDev() {
        return this.stdDev;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getMinValue() {
        return this.minValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getP25Value() {
        return this.p25Value;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getP50Value() {
        return this.p50Value;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getP75Value() {
        return this.p75Value;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getP95Value() {
        return this.p95Value;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getP99Value() {
        return this.p99Value;
    }

    public final MetricsAggregatedValues copy(int count, double average, double stdDev, double minValue, double p25Value, double p50Value, double p75Value, double p95Value, double p99Value, double maxValue) {
        return new MetricsAggregatedValues(count, average, stdDev, minValue, p25Value, p50Value, p75Value, p95Value, p99Value, maxValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetricsAggregatedValues)) {
            return false;
        }
        MetricsAggregatedValues metricsAggregatedValues = (MetricsAggregatedValues) other;
        return this.count == metricsAggregatedValues.count && Double.compare(this.average, metricsAggregatedValues.average) == 0 && Double.compare(this.stdDev, metricsAggregatedValues.stdDev) == 0 && Double.compare(this.minValue, metricsAggregatedValues.minValue) == 0 && Double.compare(this.p25Value, metricsAggregatedValues.p25Value) == 0 && Double.compare(this.p50Value, metricsAggregatedValues.p50Value) == 0 && Double.compare(this.p75Value, metricsAggregatedValues.p75Value) == 0 && Double.compare(this.p95Value, metricsAggregatedValues.p95Value) == 0 && Double.compare(this.p99Value, metricsAggregatedValues.p99Value) == 0 && Double.compare(this.maxValue, metricsAggregatedValues.maxValue) == 0;
    }

    public final double getAverage() {
        return this.average;
    }

    public final int getCount() {
        return this.count;
    }

    public final double getMaxValue() {
        return this.maxValue;
    }

    public final double getMinValue() {
        return this.minValue;
    }

    public final double getP25Value() {
        return this.p25Value;
    }

    public final double getP50Value() {
        return this.p50Value;
    }

    public final double getP75Value() {
        return this.p75Value;
    }

    public final double getP95Value() {
        return this.p95Value;
    }

    public final double getP99Value() {
        return this.p99Value;
    }

    public final double getStdDev() {
        return this.stdDev;
    }

    public int hashCode() {
        return Double.hashCode(this.maxValue) + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.p99Value, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.p95Value, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.p75Value, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.p50Value, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.p25Value, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.minValue, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.stdDev, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.average, Integer.hashCode(this.count) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        int i2 = this.count;
        double d2 = this.average;
        double d3 = this.stdDev;
        double d4 = this.minValue;
        double d5 = this.p25Value;
        double d6 = this.p50Value;
        double d7 = this.p75Value;
        double d8 = this.p95Value;
        double d9 = this.p99Value;
        double d10 = this.maxValue;
        StringBuilder sb = new StringBuilder("MetricsAggregatedValues(count=");
        sb.append(i2);
        sb.append(", average=");
        sb.append(d2);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d3, ", stdDev=", ", minValue=", sb);
        sb.append(d4);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d5, ", p25Value=", ", p50Value=", sb);
        sb.append(d6);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d7, ", p75Value=", ", p95Value=", sb);
        sb.append(d8);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d9, ", p99Value=", ", maxValue=", sb);
        return zzbe$$ExternalSyntheticOutline0.m(sb, d10, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
