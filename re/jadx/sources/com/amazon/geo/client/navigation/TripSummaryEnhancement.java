package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class TripSummaryEnhancement {
    final String mTripSummaryText;

    public TripSummaryEnhancement(String str) {
        this.mTripSummaryText = str;
    }

    public String getTripSummaryText() {
        return this.mTripSummaryText;
    }

    public String toString() {
        return G$$ExternalSyntheticOutline0.m(new StringBuilder("TripSummaryEnhancement{mTripSummaryText="), this.mTripSummaryText, VectorFormat.DEFAULT_SUFFIX);
    }
}
