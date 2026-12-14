package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Date;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class EstimationMetrics {
    final Date mEndTime;
    final Float mEstimatedCourse;
    final float mEstimatedDistance;
    final ArrayList<GPSLocation> mGpsLocationsUsed;
    final int mSampleCount;
    final Date mStartTime;

    public EstimationMetrics(Float f2, Date date, Date date2, float f3, int i2, ArrayList<GPSLocation> arrayList) {
        this.mEstimatedCourse = f2;
        this.mStartTime = date;
        this.mEndTime = date2;
        this.mEstimatedDistance = f3;
        this.mSampleCount = i2;
        this.mGpsLocationsUsed = arrayList;
    }

    public Date getEndTime() {
        return this.mEndTime;
    }

    public Float getEstimatedCourse() {
        return this.mEstimatedCourse;
    }

    public float getEstimatedDistance() {
        return this.mEstimatedDistance;
    }

    public ArrayList<GPSLocation> getGpsLocationsUsed() {
        return this.mGpsLocationsUsed;
    }

    public int getSampleCount() {
        return this.mSampleCount;
    }

    public Date getStartTime() {
        return this.mStartTime;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("EstimationMetrics{mEstimatedCourse=");
        sb.append(this.mEstimatedCourse);
        sb.append(",mStartTime=");
        sb.append(this.mStartTime);
        sb.append(",mEndTime=");
        sb.append(this.mEndTime);
        sb.append(",mEstimatedDistance=");
        sb.append(this.mEstimatedDistance);
        sb.append(",mSampleCount=");
        sb.append(this.mSampleCount);
        sb.append(",mGpsLocationsUsed=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mGpsLocationsUsed, VectorFormat.DEFAULT_SUFFIX);
    }
}
