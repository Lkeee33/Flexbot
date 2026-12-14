package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class RoadUpdate {
    final Road mCurrentRoad;
    final Maneuver mManeuver;
    final Road mNextRoad;

    public RoadUpdate(Road road, Road road2, Maneuver maneuver) {
        this.mCurrentRoad = road;
        this.mNextRoad = road2;
        this.mManeuver = maneuver;
    }

    public Road getCurrentRoad() {
        return this.mCurrentRoad;
    }

    public Maneuver getManeuver() {
        return this.mManeuver;
    }

    public Road getNextRoad() {
        return this.mNextRoad;
    }

    public String toString() {
        return "RoadUpdate{mCurrentRoad=" + this.mCurrentRoad + ",mNextRoad=" + this.mNextRoad + ",mManeuver=" + this.mManeuver + VectorFormat.DEFAULT_SUFFIX;
    }
}
