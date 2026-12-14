package com.amazon.android.dagger;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class AppQualityDaggerModule$$ModuleAdapter extends ModuleAdapter<AppQualityDaggerModule> {
    private static final String[] INJECTS = {"members/com.amazon.android.quality.ThreadStats", "members/com.amazon.android.strictmode.StrictModeManager"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public AppQualityDaggerModule$$ModuleAdapter() {
        super(AppQualityDaggerModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public AppQualityDaggerModule newModule() {
        return new AppQualityDaggerModule();
    }
}
