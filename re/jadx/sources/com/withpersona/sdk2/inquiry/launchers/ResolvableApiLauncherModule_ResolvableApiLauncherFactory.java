package com.withpersona.sdk2.inquiry.launchers;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata({"com.withpersona.sdk2.inquiry.launchers.ResolvableApiLauncher"})
public final class ResolvableApiLauncherModule_ResolvableApiLauncherFactory implements Factory<ActivityResultLauncher<IntentSenderRequest>> {
    public final ResolvableApiLauncherModule module;

    public ResolvableApiLauncherModule_ResolvableApiLauncherFactory(ResolvableApiLauncherModule resolvableApiLauncherModule) {
        this.module = resolvableApiLauncherModule;
    }

    public static ResolvableApiLauncherModule_ResolvableApiLauncherFactory create(ResolvableApiLauncherModule resolvableApiLauncherModule) {
        return new ResolvableApiLauncherModule_ResolvableApiLauncherFactory(resolvableApiLauncherModule);
    }

    public static ActivityResultLauncher<IntentSenderRequest> resolvableApiLauncher(ResolvableApiLauncherModule resolvableApiLauncherModule) {
        return (ActivityResultLauncher) Preconditions.checkNotNullFromProvides(resolvableApiLauncherModule.resolvableApiLauncher());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return resolvableApiLauncher(this.module);
    }
}
