package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class GroundControlGetRouteAndGuidanceResponse {
    final ArrayList<ExtendedGuidanceResponse> mGuidanceResponse;
    final ArrayList<OfflineRegionMatch> mOfflineMatches;

    public GroundControlGetRouteAndGuidanceResponse(ArrayList<ExtendedGuidanceResponse> arrayList, ArrayList<OfflineRegionMatch> arrayList2) {
        this.mGuidanceResponse = arrayList;
        this.mOfflineMatches = arrayList2;
    }

    public ArrayList<ExtendedGuidanceResponse> getGuidanceResponse() {
        return this.mGuidanceResponse;
    }

    public ArrayList<OfflineRegionMatch> getOfflineMatches() {
        return this.mOfflineMatches;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroundControlGetRouteAndGuidanceResponse{mGuidanceResponse=");
        sb.append(this.mGuidanceResponse);
        sb.append(",mOfflineMatches=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mOfflineMatches, VectorFormat.DEFAULT_SUFFIX);
    }
}
