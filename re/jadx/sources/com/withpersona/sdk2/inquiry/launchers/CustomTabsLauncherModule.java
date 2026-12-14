package com.withpersona.sdk2.inquiry.launchers;

import androidx.activity.result.ActivityResultLauncher;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomTabsLauncherModule.kt */
/* JADX INFO: loaded from: classes19.dex */
@Module
public final class CustomTabsLauncherModule {
    public final ActivityResultLauncher<BrowserArguments> customTabsLauncher;

    public CustomTabsLauncherModule(ReusableActivityResultLauncher customTabsLauncher) {
        Intrinsics.checkNotNullParameter(customTabsLauncher, "customTabsLauncher");
        this.customTabsLauncher = customTabsLauncher;
    }

    @Provides
    @Singleton
    public final ActivityResultLauncher<BrowserArguments> customTabsLauncher() {
        return this.customTabsLauncher;
    }
}
