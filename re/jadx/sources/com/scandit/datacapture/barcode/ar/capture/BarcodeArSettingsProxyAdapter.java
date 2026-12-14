package com.scandit.datacapture.barcode.ar.capture;

import com.scandit.datacapture.barcode.internal.module.ar.capture.NativeBarcodeArSettings;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeArSettingsProxyAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeBarcodeArSettings f3451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final GuavaMapMakerProxyCache f3452b;

    public BarcodeArSettingsProxyAdapter(NativeBarcodeArSettings _NativeBarcodeArSettings) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeBarcodeArSettings, "_NativeBarcodeArSettings");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f3451a = _NativeBarcodeArSettings;
        this.f3452b = proxyCache;
    }
}
