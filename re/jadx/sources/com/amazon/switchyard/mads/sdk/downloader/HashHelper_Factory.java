package com.amazon.switchyard.mads.sdk.downloader;

import com.amazon.switchyard.logging.dagger.internal.Factory;

/* JADX INFO: loaded from: classes18.dex */
public enum HashHelper_Factory implements Factory<HashHelper> {
    INSTANCE;

    public static Factory<HashHelper> create() {
        return INSTANCE;
    }

    @Override // com.amazon.switchyard.logging.javax.inject.Provider
    public HashHelper get() {
        return new HashHelper();
    }
}
