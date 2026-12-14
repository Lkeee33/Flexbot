package com.scandit.datacapture.tools.internal.sdk;

/* JADX INFO: loaded from: classes19.dex */
public final class ProxyCacheKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final GuavaMapMakerProxyCache f7640a = new GuavaMapMakerProxyCache();

    public static final GuavaMapMakerProxyCache getGlobalProxyCache() {
        return f7640a;
    }
}
