package com.amazon.switchyard.mads.sdk.downloader;

import com.amazon.switchyard.logging.dagger.internal.Factory;

/* JADX INFO: loaded from: classes18.dex */
public enum MadsErrorCodeTranslator_Factory implements Factory<MadsErrorCodeTranslator> {
    INSTANCE;

    public static Factory<MadsErrorCodeTranslator> create() {
        return INSTANCE;
    }

    @Override // com.amazon.switchyard.logging.javax.inject.Provider
    public MadsErrorCodeTranslator get() {
        return new MadsErrorCodeTranslator();
    }
}
