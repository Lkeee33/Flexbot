package com.scandit.datacapture.barcode.ar.capture;

import com.scandit.datacapture.barcode.internal.module.ar.capture.NativeBarcodeArSession;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeArSessionProxyAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeBarcodeArSession f3449a;

    public BarcodeArSessionProxyAdapter(NativeBarcodeArSession _NativeBarcodeArSession) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeBarcodeArSession, "_NativeBarcodeArSession");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f3449a = _NativeBarcodeArSession;
    }
}
