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
public final class FeatureFlagModule_NetworkTrackingMobileSdkFeatureFlagFactory implements Factory<FeatureFlag> {
    public final FeatureFlagModule module;

    public FeatureFlagModule_NetworkTrackingMobileSdkFeatureFlagFactory(FeatureFlagModule featureFlagModule) {
        this.module = featureFlagModule;
    }

    public static FeatureFlagModule_NetworkTrackingMobileSdkFeatureFlagFactory create(FeatureFlagModule featureFlagModule) {
        return new FeatureFlagModule_NetworkTrackingMobileSdkFeatureFlagFactory(featureFlagModule);
    }

    public static FeatureFlag networkTrackingMobileSdkFeatureFlag(FeatureFlagModule featureFlagModule) {
        return (FeatureFlag) Preconditions.checkNotNullFromProvides(featureFlagModule.networkTrackingMobileSdkFeatureFlag());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return networkTrackingMobileSdkFeatureFlag(this.module);
    }
}
