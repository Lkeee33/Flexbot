package com.amazon.geo.client.navigation;

import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ECRoadNetworkLocation {
    final double mConfidenceLevel;
    final double mNormalizedOffset;
    final long mOppositeSegmentId;
    final double mPenalty;
    final Coordinate mPointOnSegment;
    final double mSegmentDirection;
    final long mSegmentId;
    final ECSideOfRoad mSide;
    final double mSnapDistance;

    public ECRoadNetworkLocation(double d2, double d3, long j2, long j3, double d4, Coordinate coordinate, double d5, ECSideOfRoad eCSideOfRoad, double d6) {
        this.mConfidenceLevel = d2;
        this.mNormalizedOffset = d3;
        this.mSegmentId = j2;
        this.mOppositeSegmentId = j3;
        this.mPenalty = d4;
        this.mPointOnSegment = coordinate;
        this.mSegmentDirection = d5;
        this.mSide = eCSideOfRoad;
        this.mSnapDistance = d6;
    }

    public double getConfidenceLevel() {
        return this.mConfidenceLevel;
    }

    public double getNormalizedOffset() {
        return this.mNormalizedOffset;
    }

    public long getOppositeSegmentId() {
        return this.mOppositeSegmentId;
    }

    public double getPenalty() {
        return this.mPenalty;
    }

    public Coordinate getPointOnSegment() {
        return this.mPointOnSegment;
    }

    public double getSegmentDirection() {
        return this.mSegmentDirection;
    }

    public long getSegmentId() {
        return this.mSegmentId;
    }

    public ECSideOfRoad getSide() {
        return this.mSide;
    }

    public double getSnapDistance() {
        return this.mSnapDistance;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ECRoadNetworkLocation{mConfidenceLevel=");
        sb.append(this.mConfidenceLevel);
        sb.append(",mNormalizedOffset=");
        sb.append(this.mNormalizedOffset);
        sb.append(",mSegmentId=");
        sb.append(this.mSegmentId);
        sb.append(",mOppositeSegmentId=");
        sb.append(this.mOppositeSegmentId);
        sb.append(",mPenalty=");
        sb.append(this.mPenalty);
        sb.append(",mPointOnSegment=");
        sb.append(this.mPointOnSegment);
        sb.append(",mSegmentDirection=");
        sb.append(this.mSegmentDirection);
        sb.append(",mSide=");
        sb.append(this.mSide);
        sb.append(",mSnapDistance=");
        return zzbe$$ExternalSyntheticOutline0.m(sb, this.mSnapDistance, VectorFormat.DEFAULT_SUFFIX);
    }
}
