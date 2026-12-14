package com.amazon.geo.client.navigation;

import a.D$$ExternalSyntheticOutline1;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class TransporterActivityEvent {
    final float mConfidence;
    final TransporterActivityState mState;

    public TransporterActivityEvent(TransporterActivityState transporterActivityState, float f2) {
        this.mState = transporterActivityState;
        this.mConfidence = f2;
    }

    public float getConfidence() {
        return this.mConfidence;
    }

    public TransporterActivityState getState() {
        return this.mState;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TransporterActivityEvent{mState=");
        sb.append(this.mState);
        sb.append(",mConfidence=");
        return D$$ExternalSyntheticOutline1.m(sb, VectorFormat.DEFAULT_SUFFIX, this.mConfidence);
    }
}
