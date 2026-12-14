package com.amazon.geo.client.navigation;

import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ECSnapOptions {
    public static final double DEFAULT_BACKTRACKING_FACTOR = 0.1d;
    public static final double DEFAULT_DISTANCE_PROBABILITY_BETA_FACTOR = 2.0d;
    final double mBacktrackingFactor;
    final double mDistanceProbabilityBetaFactor;
    final int mLatticePruneInterval;
    final int mLocationTraceWindowLength;
    final int mMaximumLatticeLength;
    final ECSnapScoringMode mScoringMode;
    final ECTraceScoringMode mTraceScoringMode;

    public ECSnapOptions(ECSnapScoringMode eCSnapScoringMode, ECTraceScoringMode eCTraceScoringMode, int i2, int i3, int i4, double d2, double d3) {
        this.mScoringMode = eCSnapScoringMode;
        this.mTraceScoringMode = eCTraceScoringMode;
        this.mLocationTraceWindowLength = i2;
        this.mLatticePruneInterval = i3;
        this.mMaximumLatticeLength = i4;
        this.mBacktrackingFactor = d2;
        this.mDistanceProbabilityBetaFactor = d3;
    }

    public double getBacktrackingFactor() {
        return this.mBacktrackingFactor;
    }

    public double getDistanceProbabilityBetaFactor() {
        return this.mDistanceProbabilityBetaFactor;
    }

    public int getLatticePruneInterval() {
        return this.mLatticePruneInterval;
    }

    public int getLocationTraceWindowLength() {
        return this.mLocationTraceWindowLength;
    }

    public int getMaximumLatticeLength() {
        return this.mMaximumLatticeLength;
    }

    public ECSnapScoringMode getScoringMode() {
        return this.mScoringMode;
    }

    public ECTraceScoringMode getTraceScoringMode() {
        return this.mTraceScoringMode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ECSnapOptions{mScoringMode=");
        sb.append(this.mScoringMode);
        sb.append(",mTraceScoringMode=");
        sb.append(this.mTraceScoringMode);
        sb.append(",mLocationTraceWindowLength=");
        sb.append(this.mLocationTraceWindowLength);
        sb.append(",mLatticePruneInterval=");
        sb.append(this.mLatticePruneInterval);
        sb.append(",mMaximumLatticeLength=");
        sb.append(this.mMaximumLatticeLength);
        sb.append(",mBacktrackingFactor=");
        sb.append(this.mBacktrackingFactor);
        sb.append(",mDistanceProbabilityBetaFactor=");
        return zzbe$$ExternalSyntheticOutline0.m(sb, this.mDistanceProbabilityBetaFactor, VectorFormat.DEFAULT_SUFFIX);
    }
}
