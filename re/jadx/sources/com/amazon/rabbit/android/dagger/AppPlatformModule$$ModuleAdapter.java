package com.amazon.rabbit.android.dagger;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes3.dex */
public final class AppPlatformModule$$ModuleAdapter extends ModuleAdapter<AppPlatformModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.app.platform.activity.AppPlatformDemoActivity"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public AppPlatformModule$$ModuleAdapter() {
        super(AppPlatformModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public AppPlatformModule newModule() {
        return new AppPlatformModule();
    }
}
