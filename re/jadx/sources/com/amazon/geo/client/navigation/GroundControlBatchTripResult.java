package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class GroundControlBatchTripResult {
    final NavigateRouteError mError;
    final String mErrorMessage;
    final ExtendedGuidanceResponse mGuidanceResponse;
    final int mSecondaryErrorCode;
    final ApiDataSource mSource;
    final String mTripId;

    public GroundControlBatchTripResult(String str, ExtendedGuidanceResponse extendedGuidanceResponse, NavigateRouteError navigateRouteError, String str2, int i2, ApiDataSource apiDataSource) {
        this.mTripId = str;
        this.mGuidanceResponse = extendedGuidanceResponse;
        this.mError = navigateRouteError;
        this.mErrorMessage = str2;
        this.mSecondaryErrorCode = i2;
        this.mSource = apiDataSource;
    }

    public NavigateRouteError getError() {
        return this.mError;
    }

    public String getErrorMessage() {
        return this.mErrorMessage;
    }

    public ExtendedGuidanceResponse getGuidanceResponse() {
        return this.mGuidanceResponse;
    }

    public int getSecondaryErrorCode() {
        return this.mSecondaryErrorCode;
    }

    public ApiDataSource getSource() {
        return this.mSource;
    }

    public String getTripId() {
        return this.mTripId;
    }

    public String toString() {
        return "GroundControlBatchTripResult{mTripId=" + this.mTripId + ",mGuidanceResponse=" + this.mGuidanceResponse + ",mError=" + this.mError + ",mErrorMessage=" + this.mErrorMessage + ",mSecondaryErrorCode=" + this.mSecondaryErrorCode + ",mSource=" + this.mSource + VectorFormat.DEFAULT_SUFFIX;
    }
}
