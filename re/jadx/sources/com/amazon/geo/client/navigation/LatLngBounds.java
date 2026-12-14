package com.amazon.geo.client.navigation;

import com.amazon.rabbit.android.error.ErrorCode;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class LatLngBounds {
    final Coordinate mNorthEast;
    final Coordinate mSouthWest;

    public LatLngBounds(Coordinate coordinate, Coordinate coordinate2) {
        this.mNorthEast = coordinate;
        this.mSouthWest = coordinate2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        return this.mNorthEast.equals(latLngBounds.mNorthEast) && this.mSouthWest.equals(latLngBounds.mSouthWest);
    }

    public Coordinate getNorthEast() {
        return this.mNorthEast;
    }

    public Coordinate getSouthWest() {
        return this.mSouthWest;
    }

    public int hashCode() {
        return this.mSouthWest.hashCode() + ((this.mNorthEast.hashCode() + ErrorCode.SYNC_EES) * 31);
    }

    public String toString() {
        return "LatLngBounds{mNorthEast=" + this.mNorthEast + ",mSouthWest=" + this.mSouthWest + VectorFormat.DEFAULT_SUFFIX;
    }
}
