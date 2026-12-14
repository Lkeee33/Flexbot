package com.amazon.geo.client.navigation;

import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class RouteSegment {
    final double mCourse;
    final double mDistance;
    final double mDistanceFromStart;
    final GPSLocation mEnd;
    final GPSLocation mStart;

    public RouteSegment(GPSLocation gPSLocation, GPSLocation gPSLocation2, double d2, double d3, double d4) {
        this.mStart = gPSLocation;
        this.mEnd = gPSLocation2;
        this.mCourse = d2;
        this.mDistance = d3;
        this.mDistanceFromStart = d4;
    }

    public double getCourse() {
        return this.mCourse;
    }

    public double getDistance() {
        return this.mDistance;
    }

    public double getDistanceFromStart() {
        return this.mDistanceFromStart;
    }

    public GPSLocation getEnd() {
        return this.mEnd;
    }

    public GPSLocation getStart() {
        return this.mStart;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RouteSegment{mStart=");
        sb.append(this.mStart);
        sb.append(",mEnd=");
        sb.append(this.mEnd);
        sb.append(",mCourse=");
        sb.append(this.mCourse);
        sb.append(",mDistance=");
        sb.append(this.mDistance);
        sb.append(",mDistanceFromStart=");
        return zzbe$$ExternalSyntheticOutline0.m(sb, this.mDistanceFromStart, VectorFormat.DEFAULT_SUFFIX);
    }
}
