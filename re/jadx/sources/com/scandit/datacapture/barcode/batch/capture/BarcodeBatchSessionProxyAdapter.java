package com.scandit.datacapture.barcode.batch.capture;

import com.scandit.datacapture.barcode.batch.internal.module.capture.NativeBarcodeTrackingSession;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeBatchSessionProxyAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeBarcodeTrackingSession f3713a;

    public BarcodeBatchSessionProxyAdapter(NativeBarcodeTrackingSession _NativeBarcodeTrackingSession) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeBarcodeTrackingSession, "_NativeBarcodeTrackingSession");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f3713a = _NativeBarcodeTrackingSession;
    }
}
