package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ECSnapperAvailability {
    final LatLngBounds mCheckedBounds;
    final DatasetInformation mDataset;
    final ECSnapDataSource mSource;

    public ECSnapperAvailability(ECSnapDataSource eCSnapDataSource, LatLngBounds latLngBounds, DatasetInformation datasetInformation) {
        this.mSource = eCSnapDataSource;
        this.mCheckedBounds = latLngBounds;
        this.mDataset = datasetInformation;
    }

    public LatLngBounds getCheckedBounds() {
        return this.mCheckedBounds;
    }

    public DatasetInformation getDataset() {
        return this.mDataset;
    }

    public ECSnapDataSource getSource() {
        return this.mSource;
    }

    public String toString() {
        return "ECSnapperAvailability{mSource=" + this.mSource + ",mCheckedBounds=" + this.mCheckedBounds + ",mDataset=" + this.mDataset + VectorFormat.DEFAULT_SUFFIX;
    }
}
