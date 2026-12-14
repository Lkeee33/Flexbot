package com.scandit.datacapture.barcode.count.capture.list;

import com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountCaptureListSession;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeCountCaptureListSessionProxyAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeBarcodeCountCaptureListSession f3855a;

    public BarcodeCountCaptureListSessionProxyAdapter(NativeBarcodeCountCaptureListSession _NativeBarcodeCountCaptureListSession) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeBarcodeCountCaptureListSession, "_NativeBarcodeCountCaptureListSession");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f3855a = _NativeBarcodeCountCaptureListSession;
    }
}
