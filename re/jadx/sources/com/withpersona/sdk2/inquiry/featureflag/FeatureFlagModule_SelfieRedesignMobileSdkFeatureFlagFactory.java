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
public final class FeatureFlagModule_SelfieRedesignMobileSdkFeatureFlagFactory implements Factory<FeatureFlag> {
    public final FeatureFlagModule module;

    public FeatureFlagModule_SelfieRedesignMobileSdkFeatureFlagFactory(FeatureFlagModule featureFlagModule) {
        this.module = featureFlagModule;
    }

    public static FeatureFlagModule_SelfieRedesignMobileSdkFeatureFlagFactory create(FeatureFlagModule featureFlagModule) {
        return new FeatureFlagModule_SelfieRedesignMobileSdkFeatureFlagFactory(featureFlagModule);
    }

    public static FeatureFlag selfieRedesignMobileSdkFeatureFlag(FeatureFlagModule featureFlagModule) {
        return (FeatureFlag) Preconditions.checkNotNullFromProvides(featureFlagModule.selfieRedesignMobileSdkFeatureFlag());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return selfieRedesignMobileSdkFeatureFlag(this.module);
    }
}
