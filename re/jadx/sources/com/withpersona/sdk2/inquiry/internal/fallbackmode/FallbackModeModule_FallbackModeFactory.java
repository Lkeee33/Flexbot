package com.withpersona.sdk2.inquiry.internal.fallbackmode;

import com.withpersona.sdk2.inquiry.FallbackMode;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class FallbackModeModule_FallbackModeFactory implements Factory<FallbackMode> {
    public final FallbackModeModule module;

    public FallbackModeModule_FallbackModeFactory(FallbackModeModule fallbackModeModule) {
        this.module = fallbackModeModule;
    }

    public static FallbackModeModule_FallbackModeFactory create(FallbackModeModule fallbackModeModule) {
        return new FallbackModeModule_FallbackModeFactory(fallbackModeModule);
    }

    public static FallbackMode fallbackMode(FallbackModeModule fallbackModeModule) {
        return (FallbackMode) Preconditions.checkNotNullFromProvides(fallbackModeModule.fallbackMode());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return fallbackMode(this.module);
    }
}
