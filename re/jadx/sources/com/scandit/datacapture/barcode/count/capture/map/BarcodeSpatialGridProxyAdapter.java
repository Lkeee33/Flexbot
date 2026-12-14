package com.scandit.datacapture.barcode.count.capture.map;

import com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeSpatialGrid;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeSpatialGridProxyAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeBarcodeSpatialGrid f3881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final GuavaMapMakerProxyCache f3882b;

    public BarcodeSpatialGridProxyAdapter(NativeBarcodeSpatialGrid _NativeBarcodeSpatialGrid) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeBarcodeSpatialGrid, "_NativeBarcodeSpatialGrid");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f3881a = _NativeBarcodeSpatialGrid;
        this.f3882b = proxyCache;
    }
}
