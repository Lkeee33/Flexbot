package com.withpersona.sdk2.inquiry.internal.fallbackmode;

import androidx.lifecycle.SavedStateHandle;
import com.withpersona.sdk2.inquiry.FallbackMode;
import com.withpersona.sdk2.inquiry.fallbackmode.FallbackModeManager;
import com.withpersona.sdk2.inquiry.internal.Environment;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FallbackModeModule.kt */
/* JADX INFO: loaded from: classes19.dex */
@Module
public final class FallbackModeModule {
    public final Environment environment;
    public final FallbackMode fallbackMode;
    public final SavedStateHandle savedStateHandle;

    public FallbackModeModule(FallbackMode fallbackMode, Environment environment, SavedStateHandle savedStateHandle) {
        Intrinsics.checkNotNullParameter(fallbackMode, "fallbackMode");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.fallbackMode = fallbackMode;
        this.environment = environment;
        this.savedStateHandle = savedStateHandle;
    }

    @Provides
    public final Environment environment() {
        return this.environment;
    }

    @Provides
    public final FallbackMode fallbackMode() {
        return this.fallbackMode;
    }

    @Provides
    @Singleton
    public final FallbackModeManager fallbackModeManager(RealFallbackModeManager fallbackModeManager) {
        Intrinsics.checkNotNullParameter(fallbackModeManager, "fallbackModeManager");
        return fallbackModeManager;
    }

    @Provides
    public final SavedStateHandle savedStateHandle() {
        return this.savedStateHandle;
    }
}
