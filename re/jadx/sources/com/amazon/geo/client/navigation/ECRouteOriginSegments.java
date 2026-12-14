package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ECRouteOriginSegments {
    final String mDatasetId;
    final ArrayList<Long> mSegmentIds;

    public ECRouteOriginSegments(ArrayList<Long> arrayList, String str) {
        this.mSegmentIds = arrayList;
        this.mDatasetId = str;
    }

    public String getDatasetId() {
        return this.mDatasetId;
    }

    public ArrayList<Long> getSegmentIds() {
        return this.mSegmentIds;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ECRouteOriginSegments{mSegmentIds=");
        sb.append(this.mSegmentIds);
        sb.append(",mDatasetId=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mDatasetId, VectorFormat.DEFAULT_SUFFIX);
    }
}
