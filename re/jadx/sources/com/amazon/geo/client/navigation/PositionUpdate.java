package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class PositionUpdate {
    final GPSLocation mLocation;
    final Maneuver mManeuver;
    final SnapType mSnapType;
    final GPSLocation mSourceLocation;

    public PositionUpdate(GPSLocation gPSLocation, GPSLocation gPSLocation2, Maneuver maneuver, SnapType snapType) {
        this.mLocation = gPSLocation;
        this.mSourceLocation = gPSLocation2;
        this.mManeuver = maneuver;
        this.mSnapType = snapType;
    }

    public GPSLocation getLocation() {
        return this.mLocation;
    }

    public Maneuver getManeuver() {
        return this.mManeuver;
    }

    public SnapType getSnapType() {
        return this.mSnapType;
    }

    public GPSLocation getSourceLocation() {
        return this.mSourceLocation;
    }

    public String toString() {
        return "PositionUpdate{mLocation=" + this.mLocation + ",mSourceLocation=" + this.mSourceLocation + ",mManeuver=" + this.mManeuver + ",mSnapType=" + this.mSnapType + VectorFormat.DEFAULT_SUFFIX;
    }
}
