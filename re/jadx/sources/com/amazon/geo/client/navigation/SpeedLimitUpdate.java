package com.amazon.geo.client.navigation;

import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class SpeedLimitUpdate {
    final LocationConfidenceLevel mConfidenceLevel;
    final String mDatasetId;
    final long mFromSegmentIdx;
    final GPSLocation mLocation;
    final Long mMaxSpeedKph;
    final Long mMaxSpeedMph;
    final Long mMaxSpeedMps;
    final Long mPostedMaxSpeedKph;
    final Long mPostedMaxSpeedMph;
    final Long mPostedMaxSpeedMps;
    final Long mSegmentId;
    final ArrayList<Coordinate> mSegmentShape;
    final Long mSegmentTransitClass;
    final long mToSegmentIdx;

    public SpeedLimitUpdate(long j2, long j3, Long l2, Long l3, Long l4, Long l5, Long l6, ArrayList<Coordinate> arrayList, String str, GPSLocation gPSLocation, Long l7, Long l8, Long l9, LocationConfidenceLevel locationConfidenceLevel) {
        this.mFromSegmentIdx = j2;
        this.mToSegmentIdx = j3;
        this.mMaxSpeedKph = l2;
        this.mMaxSpeedMph = l3;
        this.mMaxSpeedMps = l4;
        this.mSegmentTransitClass = l5;
        this.mSegmentId = l6;
        this.mSegmentShape = arrayList;
        this.mDatasetId = str;
        this.mLocation = gPSLocation;
        this.mPostedMaxSpeedKph = l7;
        this.mPostedMaxSpeedMph = l8;
        this.mPostedMaxSpeedMps = l9;
        this.mConfidenceLevel = locationConfidenceLevel;
    }

    public LocationConfidenceLevel getConfidenceLevel() {
        return this.mConfidenceLevel;
    }

    public String getDatasetId() {
        return this.mDatasetId;
    }

    public long getFromSegmentIdx() {
        return this.mFromSegmentIdx;
    }

    public GPSLocation getLocation() {
        return this.mLocation;
    }

    public Long getMaxSpeedKph() {
        return this.mMaxSpeedKph;
    }

    public Long getMaxSpeedMph() {
        return this.mMaxSpeedMph;
    }

    public Long getMaxSpeedMps() {
        return this.mMaxSpeedMps;
    }

    public Long getPostedMaxSpeedKph() {
        return this.mPostedMaxSpeedKph;
    }

    public Long getPostedMaxSpeedMph() {
        return this.mPostedMaxSpeedMph;
    }

    public Long getPostedMaxSpeedMps() {
        return this.mPostedMaxSpeedMps;
    }

    public Long getSegmentId() {
        return this.mSegmentId;
    }

    public ArrayList<Coordinate> getSegmentShape() {
        return this.mSegmentShape;
    }

    public Long getSegmentTransitClass() {
        return this.mSegmentTransitClass;
    }

    public long getToSegmentIdx() {
        return this.mToSegmentIdx;
    }

    public String toString() {
        return "SpeedLimitUpdate{mFromSegmentIdx=" + this.mFromSegmentIdx + ",mToSegmentIdx=" + this.mToSegmentIdx + ",mMaxSpeedKph=" + this.mMaxSpeedKph + ",mMaxSpeedMph=" + this.mMaxSpeedMph + ",mMaxSpeedMps=" + this.mMaxSpeedMps + ",mSegmentTransitClass=" + this.mSegmentTransitClass + ",mSegmentId=" + this.mSegmentId + ",mSegmentShape=" + this.mSegmentShape + ",mDatasetId=" + this.mDatasetId + ",mLocation=" + this.mLocation + ",mPostedMaxSpeedKph=" + this.mPostedMaxSpeedKph + ",mPostedMaxSpeedMph=" + this.mPostedMaxSpeedMph + ",mPostedMaxSpeedMps=" + this.mPostedMaxSpeedMps + ",mConfidenceLevel=" + this.mConfidenceLevel + VectorFormat.DEFAULT_SUFFIX;
    }
}
