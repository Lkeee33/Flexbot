package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class InferredLocationStreamResult {
    final InferredLocationError mError;
    final InferredLocationStreamStatus mStatus;
    final InferredLocationStreamType mStreamType;

    public InferredLocationStreamResult(InferredLocationStreamStatus inferredLocationStreamStatus, InferredLocationStreamType inferredLocationStreamType, InferredLocationError inferredLocationError) {
        this.mStatus = inferredLocationStreamStatus;
        this.mStreamType = inferredLocationStreamType;
        this.mError = inferredLocationError;
    }

    public InferredLocationError getError() {
        return this.mError;
    }

    public InferredLocationStreamStatus getStatus() {
        return this.mStatus;
    }

    public InferredLocationStreamType getStreamType() {
        return this.mStreamType;
    }

    public String toString() {
        return "InferredLocationStreamResult{mStatus=" + this.mStatus + ",mStreamType=" + this.mStreamType + ",mError=" + this.mError + VectorFormat.DEFAULT_SUFFIX;
    }
}
