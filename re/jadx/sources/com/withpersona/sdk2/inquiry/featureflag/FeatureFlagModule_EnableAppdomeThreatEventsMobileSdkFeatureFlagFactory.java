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
public final class FeatureFlagModule_EnableAppdomeThreatEventsMobileSdkFeatureFlagFactory implements Factory<FeatureFlag> {
    public final FeatureFlagModule module;

    public FeatureFlagModule_EnableAppdomeThreatEventsMobileSdkFeatureFlagFactory(FeatureFlagModule featureFlagModule) {
        this.module = featureFlagModule;
    }

    public static FeatureFlagModule_EnableAppdomeThreatEventsMobileSdkFeatureFlagFactory create(FeatureFlagModule featureFlagModule) {
        return new FeatureFlagModule_EnableAppdomeThreatEventsMobileSdkFeatureFlagFactory(featureFlagModule);
    }

    public static FeatureFlag enableAppdomeThreatEventsMobileSdkFeatureFlag(FeatureFlagModule featureFlagModule) {
        return (FeatureFlag) Preconditions.checkNotNullFromProvides(featureFlagModule.enableAppdomeThreatEventsMobileSdkFeatureFlag());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return enableAppdomeThreatEventsMobileSdkFeatureFlag(this.module);
    }
}
