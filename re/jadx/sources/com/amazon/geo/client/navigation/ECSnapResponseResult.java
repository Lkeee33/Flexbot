package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ECSnapResponseResult {
    final ECSnapError mError;
    final boolean mIsSuccess;
    final ECSnapResponse mResponse;

    public ECSnapResponseResult(boolean z2, ECSnapResponse eCSnapResponse, ECSnapError eCSnapError) {
        this.mIsSuccess = z2;
        this.mResponse = eCSnapResponse;
        this.mError = eCSnapError;
    }

    public ECSnapError getError() {
        return this.mError;
    }

    public boolean getIsSuccess() {
        return this.mIsSuccess;
    }

    public ECSnapResponse getResponse() {
        return this.mResponse;
    }

    public String toString() {
        return "ECSnapResponseResult{mIsSuccess=" + this.mIsSuccess + ",mResponse=" + this.mResponse + ",mError=" + this.mError + VectorFormat.DEFAULT_SUFFIX;
    }
}
