package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ECPlannedStop {
    final ECRoadNetworkLocation mStop;

    public ECPlannedStop(ECRoadNetworkLocation eCRoadNetworkLocation) {
        this.mStop = eCRoadNetworkLocation;
    }

    public ECRoadNetworkLocation getStop() {
        return this.mStop;
    }

    public String toString() {
        return "ECPlannedStop{mStop=" + this.mStop + VectorFormat.DEFAULT_SUFFIX;
    }
}
