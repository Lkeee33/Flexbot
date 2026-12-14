package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class RerouteUpdate {
    final RerouteUpdateType mRerouteUpdateType;
    final RouteResponseUtilization mRouteResponseUtilization;
    final ApiDataSource mSource;

    public RerouteUpdate(RerouteUpdateType rerouteUpdateType, RouteResponseUtilization routeResponseUtilization, ApiDataSource apiDataSource) {
        this.mRerouteUpdateType = rerouteUpdateType;
        this.mRouteResponseUtilization = routeResponseUtilization;
        this.mSource = apiDataSource;
    }

    public RerouteUpdateType getRerouteUpdateType() {
        return this.mRerouteUpdateType;
    }

    public RouteResponseUtilization getRouteResponseUtilization() {
        return this.mRouteResponseUtilization;
    }

    public ApiDataSource getSource() {
        return this.mSource;
    }

    public String toString() {
        return "RerouteUpdate{mRerouteUpdateType=" + this.mRerouteUpdateType + ",mRouteResponseUtilization=" + this.mRouteResponseUtilization + ",mSource=" + this.mSource + VectorFormat.DEFAULT_SUFFIX;
    }
}
