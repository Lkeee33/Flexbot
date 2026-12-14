package com.amazon.geo.client.navigation;

import com.amazon.rabbit.android.error.ErrorCode;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class Segment {
    final double mCourse;
    final double mDistance;
    final double mDistanceFromStart;
    final Coordinate mEnd;
    final Coordinate mStart;

    public Segment(Coordinate coordinate, Coordinate coordinate2, double d2, double d3, double d4) {
        this.mStart = coordinate;
        this.mEnd = coordinate2;
        this.mCourse = d2;
        this.mDistance = d3;
        this.mDistanceFromStart = d4;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Segment)) {
            return false;
        }
        Segment segment = (Segment) obj;
        return this.mStart.equals(segment.mStart) && this.mEnd.equals(segment.mEnd) && this.mCourse == segment.mCourse && this.mDistance == segment.mDistance && this.mDistanceFromStart == segment.mDistanceFromStart;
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

    public Coordinate getEnd() {
        return this.mEnd;
    }

    public Coordinate getStart() {
        return this.mStart;
    }

    public int hashCode() {
        return ((((((this.mEnd.hashCode() + ((this.mStart.hashCode() + ErrorCode.SYNC_EES) * 31)) * 31) + ((int) (Double.doubleToLongBits(this.mCourse) ^ (Double.doubleToLongBits(this.mCourse) >>> 32)))) * 31) + ((int) (Double.doubleToLongBits(this.mDistance) ^ (Double.doubleToLongBits(this.mDistance) >>> 32)))) * 31) + ((int) (Double.doubleToLongBits(this.mDistanceFromStart) ^ (Double.doubleToLongBits(this.mDistanceFromStart) >>> 32)));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Segment{mStart=");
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
