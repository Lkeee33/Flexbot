package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class GeocodingResponse {
    final ArrayList<GeocodingResult> mResults;

    public GeocodingResponse(ArrayList<GeocodingResult> arrayList) {
        this.mResults = arrayList;
    }

    public ArrayList<GeocodingResult> getResults() {
        return this.mResults;
    }

    public String toString() {
        return SavedStateReader$$ExternalSyntheticOutline0.m(new StringBuilder("GeocodingResponse{mResults="), this.mResults, VectorFormat.DEFAULT_SUFFIX);
    }
}
