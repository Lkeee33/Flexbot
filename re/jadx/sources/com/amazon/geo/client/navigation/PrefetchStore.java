package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class PrefetchStore {
    final GPSLocation mCurrentLocation;
    final double mCurrentSpeed;
    final int mRecentDistancesFromRouteSize;
    final RouteRequest mRouteRequest;
    final ArrayList<GPSLocation> mTrace;

    public PrefetchStore(RouteRequest routeRequest, int i2, double d2, GPSLocation gPSLocation, ArrayList<GPSLocation> arrayList) {
        this.mRouteRequest = routeRequest;
        this.mRecentDistancesFromRouteSize = i2;
        this.mCurrentSpeed = d2;
        this.mCurrentLocation = gPSLocation;
        this.mTrace = arrayList;
    }

    public GPSLocation getCurrentLocation() {
        return this.mCurrentLocation;
    }

    public double getCurrentSpeed() {
        return this.mCurrentSpeed;
    }

    public int getRecentDistancesFromRouteSize() {
        return this.mRecentDistancesFromRouteSize;
    }

    public RouteRequest getRouteRequest() {
        return this.mRouteRequest;
    }

    public ArrayList<GPSLocation> getTrace() {
        return this.mTrace;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PrefetchStore{mRouteRequest=");
        sb.append(this.mRouteRequest);
        sb.append(",mRecentDistancesFromRouteSize=");
        sb.append(this.mRecentDistancesFromRouteSize);
        sb.append(",mCurrentSpeed=");
        sb.append(this.mCurrentSpeed);
        sb.append(",mCurrentLocation=");
        sb.append(this.mCurrentLocation);
        sb.append(",mTrace=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mTrace, VectorFormat.DEFAULT_SUFFIX);
    }
}
