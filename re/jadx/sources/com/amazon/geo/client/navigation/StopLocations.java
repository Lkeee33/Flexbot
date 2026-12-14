package com.amazon.geo.client.navigation;

import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class StopLocations {
    final StopLocationsCoraltype mCoralType;
    final ArrayList<StaticLocation> mStops;
    final StopLocationsType mType;

    public StopLocations(ArrayList<StaticLocation> arrayList, StopLocationsType stopLocationsType, StopLocationsCoraltype stopLocationsCoraltype) {
        this.mStops = arrayList;
        this.mType = stopLocationsType;
        this.mCoralType = stopLocationsCoraltype;
    }

    public StopLocationsCoraltype getCoralType() {
        return this.mCoralType;
    }

    public ArrayList<StaticLocation> getStops() {
        return this.mStops;
    }

    public StopLocationsType getType() {
        return this.mType;
    }

    public String toString() {
        return "StopLocations{mStops=" + this.mStops + ",mType=" + this.mType + ",mCoralType=" + this.mCoralType + VectorFormat.DEFAULT_SUFFIX;
    }
}
