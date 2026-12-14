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
public final class FeatureFlagModule_RelaxedSidePoseDistanceFeatureFlagFactory implements Factory<FeatureFlag> {
    public final FeatureFlagModule module;

    public FeatureFlagModule_RelaxedSidePoseDistanceFeatureFlagFactory(FeatureFlagModule featureFlagModule) {
        this.module = featureFlagModule;
    }

    public static FeatureFlagModule_RelaxedSidePoseDistanceFeatureFlagFactory create(FeatureFlagModule featureFlagModule) {
        return new FeatureFlagModule_RelaxedSidePoseDistanceFeatureFlagFactory(featureFlagModule);
    }

    public static FeatureFlag relaxedSidePoseDistanceFeatureFlag(FeatureFlagModule featureFlagModule) {
        return (FeatureFlag) Preconditions.checkNotNullFromProvides(featureFlagModule.relaxedSidePoseDistanceFeatureFlag());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return relaxedSidePoseDistanceFeatureFlag(this.module);
    }
}
