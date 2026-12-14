package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ECSnapDataSourcePriority {
    final ECSnapDataSource mPrimarySource;
    final ECSnapDataSource mSecondarySource;

    public ECSnapDataSourcePriority(ECSnapDataSource eCSnapDataSource, ECSnapDataSource eCSnapDataSource2) {
        this.mPrimarySource = eCSnapDataSource;
        this.mSecondarySource = eCSnapDataSource2;
    }

    public ECSnapDataSource getPrimarySource() {
        return this.mPrimarySource;
    }

    public ECSnapDataSource getSecondarySource() {
        return this.mSecondarySource;
    }

    public String toString() {
        return "ECSnapDataSourcePriority{mPrimarySource=" + this.mPrimarySource + ",mSecondarySource=" + this.mSecondarySource + VectorFormat.DEFAULT_SUFFIX;
    }
}
