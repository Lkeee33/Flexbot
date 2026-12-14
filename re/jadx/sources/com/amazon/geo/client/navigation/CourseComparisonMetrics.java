package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import java.util.Date;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class CourseComparisonMetrics {
    final Float mActualCourse;
    final float mActualDistance;
    final String mActualGpsLocationsUsed;
    final Float mAdvisedCourse;
    final float mAdvisedDistance;
    final long mDuration;
    final Date mEndTime;
    final String mMapVersion;
    final int mSampleCount;
    final Date mStartTime;
    final String mTraversedRsmSegmentShapes;
    final String mTraversedRsmSegmentsOnPath;

    public CourseComparisonMetrics(Date date, Date date2, long j2, Float f2, float f3, Float f4, float f5, int i2, String str, String str2, String str3, String str4) {
        this.mStartTime = date;
        this.mEndTime = date2;
        this.mDuration = j2;
        this.mActualCourse = f2;
        this.mActualDistance = f3;
        this.mAdvisedCourse = f4;
        this.mAdvisedDistance = f5;
        this.mSampleCount = i2;
        this.mActualGpsLocationsUsed = str;
        this.mTraversedRsmSegmentsOnPath = str2;
        this.mTraversedRsmSegmentShapes = str3;
        this.mMapVersion = str4;
    }

    public Float getActualCourse() {
        return this.mActualCourse;
    }

    public float getActualDistance() {
        return this.mActualDistance;
    }

    public String getActualGpsLocationsUsed() {
        return this.mActualGpsLocationsUsed;
    }

    public Float getAdvisedCourse() {
        return this.mAdvisedCourse;
    }

    public float getAdvisedDistance() {
        return this.mAdvisedDistance;
    }

    public long getDuration() {
        return this.mDuration;
    }

    public Date getEndTime() {
        return this.mEndTime;
    }

    public String getMapVersion() {
        return this.mMapVersion;
    }

    public int getSampleCount() {
        return this.mSampleCount;
    }

    public Date getStartTime() {
        return this.mStartTime;
    }

    public String getTraversedRsmSegmentShapes() {
        return this.mTraversedRsmSegmentShapes;
    }

    public String getTraversedRsmSegmentsOnPath() {
        return this.mTraversedRsmSegmentsOnPath;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CourseComparisonMetrics{mStartTime=");
        sb.append(this.mStartTime);
        sb.append(",mEndTime=");
        sb.append(this.mEndTime);
        sb.append(",mDuration=");
        sb.append(this.mDuration);
        sb.append(",mActualCourse=");
        sb.append(this.mActualCourse);
        sb.append(",mActualDistance=");
        sb.append(this.mActualDistance);
        sb.append(",mAdvisedCourse=");
        sb.append(this.mAdvisedCourse);
        sb.append(",mAdvisedDistance=");
        sb.append(this.mAdvisedDistance);
        sb.append(",mSampleCount=");
        sb.append(this.mSampleCount);
        sb.append(",mActualGpsLocationsUsed=");
        sb.append(this.mActualGpsLocationsUsed);
        sb.append(",mTraversedRsmSegmentsOnPath=");
        sb.append(this.mTraversedRsmSegmentsOnPath);
        sb.append(",mTraversedRsmSegmentShapes=");
        sb.append(this.mTraversedRsmSegmentShapes);
        sb.append(",mMapVersion=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mMapVersion, VectorFormat.DEFAULT_SUFFIX);
    }
}
