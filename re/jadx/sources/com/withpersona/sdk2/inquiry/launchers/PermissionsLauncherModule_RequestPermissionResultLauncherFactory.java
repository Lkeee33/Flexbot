package com.withpersona.sdk2.inquiry.launchers;

import androidx.activity.result.ActivityResultLauncher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata({"com.withpersona.sdk2.inquiry.launchers.RequestPermissionResultLauncher"})
public final class PermissionsLauncherModule_RequestPermissionResultLauncherFactory implements Factory<ActivityResultLauncher<String>> {
    public final PermissionsLauncherModule module;

    public PermissionsLauncherModule_RequestPermissionResultLauncherFactory(PermissionsLauncherModule permissionsLauncherModule) {
        this.module = permissionsLauncherModule;
    }

    public static PermissionsLauncherModule_RequestPermissionResultLauncherFactory create(PermissionsLauncherModule permissionsLauncherModule) {
        return new PermissionsLauncherModule_RequestPermissionResultLauncherFactory(permissionsLauncherModule);
    }

    public static ActivityResultLauncher<String> requestPermissionResultLauncher(PermissionsLauncherModule permissionsLauncherModule) {
        return (ActivityResultLauncher) Preconditions.checkNotNullFromProvides(permissionsLauncherModule.requestPermissionResultLauncher());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return requestPermissionResultLauncher(this.module);
    }
}
