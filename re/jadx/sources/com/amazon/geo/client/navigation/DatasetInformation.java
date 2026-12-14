package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class DatasetInformation {
    final String mDatasetId;
    final String mDatasetVersion;

    public DatasetInformation(String str, String str2) {
        this.mDatasetId = str;
        this.mDatasetVersion = str2;
    }

    public String getDatasetId() {
        return this.mDatasetId;
    }

    public String getDatasetVersion() {
        return this.mDatasetVersion;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DatasetInformation{mDatasetId=");
        sb.append(this.mDatasetId);
        sb.append(",mDatasetVersion=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mDatasetVersion, VectorFormat.DEFAULT_SUFFIX);
    }
}
