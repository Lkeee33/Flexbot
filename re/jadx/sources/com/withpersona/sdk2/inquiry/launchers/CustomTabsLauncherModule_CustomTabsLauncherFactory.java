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
@QualifierMetadata({"com.withpersona.sdk2.inquiry.launchers.CustomTabsLauncher"})
public final class CustomTabsLauncherModule_CustomTabsLauncherFactory implements Factory<ActivityResultLauncher<BrowserArguments>> {
    public final CustomTabsLauncherModule module;

    public CustomTabsLauncherModule_CustomTabsLauncherFactory(CustomTabsLauncherModule customTabsLauncherModule) {
        this.module = customTabsLauncherModule;
    }

    public static CustomTabsLauncherModule_CustomTabsLauncherFactory create(CustomTabsLauncherModule customTabsLauncherModule) {
        return new CustomTabsLauncherModule_CustomTabsLauncherFactory(customTabsLauncherModule);
    }

    public static ActivityResultLauncher<BrowserArguments> customTabsLauncher(CustomTabsLauncherModule customTabsLauncherModule) {
        return (ActivityResultLauncher) Preconditions.checkNotNullFromProvides(customTabsLauncherModule.customTabsLauncher());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return customTabsLauncher(this.module);
    }
}
