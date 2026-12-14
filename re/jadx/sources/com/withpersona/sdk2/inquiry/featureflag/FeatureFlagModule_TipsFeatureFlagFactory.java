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
public final class FeatureFlagModule_TipsFeatureFlagFactory implements Factory<FeatureFlag> {
    public final FeatureFlagModule module;

    public FeatureFlagModule_TipsFeatureFlagFactory(FeatureFlagModule featureFlagModule) {
        this.module = featureFlagModule;
    }

    public static FeatureFlagModule_TipsFeatureFlagFactory create(FeatureFlagModule featureFlagModule) {
        return new FeatureFlagModule_TipsFeatureFlagFactory(featureFlagModule);
    }

    public static FeatureFlag tipsFeatureFlag(FeatureFlagModule featureFlagModule) {
        return (FeatureFlag) Preconditions.checkNotNullFromProvides(featureFlagModule.tipsFeatureFlag());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return tipsFeatureFlag(this.module);
    }
}
