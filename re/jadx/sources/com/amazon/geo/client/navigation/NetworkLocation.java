package com.amazon.geo.client.navigation;

import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class NetworkLocation {
    final double mConfidenceLevel;
    final NetworkLocationCoraltype mCoralType;
    final double mNormalizedOffset;
    final long mOppositeSegmentId;
    final double mPenalty;
    final ArrayList<Double> mPointOnSegment;
    final double mSegmentDirection;
    final long mSegmentId;
    final SideOfRoad mSide;
    final double mSnapDistance;
    final NetworkLocationType mType;

    public NetworkLocation(double d2, double d3, long j2, double d4, ArrayList<Double> arrayList, double d5, long j3, SideOfRoad sideOfRoad, double d6, NetworkLocationType networkLocationType, NetworkLocationCoraltype networkLocationCoraltype) {
        this.mConfidenceLevel = d2;
        this.mNormalizedOffset = d3;
        this.mOppositeSegmentId = j2;
        this.mPenalty = d4;
        this.mPointOnSegment = arrayList;
        this.mSegmentDirection = d5;
        this.mSegmentId = j3;
        this.mSide = sideOfRoad;
        this.mSnapDistance = d6;
        this.mType = networkLocationType;
        this.mCoralType = networkLocationCoraltype;
    }

    public double getConfidenceLevel() {
        return this.mConfidenceLevel;
    }

    public NetworkLocationCoraltype getCoralType() {
        return this.mCoralType;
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

    public ArrayList<Double> getPointOnSegment() {
        return this.mPointOnSegment;
    }

    public double getSegmentDirection() {
        return this.mSegmentDirection;
    }

    public long getSegmentId() {
        return this.mSegmentId;
    }

    public SideOfRoad getSide() {
        return this.mSide;
    }

    public double getSnapDistance() {
        return this.mSnapDistance;
    }

    public NetworkLocationType getType() {
        return this.mType;
    }

    public String toString() {
        return "NetworkLocation{mConfidenceLevel=" + this.mConfidenceLevel + ",mNormalizedOffset=" + this.mNormalizedOffset + ",mOppositeSegmentId=" + this.mOppositeSegmentId + ",mPenalty=" + this.mPenalty + ",mPointOnSegment=" + this.mPointOnSegment + ",mSegmentDirection=" + this.mSegmentDirection + ",mSegmentId=" + this.mSegmentId + ",mSide=" + this.mSide + ",mSnapDistance=" + this.mSnapDistance + ",mType=" + this.mType + ",mCoralType=" + this.mCoralType + VectorFormat.DEFAULT_SUFFIX;
    }
}
