package com.amazon.switchyard.mads.sdk.downloader;

import com.amazon.switchyard.logging.dagger.internal.Factory;
import com.amazon.switchyard.logging.javax.inject.Provider;

/* JADX INFO: loaded from: classes18.dex */
public final class RestartPolicy_PatchFileExpectedButNotCreatedPolicy_Factory implements Factory<RestartPolicy.PatchFileExpectedButNotCreatedPolicy> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Provider<SharedPreferencesPayloadState> stateProvider;

    public RestartPolicy_PatchFileExpectedButNotCreatedPolicy_Factory(Provider<SharedPreferencesPayloadState> provider) {
        this.stateProvider = provider;
    }

    public static Factory<RestartPolicy.PatchFileExpectedButNotCreatedPolicy> create(Provider<SharedPreferencesPayloadState> provider) {
        return new RestartPolicy_PatchFileExpectedButNotCreatedPolicy_Factory(provider);
    }

    @Override // com.amazon.switchyard.logging.javax.inject.Provider
    public RestartPolicy.PatchFileExpectedButNotCreatedPolicy get() {
        return new RestartPolicy.PatchFileExpectedButNotCreatedPolicy(this.stateProvider.get());
    }
}
