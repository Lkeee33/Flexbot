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
public final class FeatureFlagModule_FullResolutionImageCaptureFeatureFlagFactory implements Factory<FeatureFlag> {
    public final FeatureFlagModule module;

    public FeatureFlagModule_FullResolutionImageCaptureFeatureFlagFactory(FeatureFlagModule featureFlagModule) {
        this.module = featureFlagModule;
    }

    public static FeatureFlagModule_FullResolutionImageCaptureFeatureFlagFactory create(FeatureFlagModule featureFlagModule) {
        return new FeatureFlagModule_FullResolutionImageCaptureFeatureFlagFactory(featureFlagModule);
    }

    public static FeatureFlag fullResolutionImageCaptureFeatureFlag(FeatureFlagModule featureFlagModule) {
        return (FeatureFlag) Preconditions.checkNotNullFromProvides(featureFlagModule.fullResolutionImageCaptureFeatureFlag());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return fullResolutionImageCaptureFeatureFlag(this.module);
    }
}
