package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class InferredLocationError {
    final String mMessage;
    final InferredLocationErrorType mType;

    public InferredLocationError(InferredLocationErrorType inferredLocationErrorType, String str) {
        this.mType = inferredLocationErrorType;
        this.mMessage = str;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public InferredLocationErrorType getType() {
        return this.mType;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("InferredLocationError{mType=");
        sb.append(this.mType);
        sb.append(",mMessage=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mMessage, VectorFormat.DEFAULT_SUFFIX);
    }
}
