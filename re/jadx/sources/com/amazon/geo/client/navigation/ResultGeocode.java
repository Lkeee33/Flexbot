package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ResultGeocode {
    final ArrayList<Double> mBoundingBox;
    final CalculationMethod mCalculationMethod;
    final Confidence mConfidence;
    final String mExternalId;
    final double mLatitude;
    final double mLongitude;
    final int mScope;
    final String mSource;
    final Double mTolerance;
    final GeocodeType mType;

    public ResultGeocode(double d2, double d3, GeocodeType geocodeType, int i2, String str, Confidence confidence, CalculationMethod calculationMethod, ArrayList<Double> arrayList, Double d4, String str2) {
        this.mLatitude = d2;
        this.mLongitude = d3;
        this.mType = geocodeType;
        this.mScope = i2;
        this.mSource = str;
        this.mConfidence = confidence;
        this.mCalculationMethod = calculationMethod;
        this.mBoundingBox = arrayList;
        this.mTolerance = d4;
        this.mExternalId = str2;
    }

    public ArrayList<Double> getBoundingBox() {
        return this.mBoundingBox;
    }

    public CalculationMethod getCalculationMethod() {
        return this.mCalculationMethod;
    }

    public Confidence getConfidence() {
        return this.mConfidence;
    }

    public String getExternalId() {
        return this.mExternalId;
    }

    public double getLatitude() {
        return this.mLatitude;
    }

    public double getLongitude() {
        return this.mLongitude;
    }

    public int getScope() {
        return this.mScope;
    }

    public String getSource() {
        return this.mSource;
    }

    public Double getTolerance() {
        return this.mTolerance;
    }

    public GeocodeType getType() {
        return this.mType;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ResultGeocode{mLatitude=");
        sb.append(this.mLatitude);
        sb.append(",mLongitude=");
        sb.append(this.mLongitude);
        sb.append(",mType=");
        sb.append(this.mType);
        sb.append(",mScope=");
        sb.append(this.mScope);
        sb.append(",mSource=");
        sb.append(this.mSource);
        sb.append(",mConfidence=");
        sb.append(this.mConfidence);
        sb.append(",mCalculationMethod=");
        sb.append(this.mCalculationMethod);
        sb.append(",mBoundingBox=");
        sb.append(this.mBoundingBox);
        sb.append(",mTolerance=");
        sb.append(this.mTolerance);
        sb.append(",mExternalId=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mExternalId, VectorFormat.DEFAULT_SUFFIX);
    }
}
