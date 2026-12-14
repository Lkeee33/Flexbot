package com.amazon.switchyard.mads.sdk.downloader;

import com.amazon.switchyard.logging.dagger.internal.Factory;

/* JADX INFO: loaded from: classes18.dex */
public enum BuildManufacturerAccessor_Factory implements Factory<BuildManufacturerAccessor> {
    INSTANCE;

    public static Factory<BuildManufacturerAccessor> create() {
        return INSTANCE;
    }

    @Override // com.amazon.switchyard.logging.javax.inject.Provider
    public BuildManufacturerAccessor get() {
        return new BuildManufacturerAccessor();
    }
}
