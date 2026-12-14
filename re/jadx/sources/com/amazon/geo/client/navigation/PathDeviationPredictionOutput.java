package com.amazon.geo.client.navigation;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class PathDeviationPredictionOutput {
    final long mPredictionTimeNs;
    final boolean mPredictsDeviation;
    final float mRawOutput;

    public PathDeviationPredictionOutput(boolean z2, float f2, long j2) {
        this.mPredictsDeviation = z2;
        this.mRawOutput = f2;
        this.mPredictionTimeNs = j2;
    }

    public long getPredictionTimeNs() {
        return this.mPredictionTimeNs;
    }

    public boolean getPredictsDeviation() {
        return this.mPredictsDeviation;
    }

    public float getRawOutput() {
        return this.mRawOutput;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PathDeviationPredictionOutput{mPredictsDeviation=");
        sb.append(this.mPredictsDeviation);
        sb.append(",mRawOutput=");
        sb.append(this.mRawOutput);
        sb.append(",mPredictionTimeNs=");
        return PendingValue$$ExternalSyntheticOutline0.m(this.mPredictionTimeNs, VectorFormat.DEFAULT_SUFFIX, sb);
    }
}
