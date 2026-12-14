package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class TrackerMetrics {
    final int mCount;
    final AggregatedMetric mLocationExtrapolationM;
    final AggregatedMetric mPositionDistanceM;
    final AggregatedMetric mPositionErrorM;
    final AggregatedMetric mPositionExtrapolationM;
    final AggregatedMetric mProcessingDelayMs;
    final AggregatedMetric mRenderingDelayMs;
    final int mRollBackLong;
    final int mRollBackShort;

    public TrackerMetrics(int i2, AggregatedMetric aggregatedMetric, AggregatedMetric aggregatedMetric2, AggregatedMetric aggregatedMetric3, AggregatedMetric aggregatedMetric4, AggregatedMetric aggregatedMetric5, int i3, int i4, AggregatedMetric aggregatedMetric6) {
        this.mCount = i2;
        this.mProcessingDelayMs = aggregatedMetric;
        this.mRenderingDelayMs = aggregatedMetric2;
        this.mLocationExtrapolationM = aggregatedMetric3;
        this.mPositionExtrapolationM = aggregatedMetric4;
        this.mPositionDistanceM = aggregatedMetric5;
        this.mRollBackShort = i3;
        this.mRollBackLong = i4;
        this.mPositionErrorM = aggregatedMetric6;
    }

    public int getCount() {
        return this.mCount;
    }

    public AggregatedMetric getLocationExtrapolationM() {
        return this.mLocationExtrapolationM;
    }

    public AggregatedMetric getPositionDistanceM() {
        return this.mPositionDistanceM;
    }

    public AggregatedMetric getPositionErrorM() {
        return this.mPositionErrorM;
    }

    public AggregatedMetric getPositionExtrapolationM() {
        return this.mPositionExtrapolationM;
    }

    public AggregatedMetric getProcessingDelayMs() {
        return this.mProcessingDelayMs;
    }

    public AggregatedMetric getRenderingDelayMs() {
        return this.mRenderingDelayMs;
    }

    public int getRollBackLong() {
        return this.mRollBackLong;
    }

    public int getRollBackShort() {
        return this.mRollBackShort;
    }

    public String toString() {
        return "TrackerMetrics{mCount=" + this.mCount + ",mProcessingDelayMs=" + this.mProcessingDelayMs + ",mRenderingDelayMs=" + this.mRenderingDelayMs + ",mLocationExtrapolationM=" + this.mLocationExtrapolationM + ",mPositionExtrapolationM=" + this.mPositionExtrapolationM + ",mPositionDistanceM=" + this.mPositionDistanceM + ",mRollBackShort=" + this.mRollBackShort + ",mRollBackLong=" + this.mRollBackLong + ",mPositionErrorM=" + this.mPositionErrorM + VectorFormat.DEFAULT_SUFFIX;
    }
}
