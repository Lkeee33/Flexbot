package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class RouteRequestContext {
    final double mAngleFromSnappedSegment;
    final int mCompletedManeuverCount;
    final ManeuverType mCurrentManeuverType;
    final ApiDataSource mDataSource;
    final double mDistanceFromSnappedSegment;
    final double mDistanceOnCurrentManeuver;
    final double mDistanceSinceRouteBegan;
    final double mDistanceToDestination;
    final double mDistanceToNextManeuver;
    final ManeuverType mNextManeuverType;
    final int mRapidDeviationCount;
    final RouteRequestSubReason mReason;
    final String mRecentPointsStatus;
    final int mRemainingManeuverCount;
    final long mTimeSinceRouteBegan;

    public RouteRequestContext(RouteRequestSubReason routeRequestSubReason, ApiDataSource apiDataSource, double d2, double d3, long j2, double d4, ManeuverType maneuverType, double d5, ManeuverType maneuverType2, double d6, int i2, double d7, int i3, int i4, String str) {
        this.mReason = routeRequestSubReason;
        this.mDataSource = apiDataSource;
        this.mDistanceFromSnappedSegment = d2;
        this.mAngleFromSnappedSegment = d3;
        this.mTimeSinceRouteBegan = j2;
        this.mDistanceSinceRouteBegan = d4;
        this.mCurrentManeuverType = maneuverType;
        this.mDistanceOnCurrentManeuver = d5;
        this.mNextManeuverType = maneuverType2;
        this.mDistanceToNextManeuver = d6;
        this.mCompletedManeuverCount = i2;
        this.mDistanceToDestination = d7;
        this.mRemainingManeuverCount = i3;
        this.mRapidDeviationCount = i4;
        this.mRecentPointsStatus = str;
    }

    public double getAngleFromSnappedSegment() {
        return this.mAngleFromSnappedSegment;
    }

    public int getCompletedManeuverCount() {
        return this.mCompletedManeuverCount;
    }

    public ManeuverType getCurrentManeuverType() {
        return this.mCurrentManeuverType;
    }

    public ApiDataSource getDataSource() {
        return this.mDataSource;
    }

    public double getDistanceFromSnappedSegment() {
        return this.mDistanceFromSnappedSegment;
    }

    public double getDistanceOnCurrentManeuver() {
        return this.mDistanceOnCurrentManeuver;
    }

    public double getDistanceSinceRouteBegan() {
        return this.mDistanceSinceRouteBegan;
    }

    public double getDistanceToDestination() {
        return this.mDistanceToDestination;
    }

    public double getDistanceToNextManeuver() {
        return this.mDistanceToNextManeuver;
    }

    public ManeuverType getNextManeuverType() {
        return this.mNextManeuverType;
    }

    public int getRapidDeviationCount() {
        return this.mRapidDeviationCount;
    }

    public RouteRequestSubReason getReason() {
        return this.mReason;
    }

    public String getRecentPointsStatus() {
        return this.mRecentPointsStatus;
    }

    public int getRemainingManeuverCount() {
        return this.mRemainingManeuverCount;
    }

    public long getTimeSinceRouteBegan() {
        return this.mTimeSinceRouteBegan;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RouteRequestContext{mReason=");
        sb.append(this.mReason);
        sb.append(",mDataSource=");
        sb.append(this.mDataSource);
        sb.append(",mDistanceFromSnappedSegment=");
        sb.append(this.mDistanceFromSnappedSegment);
        sb.append(",mAngleFromSnappedSegment=");
        sb.append(this.mAngleFromSnappedSegment);
        sb.append(",mTimeSinceRouteBegan=");
        sb.append(this.mTimeSinceRouteBegan);
        sb.append(",mDistanceSinceRouteBegan=");
        sb.append(this.mDistanceSinceRouteBegan);
        sb.append(",mCurrentManeuverType=");
        sb.append(this.mCurrentManeuverType);
        sb.append(",mDistanceOnCurrentManeuver=");
        sb.append(this.mDistanceOnCurrentManeuver);
        sb.append(",mNextManeuverType=");
        sb.append(this.mNextManeuverType);
        sb.append(",mDistanceToNextManeuver=");
        sb.append(this.mDistanceToNextManeuver);
        sb.append(",mCompletedManeuverCount=");
        sb.append(this.mCompletedManeuverCount);
        sb.append(",mDistanceToDestination=");
        sb.append(this.mDistanceToDestination);
        sb.append(",mRemainingManeuverCount=");
        sb.append(this.mRemainingManeuverCount);
        sb.append(",mRapidDeviationCount=");
        sb.append(this.mRapidDeviationCount);
        sb.append(",mRecentPointsStatus=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mRecentPointsStatus, VectorFormat.DEFAULT_SUFFIX);
    }
}
