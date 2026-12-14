package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class BatchTripResult {
    final BatchTripError mError;
    final NavigationMetadata mNavigationMetadata;
    final ApiDataSource mSource;
    final String mTripId;
    final NavTripResponse mTripResponse;

    public BatchTripResult(String str, ApiDataSource apiDataSource, NavTripResponse navTripResponse, NavigationMetadata navigationMetadata, BatchTripError batchTripError) {
        this.mTripId = str;
        this.mSource = apiDataSource;
        this.mTripResponse = navTripResponse;
        this.mNavigationMetadata = navigationMetadata;
        this.mError = batchTripError;
    }

    public BatchTripError getError() {
        return this.mError;
    }

    public NavigationMetadata getNavigationMetadata() {
        return this.mNavigationMetadata;
    }

    public ApiDataSource getSource() {
        return this.mSource;
    }

    public String getTripId() {
        return this.mTripId;
    }

    public NavTripResponse getTripResponse() {
        return this.mTripResponse;
    }

    public String toString() {
        return "BatchTripResult{mTripId=" + this.mTripId + ",mSource=" + this.mSource + ",mTripResponse=" + this.mTripResponse + ",mNavigationMetadata=" + this.mNavigationMetadata + ",mError=" + this.mError + VectorFormat.DEFAULT_SUFFIX;
    }
}
