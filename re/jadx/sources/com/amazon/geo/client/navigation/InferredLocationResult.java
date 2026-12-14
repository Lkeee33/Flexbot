package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class InferredLocationResult {
    final InferredLocationError mError;
    final InferredLocation mInferredLocation;
    final GPSLocation mInputLocation;
    final boolean mIsSuccess;
    final InferredLocationStreamType mStreamType;

    public InferredLocationResult(boolean z2, InferredLocationStreamType inferredLocationStreamType, GPSLocation gPSLocation, InferredLocation inferredLocation, InferredLocationError inferredLocationError) {
        this.mIsSuccess = z2;
        this.mStreamType = inferredLocationStreamType;
        this.mInputLocation = gPSLocation;
        this.mInferredLocation = inferredLocation;
        this.mError = inferredLocationError;
    }

    public InferredLocationError getError() {
        return this.mError;
    }

    public InferredLocation getInferredLocation() {
        return this.mInferredLocation;
    }

    public GPSLocation getInputLocation() {
        return this.mInputLocation;
    }

    public boolean getIsSuccess() {
        return this.mIsSuccess;
    }

    public InferredLocationStreamType getStreamType() {
        return this.mStreamType;
    }

    public String toString() {
        return "InferredLocationResult{mIsSuccess=" + this.mIsSuccess + ",mStreamType=" + this.mStreamType + ",mInputLocation=" + this.mInputLocation + ",mInferredLocation=" + this.mInferredLocation + ",mError=" + this.mError + VectorFormat.DEFAULT_SUFFIX;
    }
}
