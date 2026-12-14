package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class BatchFetchRequest {
    final ArrayList<BatchTripRequest> mTrips;

    public BatchFetchRequest(ArrayList<BatchTripRequest> arrayList) {
        this.mTrips = arrayList;
    }

    public ArrayList<BatchTripRequest> getTrips() {
        return this.mTrips;
    }

    public String toString() {
        return SavedStateReader$$ExternalSyntheticOutline0.m(new StringBuilder("BatchFetchRequest{mTrips="), this.mTrips, VectorFormat.DEFAULT_SUFFIX);
    }
}
