package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class GCSResultGeocode {
    final LatLngBounds mBoundingBox;
    final GCSCalculationMethod mCalculationMethod;
    final GCSConfidence mConfidence;
    final String mExternalId;
    final Coordinate mLocation;
    final int mScope;
    final String mSource;
    final Double mTolerance;
    final GCSGeocodeType mType;

    public GCSResultGeocode(Coordinate coordinate, GCSGeocodeType gCSGeocodeType, int i2, String str, GCSConfidence gCSConfidence, GCSCalculationMethod gCSCalculationMethod, LatLngBounds latLngBounds, Double d2, String str2) {
        this.mLocation = coordinate;
        this.mType = gCSGeocodeType;
        this.mScope = i2;
        this.mSource = str;
        this.mConfidence = gCSConfidence;
        this.mCalculationMethod = gCSCalculationMethod;
        this.mBoundingBox = latLngBounds;
        this.mTolerance = d2;
        this.mExternalId = str2;
    }

    public LatLngBounds getBoundingBox() {
        return this.mBoundingBox;
    }

    public GCSCalculationMethod getCalculationMethod() {
        return this.mCalculationMethod;
    }

    public GCSConfidence getConfidence() {
        return this.mConfidence;
    }

    public String getExternalId() {
        return this.mExternalId;
    }

    public Coordinate getLocation() {
        return this.mLocation;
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

    public GCSGeocodeType getType() {
        return this.mType;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GCSResultGeocode{mLocation=");
        sb.append(this.mLocation);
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
