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
public final class FeatureFlagModule_UseCameraXForVideoMobileSdkFeatureFlagFactory implements Factory<FeatureFlag> {
    public final FeatureFlagModule module;

    public FeatureFlagModule_UseCameraXForVideoMobileSdkFeatureFlagFactory(FeatureFlagModule featureFlagModule) {
        this.module = featureFlagModule;
    }

    public static FeatureFlagModule_UseCameraXForVideoMobileSdkFeatureFlagFactory create(FeatureFlagModule featureFlagModule) {
        return new FeatureFlagModule_UseCameraXForVideoMobileSdkFeatureFlagFactory(featureFlagModule);
    }

    public static FeatureFlag useCameraXForVideoMobileSdkFeatureFlag(FeatureFlagModule featureFlagModule) {
        return (FeatureFlag) Preconditions.checkNotNullFromProvides(featureFlagModule.useCameraXForVideoMobileSdkFeatureFlag());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return useCameraXForVideoMobileSdkFeatureFlag(this.module);
    }
}
