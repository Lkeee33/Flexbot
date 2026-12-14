package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ElCaminoPlannedStop {
    final RouteRequestPosition mDestination;
    final ECPlannedStop mPlannedStop;

    public ElCaminoPlannedStop(ECPlannedStop eCPlannedStop, RouteRequestPosition routeRequestPosition) {
        this.mPlannedStop = eCPlannedStop;
        this.mDestination = routeRequestPosition;
    }

    public RouteRequestPosition getDestination() {
        return this.mDestination;
    }

    public ECPlannedStop getPlannedStop() {
        return this.mPlannedStop;
    }

    public String toString() {
        return "ElCaminoPlannedStop{mPlannedStop=" + this.mPlannedStop + ",mDestination=" + this.mDestination + VectorFormat.DEFAULT_SUFFIX;
    }
}
