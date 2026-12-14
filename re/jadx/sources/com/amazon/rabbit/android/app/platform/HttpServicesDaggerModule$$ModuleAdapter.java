package com.amazon.rabbit.android.app.platform;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes27.dex */
public final class HttpServicesDaggerModule$$ModuleAdapter extends ModuleAdapter<HttpServicesDaggerModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.location.LocationAttributes", "com.amazon.rabbit.android.flavor.AppFlavor", "members/okhttp3.OkHttpClient"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public HttpServicesDaggerModule$$ModuleAdapter() {
        super(HttpServicesDaggerModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public HttpServicesDaggerModule newModule() {
        return new HttpServicesDaggerModule();
    }
}
