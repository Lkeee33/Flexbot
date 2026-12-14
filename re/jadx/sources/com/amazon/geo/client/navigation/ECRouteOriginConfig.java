package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ECRouteOriginConfig {
    final GPSLocation mLastKnownLocationOnRoad;
    final ECRouteOriginSegments mLastKnownTraversedSegments;
    final GPSLocation mOriginLocation;
    final ECRouteOriginType mOriginType;
    final ParkingLocation mParkingLocation;
    final ECParkingLocationAsOriginFailReason mParkingLocationAsOriginFailReason;
    final boolean mUseParkingLocationAsOrigin;

    public ECRouteOriginConfig(ECRouteOriginType eCRouteOriginType, GPSLocation gPSLocation, ParkingLocation parkingLocation, boolean z2, ECParkingLocationAsOriginFailReason eCParkingLocationAsOriginFailReason, ECRouteOriginSegments eCRouteOriginSegments, GPSLocation gPSLocation2) {
        this.mOriginType = eCRouteOriginType;
        this.mOriginLocation = gPSLocation;
        this.mParkingLocation = parkingLocation;
        this.mUseParkingLocationAsOrigin = z2;
        this.mParkingLocationAsOriginFailReason = eCParkingLocationAsOriginFailReason;
        this.mLastKnownTraversedSegments = eCRouteOriginSegments;
        this.mLastKnownLocationOnRoad = gPSLocation2;
    }

    public GPSLocation getLastKnownLocationOnRoad() {
        return this.mLastKnownLocationOnRoad;
    }

    public ECRouteOriginSegments getLastKnownTraversedSegments() {
        return this.mLastKnownTraversedSegments;
    }

    public GPSLocation getOriginLocation() {
        return this.mOriginLocation;
    }

    public ECRouteOriginType getOriginType() {
        return this.mOriginType;
    }

    public ParkingLocation getParkingLocation() {
        return this.mParkingLocation;
    }

    public ECParkingLocationAsOriginFailReason getParkingLocationAsOriginFailReason() {
        return this.mParkingLocationAsOriginFailReason;
    }

    public boolean getUseParkingLocationAsOrigin() {
        return this.mUseParkingLocationAsOrigin;
    }

    public String toString() {
        return "ECRouteOriginConfig{mOriginType=" + this.mOriginType + ",mOriginLocation=" + this.mOriginLocation + ",mParkingLocation=" + this.mParkingLocation + ",mUseParkingLocationAsOrigin=" + this.mUseParkingLocationAsOrigin + ",mParkingLocationAsOriginFailReason=" + this.mParkingLocationAsOriginFailReason + ",mLastKnownTraversedSegments=" + this.mLastKnownTraversedSegments + ",mLastKnownLocationOnRoad=" + this.mLastKnownLocationOnRoad + VectorFormat.DEFAULT_SUFFIX;
    }
}
