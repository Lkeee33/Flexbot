package com.withpersona.sdk2.inquiry.internal.fallbackmode;

import com.withpersona.sdk2.inquiry.internal.Environment;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class FallbackModeModule_EnvironmentFactory implements Factory<Environment> {
    public final FallbackModeModule module;

    public FallbackModeModule_EnvironmentFactory(FallbackModeModule fallbackModeModule) {
        this.module = fallbackModeModule;
    }

    public static FallbackModeModule_EnvironmentFactory create(FallbackModeModule fallbackModeModule) {
        return new FallbackModeModule_EnvironmentFactory(fallbackModeModule);
    }

    public static Environment environment(FallbackModeModule fallbackModeModule) {
        return (Environment) Preconditions.checkNotNullFromProvides(fallbackModeModule.environment());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return environment(this.module);
    }
}
