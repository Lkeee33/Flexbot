package com.amazon.rabbit.android.dagger;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes3.dex */
public final class BuildTypeModule$$ModuleAdapter extends ModuleAdapter<BuildTypeModule> {
    private static final String[] INJECTS = new String[0];
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public BuildTypeModule$$ModuleAdapter() {
        super(BuildTypeModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public BuildTypeModule newModule() {
        return new BuildTypeModule();
    }
}
