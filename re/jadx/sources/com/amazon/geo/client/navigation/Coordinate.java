package com.amazon.geo.client.navigation;

import com.amazon.rabbit.android.error.ErrorCode;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class Coordinate {
    final double mLatitude;
    final double mLongitude;

    public Coordinate(double d2, double d3) {
        this.mLongitude = d2;
        this.mLatitude = d3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Coordinate)) {
            return false;
        }
        Coordinate coordinate = (Coordinate) obj;
        return this.mLongitude == coordinate.mLongitude && this.mLatitude == coordinate.mLatitude;
    }

    public double getLatitude() {
        return this.mLatitude;
    }

    public double getLongitude() {
        return this.mLongitude;
    }

    public int hashCode() {
        return ((ErrorCode.SYNC_EES + ((int) (Double.doubleToLongBits(this.mLongitude) ^ (Double.doubleToLongBits(this.mLongitude) >>> 32)))) * 31) + ((int) (Double.doubleToLongBits(this.mLatitude) ^ (Double.doubleToLongBits(this.mLatitude) >>> 32)));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Coordinate{mLongitude=");
        sb.append(this.mLongitude);
        sb.append(",mLatitude=");
        return zzbe$$ExternalSyntheticOutline0.m(sb, this.mLatitude, VectorFormat.DEFAULT_SUFFIX);
    }
}
