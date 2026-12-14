package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class PlannedStop {
    final NetworkLocation mStop;

    public PlannedStop(NetworkLocation networkLocation) {
        this.mStop = networkLocation;
    }

    public NetworkLocation getStop() {
        return this.mStop;
    }

    public String toString() {
        return "PlannedStop{mStop=" + this.mStop + VectorFormat.DEFAULT_SUFFIX;
    }
}
