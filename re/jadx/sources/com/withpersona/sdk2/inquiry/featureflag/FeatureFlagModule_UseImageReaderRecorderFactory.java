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
public final class FeatureFlagModule_UseImageReaderRecorderFactory implements Factory<FeatureFlag> {
    public final FeatureFlagModule module;

    public FeatureFlagModule_UseImageReaderRecorderFactory(FeatureFlagModule featureFlagModule) {
        this.module = featureFlagModule;
    }

    public static FeatureFlagModule_UseImageReaderRecorderFactory create(FeatureFlagModule featureFlagModule) {
        return new FeatureFlagModule_UseImageReaderRecorderFactory(featureFlagModule);
    }

    public static FeatureFlag useImageReaderRecorder(FeatureFlagModule featureFlagModule) {
        return (FeatureFlag) Preconditions.checkNotNullFromProvides(featureFlagModule.useImageReaderRecorder());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return useImageReaderRecorder(this.module);
    }
}
