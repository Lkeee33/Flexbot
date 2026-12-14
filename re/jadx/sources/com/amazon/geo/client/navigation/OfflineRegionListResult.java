package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class OfflineRegionListResult {
    final String mError;
    final Integer mErrorCode;
    final ArrayList<ElCaminoOfflineRegion> mRegions;

    public OfflineRegionListResult(ArrayList<ElCaminoOfflineRegion> arrayList, Integer num, String str) {
        this.mRegions = arrayList;
        this.mErrorCode = num;
        this.mError = str;
    }

    public String getError() {
        return this.mError;
    }

    public Integer getErrorCode() {
        return this.mErrorCode;
    }

    public ArrayList<ElCaminoOfflineRegion> getRegions() {
        return this.mRegions;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("OfflineRegionListResult{mRegions=");
        sb.append(this.mRegions);
        sb.append(",mErrorCode=");
        sb.append(this.mErrorCode);
        sb.append(",mError=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mError, VectorFormat.DEFAULT_SUFFIX);
    }
}
