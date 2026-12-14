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
public final class FeatureFlagModule_SquareWorkflowsDisabledFlagFactory implements Factory<FeatureFlag> {
    public final FeatureFlagModule module;

    public FeatureFlagModule_SquareWorkflowsDisabledFlagFactory(FeatureFlagModule featureFlagModule) {
        this.module = featureFlagModule;
    }

    public static FeatureFlagModule_SquareWorkflowsDisabledFlagFactory create(FeatureFlagModule featureFlagModule) {
        return new FeatureFlagModule_SquareWorkflowsDisabledFlagFactory(featureFlagModule);
    }

    public static FeatureFlag squareWorkflowsDisabledFlag(FeatureFlagModule featureFlagModule) {
        return (FeatureFlag) Preconditions.checkNotNullFromProvides(featureFlagModule.squareWorkflowsDisabledFlag());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return squareWorkflowsDisabledFlag(this.module);
    }
}
