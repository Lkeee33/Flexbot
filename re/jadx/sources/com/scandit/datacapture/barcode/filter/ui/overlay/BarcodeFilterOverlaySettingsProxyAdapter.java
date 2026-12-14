package com.scandit.datacapture.barcode.filter.ui.overlay;

import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeFilterOverlaySettingsProxyAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeBarcodeFilterOverlaySettings f3985a;

    public BarcodeFilterOverlaySettingsProxyAdapter(NativeBarcodeFilterOverlaySettings _NativeBarcodeFilterOverlaySettings) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeBarcodeFilterOverlaySettings, "_NativeBarcodeFilterOverlaySettings");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f3985a = _NativeBarcodeFilterOverlaySettings;
    }
}
