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
public final class FeatureFlagModule_ForceImageReaderRecorderFactory implements Factory<FeatureFlag> {
    public final FeatureFlagModule module;

    public FeatureFlagModule_ForceImageReaderRecorderFactory(FeatureFlagModule featureFlagModule) {
        this.module = featureFlagModule;
    }

    public static FeatureFlagModule_ForceImageReaderRecorderFactory create(FeatureFlagModule featureFlagModule) {
        return new FeatureFlagModule_ForceImageReaderRecorderFactory(featureFlagModule);
    }

    public static FeatureFlag forceImageReaderRecorder(FeatureFlagModule featureFlagModule) {
        return (FeatureFlag) Preconditions.checkNotNullFromProvides(featureFlagModule.forceImageReaderRecorder());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return forceImageReaderRecorder(this.module);
    }
}
