package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ScheduleUpdate {
    final String mApiSource;
    final long mCurrentSegmentIndex;
    final Boolean mIsUsingProvidedOriginSegment;
    final Maneuver mManeuver;
    final double mManeuverRemainingDistance;
    final double mManeuverRemainingTime;
    final double mTripRemainingDistance;
    final double mTripRemainingTime;

    public ScheduleUpdate(double d2, double d3, double d4, double d5, Maneuver maneuver, long j2, Boolean bool, String str) {
        this.mTripRemainingTime = d2;
        this.mTripRemainingDistance = d3;
        this.mManeuverRemainingTime = d4;
        this.mManeuverRemainingDistance = d5;
        this.mManeuver = maneuver;
        this.mCurrentSegmentIndex = j2;
        this.mIsUsingProvidedOriginSegment = bool;
        this.mApiSource = str;
    }

    public String getApiSource() {
        return this.mApiSource;
    }

    public long getCurrentSegmentIndex() {
        return this.mCurrentSegmentIndex;
    }

    public Boolean getIsUsingProvidedOriginSegment() {
        return this.mIsUsingProvidedOriginSegment;
    }

    public Maneuver getManeuver() {
        return this.mManeuver;
    }

    public double getManeuverRemainingDistance() {
        return this.mManeuverRemainingDistance;
    }

    public double getManeuverRemainingTime() {
        return this.mManeuverRemainingTime;
    }

    public double getTripRemainingDistance() {
        return this.mTripRemainingDistance;
    }

    public double getTripRemainingTime() {
        return this.mTripRemainingTime;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ScheduleUpdate{mTripRemainingTime=");
        sb.append(this.mTripRemainingTime);
        sb.append(",mTripRemainingDistance=");
        sb.append(this.mTripRemainingDistance);
        sb.append(",mManeuverRemainingTime=");
        sb.append(this.mManeuverRemainingTime);
        sb.append(",mManeuverRemainingDistance=");
        sb.append(this.mManeuverRemainingDistance);
        sb.append(",mManeuver=");
        sb.append(this.mManeuver);
        sb.append(",mCurrentSegmentIndex=");
        sb.append(this.mCurrentSegmentIndex);
        sb.append(",mIsUsingProvidedOriginSegment=");
        sb.append(this.mIsUsingProvidedOriginSegment);
        sb.append(",mApiSource=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mApiSource, VectorFormat.DEFAULT_SUFFIX);
    }
}
