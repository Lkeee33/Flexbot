package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class SafetyCue {
    final ArrayList<ArrayList<Double>> mCoordinates;
    final String mDisplayText;
    final SafetyCueClassification mSafetyCueClassification;
    final long mSegmentId;
    final SafetyCueSubType mSubType;
    final Double mThreshold;
    final SafetyCueType mType;

    public SafetyCue(ArrayList<ArrayList<Double>> arrayList, SafetyCueClassification safetyCueClassification, SafetyCueType safetyCueType, SafetyCueSubType safetyCueSubType, long j2, Double d2, String str) {
        this.mCoordinates = arrayList;
        this.mSafetyCueClassification = safetyCueClassification;
        this.mType = safetyCueType;
        this.mSubType = safetyCueSubType;
        this.mSegmentId = j2;
        this.mThreshold = d2;
        this.mDisplayText = str;
    }

    public ArrayList<ArrayList<Double>> getCoordinates() {
        return this.mCoordinates;
    }

    public String getDisplayText() {
        return this.mDisplayText;
    }

    public SafetyCueClassification getSafetyCueClassification() {
        return this.mSafetyCueClassification;
    }

    public long getSegmentId() {
        return this.mSegmentId;
    }

    public SafetyCueSubType getSubType() {
        return this.mSubType;
    }

    public Double getThreshold() {
        return this.mThreshold;
    }

    public SafetyCueType getType() {
        return this.mType;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SafetyCue{mCoordinates=");
        sb.append(this.mCoordinates);
        sb.append(",mSafetyCueClassification=");
        sb.append(this.mSafetyCueClassification);
        sb.append(",mType=");
        sb.append(this.mType);
        sb.append(",mSubType=");
        sb.append(this.mSubType);
        sb.append(",mSegmentId=");
        sb.append(this.mSegmentId);
        sb.append(",mThreshold=");
        sb.append(this.mThreshold);
        sb.append(",mDisplayText=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mDisplayText, VectorFormat.DEFAULT_SUFFIX);
    }
}
