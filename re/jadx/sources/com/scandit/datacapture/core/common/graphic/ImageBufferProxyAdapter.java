package com.scandit.datacapture.core.common.graphic;

import com.scandit.datacapture.core.internal.sdk.common.geometry.NativeImageBuffer;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class ImageBufferProxyAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeImageBuffer f5878a;

    public ImageBufferProxyAdapter(NativeImageBuffer _NativeImageBuffer) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeImageBuffer, "_NativeImageBuffer");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f5878a = _NativeImageBuffer;
    }
}
