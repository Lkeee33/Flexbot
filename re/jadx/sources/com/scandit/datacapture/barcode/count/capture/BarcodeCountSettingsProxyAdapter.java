package com.scandit.datacapture.barcode.count.capture;

import com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountSettings;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeCountSettingsProxyAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeBarcodeCountSettings f3838a;

    public BarcodeCountSettingsProxyAdapter(NativeBarcodeCountSettings _NativeBarcodeCountSettings) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeBarcodeCountSettings, "_NativeBarcodeCountSettings");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f3838a = _NativeBarcodeCountSettings;
    }
}
