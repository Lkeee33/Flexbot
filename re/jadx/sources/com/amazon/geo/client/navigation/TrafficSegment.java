package com.amazon.geo.client.navigation;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class TrafficSegment {
    final double mDistance;
    final int mEndLineIndex;
    final long mSegmentId;
    final long mSegmentTransitClass;
    final int mStartLineIndex;
    final double mTimeNoTraffic;
    final double mTimeTraffic;
    final TrafficSeverity mTraffic;

    public TrafficSegment(long j2, int i2, int i3, TrafficSeverity trafficSeverity, double d2, double d3, double d4, long j3) {
        this.mSegmentId = j2;
        this.mStartLineIndex = i2;
        this.mEndLineIndex = i3;
        this.mTraffic = trafficSeverity;
        this.mTimeTraffic = d2;
        this.mTimeNoTraffic = d3;
        this.mDistance = d4;
        this.mSegmentTransitClass = j3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TrafficSegment)) {
            return false;
        }
        TrafficSegment trafficSegment = (TrafficSegment) obj;
        return this.mSegmentId == trafficSegment.mSegmentId && this.mStartLineIndex == trafficSegment.mStartLineIndex && this.mEndLineIndex == trafficSegment.mEndLineIndex && this.mTraffic == trafficSegment.mTraffic && this.mTimeTraffic == trafficSegment.mTimeTraffic && this.mTimeNoTraffic == trafficSegment.mTimeNoTraffic && this.mDistance == trafficSegment.mDistance && this.mSegmentTransitClass == trafficSegment.mSegmentTransitClass;
    }

    public double getDistance() {
        return this.mDistance;
    }

    public int getEndLineIndex() {
        return this.mEndLineIndex;
    }

    public long getSegmentId() {
        return this.mSegmentId;
    }

    public long getSegmentTransitClass() {
        return this.mSegmentTransitClass;
    }

    public int getStartLineIndex() {
        return this.mStartLineIndex;
    }

    public double getTimeNoTraffic() {
        return this.mTimeNoTraffic;
    }

    public double getTimeTraffic() {
        return this.mTimeTraffic;
    }

    public TrafficSeverity getTraffic() {
        return this.mTraffic;
    }

    public int hashCode() {
        long j2 = this.mSegmentId;
        int iHashCode = (((((((this.mTraffic.hashCode() + ((((((ErrorCode.SYNC_EES + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.mStartLineIndex) * 31) + this.mEndLineIndex) * 31)) * 31) + ((int) (Double.doubleToLongBits(this.mTimeTraffic) ^ (Double.doubleToLongBits(this.mTimeTraffic) >>> 32)))) * 31) + ((int) (Double.doubleToLongBits(this.mTimeNoTraffic) ^ (Double.doubleToLongBits(this.mTimeNoTraffic) >>> 32)))) * 31) + ((int) (Double.doubleToLongBits(this.mDistance) ^ (Double.doubleToLongBits(this.mDistance) >>> 32)))) * 31;
        long j3 = this.mSegmentTransitClass;
        return iHashCode + ((int) ((j3 >>> 32) ^ j3));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TrafficSegment{mSegmentId=");
        sb.append(this.mSegmentId);
        sb.append(",mStartLineIndex=");
        sb.append(this.mStartLineIndex);
        sb.append(",mEndLineIndex=");
        sb.append(this.mEndLineIndex);
        sb.append(",mTraffic=");
        sb.append(this.mTraffic);
        sb.append(",mTimeTraffic=");
        sb.append(this.mTimeTraffic);
        sb.append(",mTimeNoTraffic=");
        sb.append(this.mTimeNoTraffic);
        sb.append(",mDistance=");
        sb.append(this.mDistance);
        sb.append(",mSegmentTransitClass=");
        return PendingValue$$ExternalSyntheticOutline0.m(this.mSegmentTransitClass, VectorFormat.DEFAULT_SUFFIX, sb);
    }
}
