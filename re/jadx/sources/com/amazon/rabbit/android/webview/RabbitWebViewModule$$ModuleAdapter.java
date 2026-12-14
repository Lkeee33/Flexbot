package com.amazon.rabbit.android.webview;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes14.dex */
public final class RabbitWebViewModule$$ModuleAdapter extends ModuleAdapter<RabbitWebViewModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.webview.bric.RabbitWebViewBuilder"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public RabbitWebViewModule$$ModuleAdapter() {
        super(RabbitWebViewModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public RabbitWebViewModule newModule() {
        return new RabbitWebViewModule();
    }
}
