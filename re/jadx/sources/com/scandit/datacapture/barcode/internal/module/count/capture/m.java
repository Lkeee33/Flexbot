package com.scandit.datacapture.barcode.internal.module.count.capture;

import com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSession;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeBarcodeCountSession f4229a;

    public m(NativeBarcodeCountSession _NativeBarcodeCountSession) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeBarcodeCountSession, "_NativeBarcodeCountSession");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f4229a = _NativeBarcodeCountSession;
    }
}
