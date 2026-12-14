package com.amazon.geo.client.navigation;

import a.D$$ExternalSyntheticOutline1;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class TripProgressInfo {
    final Float mCourse;
    final float mDistance;
    final String mMapVersion;
    final ArrayList<ArrayList<Coordinate>> mTraversedSegmentShape;
    final ArrayList<TrafficSegment> mTraversedSegments;

    public TripProgressInfo(ArrayList<TrafficSegment> arrayList, ArrayList<ArrayList<Coordinate>> arrayList2, String str, Float f2, float f3) {
        this.mTraversedSegments = arrayList;
        this.mTraversedSegmentShape = arrayList2;
        this.mMapVersion = str;
        this.mCourse = f2;
        this.mDistance = f3;
    }

    public Float getCourse() {
        return this.mCourse;
    }

    public float getDistance() {
        return this.mDistance;
    }

    public String getMapVersion() {
        return this.mMapVersion;
    }

    public ArrayList<ArrayList<Coordinate>> getTraversedSegmentShape() {
        return this.mTraversedSegmentShape;
    }

    public ArrayList<TrafficSegment> getTraversedSegments() {
        return this.mTraversedSegments;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TripProgressInfo{mTraversedSegments=");
        sb.append(this.mTraversedSegments);
        sb.append(",mTraversedSegmentShape=");
        sb.append(this.mTraversedSegmentShape);
        sb.append(",mMapVersion=");
        sb.append(this.mMapVersion);
        sb.append(",mCourse=");
        sb.append(this.mCourse);
        sb.append(",mDistance=");
        return D$$ExternalSyntheticOutline1.m(sb, VectorFormat.DEFAULT_SUFFIX, this.mDistance);
    }
}
