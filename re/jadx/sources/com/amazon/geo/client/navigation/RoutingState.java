package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class RoutingState {
    public static final String DEFAULTID = "unset";
    public static final String PENDINGRESPONSEID = "pending-response";
    final String mAddressId;
    final String mApiSource;
    final Long mCurrentSegmentId;
    final Boolean mIsUsingProvidedOriginSegment;
    final String mRequestId;
    final String mResponseId;
    final String mTripId;
    final String mWayfindingMode;

    public RoutingState(String str, String str2, String str3, Long l2, Boolean bool, String str4, String str5, String str6) {
        this.mTripId = str;
        this.mRequestId = str2;
        this.mResponseId = str3;
        this.mCurrentSegmentId = l2;
        this.mIsUsingProvidedOriginSegment = bool;
        this.mApiSource = str4;
        this.mWayfindingMode = str5;
        this.mAddressId = str6;
    }

    public String getAddressId() {
        return this.mAddressId;
    }

    public String getApiSource() {
        return this.mApiSource;
    }

    public Long getCurrentSegmentId() {
        return this.mCurrentSegmentId;
    }

    public Boolean getIsUsingProvidedOriginSegment() {
        return this.mIsUsingProvidedOriginSegment;
    }

    public String getRequestId() {
        return this.mRequestId;
    }

    public String getResponseId() {
        return this.mResponseId;
    }

    public String getTripId() {
        return this.mTripId;
    }

    public String getWayfindingMode() {
        return this.mWayfindingMode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RoutingState{mTripId=");
        sb.append(this.mTripId);
        sb.append(",mRequestId=");
        sb.append(this.mRequestId);
        sb.append(",mResponseId=");
        sb.append(this.mResponseId);
        sb.append(",mCurrentSegmentId=");
        sb.append(this.mCurrentSegmentId);
        sb.append(",mIsUsingProvidedOriginSegment=");
        sb.append(this.mIsUsingProvidedOriginSegment);
        sb.append(",mApiSource=");
        sb.append(this.mApiSource);
        sb.append(",mWayfindingMode=");
        sb.append(this.mWayfindingMode);
        sb.append(",mAddressId=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mAddressId, VectorFormat.DEFAULT_SUFFIX);
    }
}
