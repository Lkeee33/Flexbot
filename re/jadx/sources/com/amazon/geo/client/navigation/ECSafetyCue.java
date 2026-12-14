package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ECSafetyCue {
    final String mArbitraryType;
    final ECSafetyCueClassification mClassification;
    final ArrayList<Coordinate> mCoordinates;
    final String mDisplayText;
    final long mSegmentId;
    final ECSafetyCueSubType mSubType;
    final Double mThreshold;
    final ECSafetyCueType mType;

    public ECSafetyCue(ArrayList<Coordinate> arrayList, ECSafetyCueType eCSafetyCueType, ECSafetyCueSubType eCSafetyCueSubType, ECSafetyCueClassification eCSafetyCueClassification, long j2, Double d2, String str, String str2) {
        this.mCoordinates = arrayList;
        this.mType = eCSafetyCueType;
        this.mSubType = eCSafetyCueSubType;
        this.mClassification = eCSafetyCueClassification;
        this.mSegmentId = j2;
        this.mThreshold = d2;
        this.mArbitraryType = str;
        this.mDisplayText = str2;
    }

    public String getArbitraryType() {
        return this.mArbitraryType;
    }

    public ECSafetyCueClassification getClassification() {
        return this.mClassification;
    }

    public ArrayList<Coordinate> getCoordinates() {
        return this.mCoordinates;
    }

    public String getDisplayText() {
        return this.mDisplayText;
    }

    public long getSegmentId() {
        return this.mSegmentId;
    }

    public ECSafetyCueSubType getSubType() {
        return this.mSubType;
    }

    public Double getThreshold() {
        return this.mThreshold;
    }

    public ECSafetyCueType getType() {
        return this.mType;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ECSafetyCue{mCoordinates=");
        sb.append(this.mCoordinates);
        sb.append(",mType=");
        sb.append(this.mType);
        sb.append(",mSubType=");
        sb.append(this.mSubType);
        sb.append(",mClassification=");
        sb.append(this.mClassification);
        sb.append(",mSegmentId=");
        sb.append(this.mSegmentId);
        sb.append(",mThreshold=");
        sb.append(this.mThreshold);
        sb.append(",mArbitraryType=");
        sb.append(this.mArbitraryType);
        sb.append(",mDisplayText=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mDisplayText, VectorFormat.DEFAULT_SUFFIX);
    }
}
