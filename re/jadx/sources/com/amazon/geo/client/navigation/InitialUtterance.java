package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class InitialUtterance {
    final InitialUtteranceType mType;

    public InitialUtterance(InitialUtteranceType initialUtteranceType) {
        this.mType = initialUtteranceType;
    }

    public InitialUtteranceType getType() {
        return this.mType;
    }

    public String toString() {
        return "InitialUtterance{mType=" + this.mType + VectorFormat.DEFAULT_SUFFIX;
    }
}
