package com.amazon.geo.client.navigation;

import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class TraceLocation {
    final TraceLocationCoraltype mCoralType;
    final InstantLocation mLocation;
    final ArrayList<InstantLocation> mLocationTrace;
    final TraceLocationType mType;

    public TraceLocation(InstantLocation instantLocation, ArrayList<InstantLocation> arrayList, TraceLocationType traceLocationType, TraceLocationCoraltype traceLocationCoraltype) {
        this.mLocation = instantLocation;
        this.mLocationTrace = arrayList;
        this.mType = traceLocationType;
        this.mCoralType = traceLocationCoraltype;
    }

    public TraceLocationCoraltype getCoralType() {
        return this.mCoralType;
    }

    public InstantLocation getLocation() {
        return this.mLocation;
    }

    public ArrayList<InstantLocation> getLocationTrace() {
        return this.mLocationTrace;
    }

    public TraceLocationType getType() {
        return this.mType;
    }

    public String toString() {
        return "TraceLocation{mLocation=" + this.mLocation + ",mLocationTrace=" + this.mLocationTrace + ",mType=" + this.mType + ",mCoralType=" + this.mCoralType + VectorFormat.DEFAULT_SUFFIX;
    }
}
