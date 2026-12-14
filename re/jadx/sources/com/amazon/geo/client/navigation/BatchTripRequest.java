package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class BatchTripRequest {
    final RouteRequest mRequest;

    public BatchTripRequest(RouteRequest routeRequest) {
        this.mRequest = routeRequest;
    }

    public RouteRequest getRequest() {
        return this.mRequest;
    }

    public String toString() {
        return "BatchTripRequest{mRequest=" + this.mRequest + VectorFormat.DEFAULT_SUFFIX;
    }
}
