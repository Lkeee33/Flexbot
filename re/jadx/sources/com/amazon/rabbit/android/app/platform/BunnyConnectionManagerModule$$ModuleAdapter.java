package com.amazon.rabbit.android.app.platform;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes27.dex */
public final class BunnyConnectionManagerModule$$ModuleAdapter extends ModuleAdapter<BunnyConnectionManagerModule> {
    private static final String[] INJECTS = {"members/com.amazon.bunny.client.android.BunnyConnectionManager"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public BunnyConnectionManagerModule$$ModuleAdapter() {
        super(BunnyConnectionManagerModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public BunnyConnectionManagerModule newModule() {
        return new BunnyConnectionManagerModule();
    }
}
