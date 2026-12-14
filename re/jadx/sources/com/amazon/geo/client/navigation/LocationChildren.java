package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class LocationChildren {
    final InstantLocation mInstantLocation;
    final NetworkLocation mNetworkLocation;
    final StaticLocation mStaticLocation;
    final StopLocations mStopLocations;
    final TraceLocation mTraceLocation;

    public LocationChildren(InstantLocation instantLocation, NetworkLocation networkLocation, StaticLocation staticLocation, TraceLocation traceLocation, StopLocations stopLocations) {
        this.mInstantLocation = instantLocation;
        this.mNetworkLocation = networkLocation;
        this.mStaticLocation = staticLocation;
        this.mTraceLocation = traceLocation;
        this.mStopLocations = stopLocations;
    }

    public InstantLocation getInstantLocation() {
        return this.mInstantLocation;
    }

    public NetworkLocation getNetworkLocation() {
        return this.mNetworkLocation;
    }

    public StaticLocation getStaticLocation() {
        return this.mStaticLocation;
    }

    public StopLocations getStopLocations() {
        return this.mStopLocations;
    }

    public TraceLocation getTraceLocation() {
        return this.mTraceLocation;
    }

    public String toString() {
        return "LocationChildren{mInstantLocation=" + this.mInstantLocation + ",mNetworkLocation=" + this.mNetworkLocation + ",mStaticLocation=" + this.mStaticLocation + ",mTraceLocation=" + this.mTraceLocation + ",mStopLocations=" + this.mStopLocations + VectorFormat.DEFAULT_SUFFIX;
    }
}
