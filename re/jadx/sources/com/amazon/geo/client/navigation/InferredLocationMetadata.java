package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class InferredLocationMetadata {
    final String mDatasetId;
    final Long mRoadSegmentId;

    public InferredLocationMetadata(Long l2, String str) {
        this.mRoadSegmentId = l2;
        this.mDatasetId = str;
    }

    public String getDatasetId() {
        return this.mDatasetId;
    }

    public Long getRoadSegmentId() {
        return this.mRoadSegmentId;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("InferredLocationMetadata{mRoadSegmentId=");
        sb.append(this.mRoadSegmentId);
        sb.append(",mDatasetId=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mDatasetId, VectorFormat.DEFAULT_SUFFIX);
    }
}
