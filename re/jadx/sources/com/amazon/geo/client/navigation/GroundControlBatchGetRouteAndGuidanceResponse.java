package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class GroundControlBatchGetRouteAndGuidanceResponse {
    final String mApiResponse;
    final ArrayList<GroundControlBatchTripResult> mResults;

    public GroundControlBatchGetRouteAndGuidanceResponse(ArrayList<GroundControlBatchTripResult> arrayList, String str) {
        this.mResults = arrayList;
        this.mApiResponse = str;
    }

    public String getApiResponse() {
        return this.mApiResponse;
    }

    public ArrayList<GroundControlBatchTripResult> getResults() {
        return this.mResults;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroundControlBatchGetRouteAndGuidanceResponse{mResults=");
        sb.append(this.mResults);
        sb.append(",mApiResponse=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mApiResponse, VectorFormat.DEFAULT_SUFFIX);
    }
}
