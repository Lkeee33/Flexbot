package com.withpersona.sdk2.inquiry.launchers;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResolvableApiLauncherModule.kt */
/* JADX INFO: loaded from: classes19.dex */
@Module
public final class ResolvableApiLauncherModule {
    public final ActivityResultLauncher<IntentSenderRequest> resolvableApiLauncher;

    public ResolvableApiLauncherModule(ReusableActivityResultLauncher resolvableApiLauncher) {
        Intrinsics.checkNotNullParameter(resolvableApiLauncher, "resolvableApiLauncher");
        this.resolvableApiLauncher = resolvableApiLauncher;
    }

    @Provides
    @Singleton
    public final ActivityResultLauncher<IntentSenderRequest> resolvableApiLauncher() {
        return this.resolvableApiLauncher;
    }
}
