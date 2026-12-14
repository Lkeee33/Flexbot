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
public final class FeatureFlagModule_AutoFlashOnSelfieManualCaptureFactory implements Factory<FeatureFlag> {
    public final FeatureFlagModule module;

    public FeatureFlagModule_AutoFlashOnSelfieManualCaptureFactory(FeatureFlagModule featureFlagModule) {
        this.module = featureFlagModule;
    }

    public static FeatureFlag autoFlashOnSelfieManualCapture(FeatureFlagModule featureFlagModule) {
        return (FeatureFlag) Preconditions.checkNotNullFromProvides(featureFlagModule.autoFlashOnSelfieManualCapture());
    }

    public static FeatureFlagModule_AutoFlashOnSelfieManualCaptureFactory create(FeatureFlagModule featureFlagModule) {
        return new FeatureFlagModule_AutoFlashOnSelfieManualCaptureFactory(featureFlagModule);
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return autoFlashOnSelfieManualCapture(this.module);
    }
}
