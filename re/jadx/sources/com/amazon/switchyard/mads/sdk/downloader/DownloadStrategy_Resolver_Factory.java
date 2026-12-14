package com.amazon.switchyard.mads.sdk.downloader;

import com.amazon.switchyard.logging.dagger.internal.Factory;
import com.amazon.switchyard.logging.javax.inject.Provider;
import com.amazon.switchyard.mads.sdk.model.AppDownloadInfo;
import com.amazon.switchyard.mads.sdk.model.PatchDownloadInfo;

/* JADX INFO: loaded from: classes18.dex */
public final class DownloadStrategy_Resolver_Factory implements Factory<DownloadStrategy.Resolver> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Provider<AppDownloadInfo> appDownloadInfoProvider;
    private final Provider<PatchDownloadInfo> patchDownloadInfoProvider;
    private final Provider<PatchPolicy> patchPolicyProvider;

    public DownloadStrategy_Resolver_Factory(Provider<AppDownloadInfo> provider, Provider<PatchDownloadInfo> provider2, Provider<PatchPolicy> provider3) {
        this.appDownloadInfoProvider = provider;
        this.patchDownloadInfoProvider = provider2;
        this.patchPolicyProvider = provider3;
    }

    public static Factory<DownloadStrategy.Resolver> create(Provider<AppDownloadInfo> provider, Provider<PatchDownloadInfo> provider2, Provider<PatchPolicy> provider3) {
        return new DownloadStrategy_Resolver_Factory(provider, provider2, provider3);
    }

    @Override // com.amazon.switchyard.logging.javax.inject.Provider
    public DownloadStrategy.Resolver get() {
        return new DownloadStrategy.Resolver(this.appDownloadInfoProvider.get(), this.patchDownloadInfoProvider.get(), this.patchPolicyProvider.get());
    }
}
