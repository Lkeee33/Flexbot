package com.withpersona.sdk2.inquiry.featureflag;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class FeatureFlagModule_NfcBacFallbackReconnectFeatureFlagFactory implements Factory<FeatureFlag> {
    public final FeatureFlagModule module;

    public FeatureFlagModule_NfcBacFallbackReconnectFeatureFlagFactory(FeatureFlagModule featureFlagModule) {
        this.module = featureFlagModule;
    }

    public static FeatureFlagModule_NfcBacFallbackReconnectFeatureFlagFactory create(FeatureFlagModule featureFlagModule) {
        return new FeatureFlagModule_NfcBacFallbackReconnectFeatureFlagFactory(featureFlagModule);
    }

    public static FeatureFlag nfcBacFallbackReconnectFeatureFlag(FeatureFlagModule featureFlagModule) {
        return (FeatureFlag) Preconditions.checkNotNullFromProvides(featureFlagModule.nfcBacFallbackReconnectFeatureFlag());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return nfcBacFallbackReconnectFeatureFlag(this.module);
    }
}
