package com.scandit.datacapture.core.area.serialization;

import com.scandit.datacapture.core.internal.module.serialization.NativeLocationSelectionDeserializer;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class LocationSelectionDeserializerProxyAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeLocationSelectionDeserializer f5816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final GuavaMapMakerProxyCache f5817b;

    public LocationSelectionDeserializerProxyAdapter(NativeLocationSelectionDeserializer _NativeLocationSelectionDeserializer) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeLocationSelectionDeserializer, "_NativeLocationSelectionDeserializer");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f5816a = _NativeLocationSelectionDeserializer;
        this.f5817b = proxyCache;
    }
}
