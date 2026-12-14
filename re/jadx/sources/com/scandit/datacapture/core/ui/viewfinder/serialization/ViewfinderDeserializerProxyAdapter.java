package com.scandit.datacapture.core.ui.viewfinder.serialization;

import com.scandit.datacapture.core.internal.module.serialization.NativeViewfinderDeserializer;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class ViewfinderDeserializerProxyAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeViewfinderDeserializer f7577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final GuavaMapMakerProxyCache f7578b;

    public ViewfinderDeserializerProxyAdapter(NativeViewfinderDeserializer _NativeViewfinderDeserializer) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeViewfinderDeserializer, "_NativeViewfinderDeserializer");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f7577a = _NativeViewfinderDeserializer;
        this.f7578b = proxyCache;
    }
}
