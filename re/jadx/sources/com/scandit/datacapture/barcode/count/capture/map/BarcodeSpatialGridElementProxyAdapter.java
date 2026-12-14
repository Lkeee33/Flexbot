package com.scandit.datacapture.barcode.count.capture.map;

import com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeSpatialGridElement;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeSpatialGridElementProxyAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeBarcodeSpatialGridElement f3879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final GuavaMapMakerProxyCache f3880b;

    public BarcodeSpatialGridElementProxyAdapter(NativeBarcodeSpatialGridElement _NativeBarcodeSpatialGridElement) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeBarcodeSpatialGridElement, "_NativeBarcodeSpatialGridElement");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f3879a = _NativeBarcodeSpatialGridElement;
        this.f3880b = proxyCache;
    }
}
