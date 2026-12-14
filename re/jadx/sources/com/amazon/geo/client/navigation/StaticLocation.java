package com.amazon.geo.client.navigation;

import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class StaticLocation {
    final StaticLocationCoraltype mCoralType;
    final Double mDirection;
    final CompositeGraphLocation mPlannedParkingLocation;
    final ArrayList<Double> mPointOnRoad;
    final ArrayList<String> mScannableIds;
    final Long mServiceWindowEnd;
    final Long mServiceWindowStart;
    final ArrayList<Double> mTargetPoint;
    final StaticLocationType mType;

    public StaticLocation(Double d2, ArrayList<Double> arrayList, ArrayList<Double> arrayList2, StaticLocationType staticLocationType, StaticLocationCoraltype staticLocationCoraltype, Long l2, Long l3, ArrayList<String> arrayList3, CompositeGraphLocation compositeGraphLocation) {
        this.mDirection = d2;
        this.mPointOnRoad = arrayList;
        this.mTargetPoint = arrayList2;
        this.mType = staticLocationType;
        this.mCoralType = staticLocationCoraltype;
        this.mServiceWindowStart = l2;
        this.mServiceWindowEnd = l3;
        this.mScannableIds = arrayList3;
        this.mPlannedParkingLocation = compositeGraphLocation;
    }

    public StaticLocationCoraltype getCoralType() {
        return this.mCoralType;
    }

    public Double getDirection() {
        return this.mDirection;
    }

    public CompositeGraphLocation getPlannedParkingLocation() {
        return this.mPlannedParkingLocation;
    }

    public ArrayList<Double> getPointOnRoad() {
        return this.mPointOnRoad;
    }

    public ArrayList<String> getScannableIds() {
        return this.mScannableIds;
    }

    public Long getServiceWindowEnd() {
        return this.mServiceWindowEnd;
    }

    public Long getServiceWindowStart() {
        return this.mServiceWindowStart;
    }

    public ArrayList<Double> getTargetPoint() {
        return this.mTargetPoint;
    }

    public StaticLocationType getType() {
        return this.mType;
    }

    public String toString() {
        return "StaticLocation{mDirection=" + this.mDirection + ",mPointOnRoad=" + this.mPointOnRoad + ",mTargetPoint=" + this.mTargetPoint + ",mType=" + this.mType + ",mCoralType=" + this.mCoralType + ",mServiceWindowStart=" + this.mServiceWindowStart + ",mServiceWindowEnd=" + this.mServiceWindowEnd + ",mScannableIds=" + this.mScannableIds + ",mPlannedParkingLocation=" + this.mPlannedParkingLocation + VectorFormat.DEFAULT_SUFFIX;
    }
}
