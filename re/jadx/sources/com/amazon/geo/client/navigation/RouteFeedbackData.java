package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class RouteFeedbackData {
    final String mAddress;
    final String mAddressId;
    final double mLatitude;
    final double mLongitude;
    final String mRequestId;
    final String mRouteId;
    final String mSubRouteId;
    final long mTimestamp;

    public RouteFeedbackData(long j2, String str, String str2, String str3, double d2, double d3, String str4, String str5) {
        this.mTimestamp = j2;
        this.mRouteId = str;
        this.mSubRouteId = str2;
        this.mRequestId = str3;
        this.mLatitude = d2;
        this.mLongitude = d3;
        this.mAddress = str4;
        this.mAddressId = str5;
    }

    public String getAddress() {
        return this.mAddress;
    }

    public String getAddressId() {
        return this.mAddressId;
    }

    public double getLatitude() {
        return this.mLatitude;
    }

    public double getLongitude() {
        return this.mLongitude;
    }

    public String getRequestId() {
        return this.mRequestId;
    }

    public String getRouteId() {
        return this.mRouteId;
    }

    public String getSubRouteId() {
        return this.mSubRouteId;
    }

    public long getTimestamp() {
        return this.mTimestamp;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RouteFeedbackData{mTimestamp=");
        sb.append(this.mTimestamp);
        sb.append(",mRouteId=");
        sb.append(this.mRouteId);
        sb.append(",mSubRouteId=");
        sb.append(this.mSubRouteId);
        sb.append(",mRequestId=");
        sb.append(this.mRequestId);
        sb.append(",mLatitude=");
        sb.append(this.mLatitude);
        sb.append(",mLongitude=");
        sb.append(this.mLongitude);
        sb.append(",mAddress=");
        sb.append(this.mAddress);
        sb.append(",mAddressId=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mAddressId, VectorFormat.DEFAULT_SUFFIX);
    }
}
