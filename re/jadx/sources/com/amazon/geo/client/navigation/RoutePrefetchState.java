package com.amazon.geo.client.navigation;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class RoutePrefetchState {
    final RoutePrefetchDisqualifyReason mDisqualifyReason;
    final boolean mIsRequestProcessed;
    final boolean mIsStaleResponse;
    final boolean mIsValidResponse;
    final int mRefreshCount;
    final RouteRequest mRequest;
    final RoutePrefetchRequestState mRequestState;
    final GroundControlGetRouteAndGuidanceResponse mResponse;
    final ApiDataSource mResponseSource;

    public RoutePrefetchState(RouteRequest routeRequest, RoutePrefetchRequestState routePrefetchRequestState, GroundControlGetRouteAndGuidanceResponse groundControlGetRouteAndGuidanceResponse, ApiDataSource apiDataSource, int i2, boolean z2, RoutePrefetchDisqualifyReason routePrefetchDisqualifyReason, boolean z3, boolean z4) {
        this.mRequest = routeRequest;
        this.mRequestState = routePrefetchRequestState;
        this.mResponse = groundControlGetRouteAndGuidanceResponse;
        this.mResponseSource = apiDataSource;
        this.mRefreshCount = i2;
        this.mIsValidResponse = z2;
        this.mDisqualifyReason = routePrefetchDisqualifyReason;
        this.mIsRequestProcessed = z3;
        this.mIsStaleResponse = z4;
    }

    public RoutePrefetchDisqualifyReason getDisqualifyReason() {
        return this.mDisqualifyReason;
    }

    public boolean getIsRequestProcessed() {
        return this.mIsRequestProcessed;
    }

    public boolean getIsStaleResponse() {
        return this.mIsStaleResponse;
    }

    public boolean getIsValidResponse() {
        return this.mIsValidResponse;
    }

    public int getRefreshCount() {
        return this.mRefreshCount;
    }

    public RouteRequest getRequest() {
        return this.mRequest;
    }

    public RoutePrefetchRequestState getRequestState() {
        return this.mRequestState;
    }

    public GroundControlGetRouteAndGuidanceResponse getResponse() {
        return this.mResponse;
    }

    public ApiDataSource getResponseSource() {
        return this.mResponseSource;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RoutePrefetchState{mRequest=");
        sb.append(this.mRequest);
        sb.append(",mRequestState=");
        sb.append(this.mRequestState);
        sb.append(",mResponse=");
        sb.append(this.mResponse);
        sb.append(",mResponseSource=");
        sb.append(this.mResponseSource);
        sb.append(",mRefreshCount=");
        sb.append(this.mRefreshCount);
        sb.append(",mIsValidResponse=");
        sb.append(this.mIsValidResponse);
        sb.append(",mDisqualifyReason=");
        sb.append(this.mDisqualifyReason);
        sb.append(",mIsRequestProcessed=");
        sb.append(this.mIsRequestProcessed);
        sb.append(",mIsStaleResponse=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.mIsStaleResponse, VectorFormat.DEFAULT_SUFFIX);
    }
}
