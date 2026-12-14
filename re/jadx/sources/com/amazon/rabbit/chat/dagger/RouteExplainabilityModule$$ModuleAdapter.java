package com.amazon.rabbit.chat.dagger;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes26.dex */
public final class RouteExplainabilityModule$$ModuleAdapter extends ModuleAdapter<RouteExplainabilityModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.chat.ChatFragment", "members/com.amazon.rabbit.chat.bric.ChatBuilder"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public RouteExplainabilityModule$$ModuleAdapter() {
        super(RouteExplainabilityModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public RouteExplainabilityModule newModule() {
        return new RouteExplainabilityModule();
    }
}
