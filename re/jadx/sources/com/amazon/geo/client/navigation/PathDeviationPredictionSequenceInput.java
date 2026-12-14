package com.amazon.geo.client.navigation;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class PathDeviationPredictionSequenceInput {
    final double mCountPossibleOutbounds;
    final double mCountRoutePackages;
    final double mCountRouteStops;
    final double mCountShapeTurns;
    final double mCurrentDistanceToDestination;
    final double mCurrentPathDistance;
    final double mCurrentPathTime;
    final long mCurrentSegmentRsmId;
    final double mCurrentSpeed;
    final DayOfWeek mDayOfWeek;
    final double mDivergenceCount;
    final int mHourOfDay;
    final boolean mMissingDeliveryAccessRestricted;
    final boolean mMissingIsPrivateRoad;
    final boolean mMissingLanesCount;
    final boolean mMissingNoCommercial;
    final boolean mMissingNoThrough;
    final double mPathTurnAngle;
    final boolean mRestrictedPedestrianCrossingCurrentSegment;
    final boolean mRestrictedVehicleCrossingCurrentSegment;
    final int mRoadClassCurrentSegment;
    final int mRoadClassNextSegment;
    final double mSpeedLimitCurrentSegment;
    final double mSpeedLimitNextSegment;
    final double mTotalPathDistance;
    final double mTotalPathTime;
    final PathDeviationPredictionTransporterType mTransporterType;

    public PathDeviationPredictionSequenceInput(double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13, int i2, double d14, double d15, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, DayOfWeek dayOfWeek, int i3, int i4, PathDeviationPredictionTransporterType pathDeviationPredictionTransporterType, long j2) {
        this.mCurrentPathDistance = d2;
        this.mCurrentPathTime = d3;
        this.mCurrentDistanceToDestination = d4;
        this.mDivergenceCount = d5;
        this.mSpeedLimitCurrentSegment = d6;
        this.mCountPossibleOutbounds = d7;
        this.mTotalPathDistance = d8;
        this.mTotalPathTime = d9;
        this.mCountShapeTurns = d10;
        this.mCurrentSpeed = d11;
        this.mPathTurnAngle = d12;
        this.mSpeedLimitNextSegment = d13;
        this.mHourOfDay = i2;
        this.mCountRoutePackages = d14;
        this.mCountRouteStops = d15;
        this.mMissingLanesCount = z2;
        this.mMissingNoThrough = z3;
        this.mMissingIsPrivateRoad = z4;
        this.mMissingDeliveryAccessRestricted = z5;
        this.mMissingNoCommercial = z6;
        this.mRestrictedPedestrianCrossingCurrentSegment = z7;
        this.mRestrictedVehicleCrossingCurrentSegment = z8;
        this.mDayOfWeek = dayOfWeek;
        this.mRoadClassCurrentSegment = i3;
        this.mRoadClassNextSegment = i4;
        this.mTransporterType = pathDeviationPredictionTransporterType;
        this.mCurrentSegmentRsmId = j2;
    }

    public double getCountPossibleOutbounds() {
        return this.mCountPossibleOutbounds;
    }

    public double getCountRoutePackages() {
        return this.mCountRoutePackages;
    }

    public double getCountRouteStops() {
        return this.mCountRouteStops;
    }

    public double getCountShapeTurns() {
        return this.mCountShapeTurns;
    }

    public double getCurrentDistanceToDestination() {
        return this.mCurrentDistanceToDestination;
    }

    public double getCurrentPathDistance() {
        return this.mCurrentPathDistance;
    }

    public double getCurrentPathTime() {
        return this.mCurrentPathTime;
    }

    public long getCurrentSegmentRsmId() {
        return this.mCurrentSegmentRsmId;
    }

    public double getCurrentSpeed() {
        return this.mCurrentSpeed;
    }

    public DayOfWeek getDayOfWeek() {
        return this.mDayOfWeek;
    }

    public double getDivergenceCount() {
        return this.mDivergenceCount;
    }

    public int getHourOfDay() {
        return this.mHourOfDay;
    }

    public boolean getMissingDeliveryAccessRestricted() {
        return this.mMissingDeliveryAccessRestricted;
    }

    public boolean getMissingIsPrivateRoad() {
        return this.mMissingIsPrivateRoad;
    }

    public boolean getMissingLanesCount() {
        return this.mMissingLanesCount;
    }

    public boolean getMissingNoCommercial() {
        return this.mMissingNoCommercial;
    }

    public boolean getMissingNoThrough() {
        return this.mMissingNoThrough;
    }

    public double getPathTurnAngle() {
        return this.mPathTurnAngle;
    }

    public boolean getRestrictedPedestrianCrossingCurrentSegment() {
        return this.mRestrictedPedestrianCrossingCurrentSegment;
    }

    public boolean getRestrictedVehicleCrossingCurrentSegment() {
        return this.mRestrictedVehicleCrossingCurrentSegment;
    }

    public int getRoadClassCurrentSegment() {
        return this.mRoadClassCurrentSegment;
    }

    public int getRoadClassNextSegment() {
        return this.mRoadClassNextSegment;
    }

    public double getSpeedLimitCurrentSegment() {
        return this.mSpeedLimitCurrentSegment;
    }

    public double getSpeedLimitNextSegment() {
        return this.mSpeedLimitNextSegment;
    }

    public double getTotalPathDistance() {
        return this.mTotalPathDistance;
    }

    public double getTotalPathTime() {
        return this.mTotalPathTime;
    }

    public PathDeviationPredictionTransporterType getTransporterType() {
        return this.mTransporterType;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PathDeviationPredictionSequenceInput{mCurrentPathDistance=");
        sb.append(this.mCurrentPathDistance);
        sb.append(",mCurrentPathTime=");
        sb.append(this.mCurrentPathTime);
        sb.append(",mCurrentDistanceToDestination=");
        sb.append(this.mCurrentDistanceToDestination);
        sb.append(",mDivergenceCount=");
        sb.append(this.mDivergenceCount);
        sb.append(",mSpeedLimitCurrentSegment=");
        sb.append(this.mSpeedLimitCurrentSegment);
        sb.append(",mCountPossibleOutbounds=");
        sb.append(this.mCountPossibleOutbounds);
        sb.append(",mTotalPathDistance=");
        sb.append(this.mTotalPathDistance);
        sb.append(",mTotalPathTime=");
        sb.append(this.mTotalPathTime);
        sb.append(",mCountShapeTurns=");
        sb.append(this.mCountShapeTurns);
        sb.append(",mCurrentSpeed=");
        sb.append(this.mCurrentSpeed);
        sb.append(",mPathTurnAngle=");
        sb.append(this.mPathTurnAngle);
        sb.append(",mSpeedLimitNextSegment=");
        sb.append(this.mSpeedLimitNextSegment);
        sb.append(",mHourOfDay=");
        sb.append(this.mHourOfDay);
        sb.append(",mCountRoutePackages=");
        sb.append(this.mCountRoutePackages);
        sb.append(",mCountRouteStops=");
        sb.append(this.mCountRouteStops);
        sb.append(",mMissingLanesCount=");
        sb.append(this.mMissingLanesCount);
        sb.append(",mMissingNoThrough=");
        sb.append(this.mMissingNoThrough);
        sb.append(",mMissingIsPrivateRoad=");
        sb.append(this.mMissingIsPrivateRoad);
        sb.append(",mMissingDeliveryAccessRestricted=");
        sb.append(this.mMissingDeliveryAccessRestricted);
        sb.append(",mMissingNoCommercial=");
        sb.append(this.mMissingNoCommercial);
        sb.append(",mRestrictedPedestrianCrossingCurrentSegment=");
        sb.append(this.mRestrictedPedestrianCrossingCurrentSegment);
        sb.append(",mRestrictedVehicleCrossingCurrentSegment=");
        sb.append(this.mRestrictedVehicleCrossingCurrentSegment);
        sb.append(",mDayOfWeek=");
        sb.append(this.mDayOfWeek);
        sb.append(",mRoadClassCurrentSegment=");
        sb.append(this.mRoadClassCurrentSegment);
        sb.append(",mRoadClassNextSegment=");
        sb.append(this.mRoadClassNextSegment);
        sb.append(",mTransporterType=");
        sb.append(this.mTransporterType);
        sb.append(",mCurrentSegmentRsmId=");
        return PendingValue$$ExternalSyntheticOutline0.m(this.mCurrentSegmentRsmId, VectorFormat.DEFAULT_SUFFIX, sb);
    }
}
