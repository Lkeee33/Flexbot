package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class InferredLocation {
    final GPSLocation mLocation;
    final InferredLocationMetadata mMetadata;

    public InferredLocation(GPSLocation gPSLocation, InferredLocationMetadata inferredLocationMetadata) {
        this.mLocation = gPSLocation;
        this.mMetadata = inferredLocationMetadata;
    }

    public GPSLocation getLocation() {
        return this.mLocation;
    }

    public InferredLocationMetadata getMetadata() {
        return this.mMetadata;
    }

    public String toString() {
        return "InferredLocation{mLocation=" + this.mLocation + ",mMetadata=" + this.mMetadata + VectorFormat.DEFAULT_SUFFIX;
    }
}
