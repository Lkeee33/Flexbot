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
public final class FeatureFlagModule_EnableTrackingEventsDebugModeFeatureFlagFactory implements Factory<FeatureFlag> {
    public final FeatureFlagModule module;

    public FeatureFlagModule_EnableTrackingEventsDebugModeFeatureFlagFactory(FeatureFlagModule featureFlagModule) {
        this.module = featureFlagModule;
    }

    public static FeatureFlagModule_EnableTrackingEventsDebugModeFeatureFlagFactory create(FeatureFlagModule featureFlagModule) {
        return new FeatureFlagModule_EnableTrackingEventsDebugModeFeatureFlagFactory(featureFlagModule);
    }

    public static FeatureFlag enableTrackingEventsDebugModeFeatureFlag(FeatureFlagModule featureFlagModule) {
        return (FeatureFlag) Preconditions.checkNotNullFromProvides(featureFlagModule.enableTrackingEventsDebugModeFeatureFlag());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return enableTrackingEventsDebugModeFeatureFlag(this.module);
    }
}
