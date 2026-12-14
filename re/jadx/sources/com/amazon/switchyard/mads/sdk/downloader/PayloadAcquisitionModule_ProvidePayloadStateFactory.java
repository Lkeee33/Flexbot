package com.amazon.switchyard.mads.sdk.downloader;

import com.amazon.switchyard.logging.dagger.internal.Factory;
import com.amazon.switchyard.logging.dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes18.dex */
public final class PayloadAcquisitionModule_ProvidePayloadStateFactory implements Factory<SharedPreferencesPayloadState> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final PayloadAcquisitionModule module;

    public PayloadAcquisitionModule_ProvidePayloadStateFactory(PayloadAcquisitionModule payloadAcquisitionModule) {
        this.module = payloadAcquisitionModule;
    }

    public static Factory<SharedPreferencesPayloadState> create(PayloadAcquisitionModule payloadAcquisitionModule) {
        return new PayloadAcquisitionModule_ProvidePayloadStateFactory(payloadAcquisitionModule);
    }

    @Override // com.amazon.switchyard.logging.javax.inject.Provider
    public SharedPreferencesPayloadState get() {
        return (SharedPreferencesPayloadState) Preconditions.checkNotNull(this.module.providePayloadState(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
