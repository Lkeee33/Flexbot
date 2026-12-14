package com.amazon.switchyard.mads.sdk.downloader;

import com.amazon.switchyard.logging.dagger.internal.Factory;
import com.amazon.switchyard.logging.dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes18.dex */
public final class PayloadAcquisitionModule_ProvideUpdateDownloadRequestFactory implements Factory<UpdateDownloadRequest> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final PayloadAcquisitionModule module;

    public PayloadAcquisitionModule_ProvideUpdateDownloadRequestFactory(PayloadAcquisitionModule payloadAcquisitionModule) {
        this.module = payloadAcquisitionModule;
    }

    public static Factory<UpdateDownloadRequest> create(PayloadAcquisitionModule payloadAcquisitionModule) {
        return new PayloadAcquisitionModule_ProvideUpdateDownloadRequestFactory(payloadAcquisitionModule);
    }

    @Override // com.amazon.switchyard.logging.javax.inject.Provider
    public UpdateDownloadRequest get() {
        return (UpdateDownloadRequest) Preconditions.checkNotNull(this.module.provideUpdateDownloadRequest(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
