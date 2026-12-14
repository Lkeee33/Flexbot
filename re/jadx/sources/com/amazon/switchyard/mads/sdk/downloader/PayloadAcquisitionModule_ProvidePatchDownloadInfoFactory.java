package com.amazon.switchyard.mads.sdk.downloader;

import androidx.annotation.Nullable;
import com.amazon.switchyard.logging.dagger.internal.Factory;
import com.amazon.switchyard.logging.javax.inject.Provider;
import com.amazon.switchyard.mads.sdk.model.AppManifest;
import com.amazon.switchyard.mads.sdk.model.PatchDownloadInfo;

/* JADX INFO: loaded from: classes18.dex */
public final class PayloadAcquisitionModule_ProvidePatchDownloadInfoFactory implements Factory<PatchDownloadInfo> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Provider<AppManifest> appManifestProvider;
    private final PayloadAcquisitionModule module;
    private final Provider<UpdateDownloadRequest> requestProvider;

    public PayloadAcquisitionModule_ProvidePatchDownloadInfoFactory(PayloadAcquisitionModule payloadAcquisitionModule, Provider<AppManifest> provider, Provider<UpdateDownloadRequest> provider2) {
        this.module = payloadAcquisitionModule;
        this.appManifestProvider = provider;
        this.requestProvider = provider2;
    }

    public static Factory<PatchDownloadInfo> create(PayloadAcquisitionModule payloadAcquisitionModule, Provider<AppManifest> provider, Provider<UpdateDownloadRequest> provider2) {
        return new PayloadAcquisitionModule_ProvidePatchDownloadInfoFactory(payloadAcquisitionModule, provider, provider2);
    }

    @Override // com.amazon.switchyard.logging.javax.inject.Provider
    @Nullable
    public PatchDownloadInfo get() {
        return this.module.providePatchDownloadInfo(this.appManifestProvider.get(), this.requestProvider.get());
    }
}
