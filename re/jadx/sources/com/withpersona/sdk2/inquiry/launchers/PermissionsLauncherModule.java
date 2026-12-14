package com.withpersona.sdk2.inquiry.launchers;

import androidx.activity.result.ActivityResultLauncher;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionsLauncherModule.kt */
/* JADX INFO: loaded from: classes19.dex */
@Module
public final class PermissionsLauncherModule {
    public final ActivityResultLauncher<String> requestPermissionResultLauncher;

    public PermissionsLauncherModule(ReusableActivityResultLauncher requestPermissionResultLauncher) {
        Intrinsics.checkNotNullParameter(requestPermissionResultLauncher, "requestPermissionResultLauncher");
        this.requestPermissionResultLauncher = requestPermissionResultLauncher;
    }

    @Provides
    @Singleton
    public final ActivityResultLauncher<String> requestPermissionResultLauncher() {
        return this.requestPermissionResultLauncher;
    }
}
