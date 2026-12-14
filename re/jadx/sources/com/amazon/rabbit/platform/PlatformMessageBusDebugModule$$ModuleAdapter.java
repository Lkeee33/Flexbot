package com.amazon.rabbit.platform;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes16.dex */
public final class PlatformMessageBusDebugModule$$ModuleAdapter extends ModuleAdapter<PlatformMessageBusDebugModule> {
    private static final String[] INJECTS = new String[0];
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public PlatformMessageBusDebugModule$$ModuleAdapter() {
        super(PlatformMessageBusDebugModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public PlatformMessageBusDebugModule newModule() {
        return new PlatformMessageBusDebugModule();
    }
}
