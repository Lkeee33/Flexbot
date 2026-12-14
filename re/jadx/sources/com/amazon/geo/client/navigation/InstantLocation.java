package com.amazon.geo.client.navigation;

import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class InstantLocation {
    final Double mAccuracy;
    final InstantLocationCoraltype mCoralType;
    final Double mHeading;
    final ArrayList<Double> mPoint;
    final Double mSpeed;
    final long mTimestamp;
    final InstantLocationType mType;

    public InstantLocation(long j2, Double d2, Double d3, ArrayList<Double> arrayList, Double d4, InstantLocationType instantLocationType, InstantLocationCoraltype instantLocationCoraltype) {
        this.mTimestamp = j2;
        this.mAccuracy = d2;
        this.mHeading = d3;
        this.mPoint = arrayList;
        this.mSpeed = d4;
        this.mType = instantLocationType;
        this.mCoralType = instantLocationCoraltype;
    }

    public Double getAccuracy() {
        return this.mAccuracy;
    }

    public InstantLocationCoraltype getCoralType() {
        return this.mCoralType;
    }

    public Double getHeading() {
        return this.mHeading;
    }

    public ArrayList<Double> getPoint() {
        return this.mPoint;
    }

    public Double getSpeed() {
        return this.mSpeed;
    }

    public long getTimestamp() {
        return this.mTimestamp;
    }

    public InstantLocationType getType() {
        return this.mType;
    }

    public String toString() {
        return "InstantLocation{mTimestamp=" + this.mTimestamp + ",mAccuracy=" + this.mAccuracy + ",mHeading=" + this.mHeading + ",mPoint=" + this.mPoint + ",mSpeed=" + this.mSpeed + ",mType=" + this.mType + ",mCoralType=" + this.mCoralType + VectorFormat.DEFAULT_SUFFIX;
    }
}
