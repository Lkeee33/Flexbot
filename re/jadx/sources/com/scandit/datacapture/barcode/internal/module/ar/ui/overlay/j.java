package com.scandit.datacapture.barcode.internal.module.ar.ui.overlay;

import com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArOverlay;
import com.scandit.datacapture.core.area.LocationSelection;
import com.scandit.datacapture.core.internal.sdk.area.NativeLocationSelection;
import com.scandit.datacapture.core.internal.sdk.area.NativeRadiusLocationSelection;
import com.scandit.datacapture.core.internal.sdk.ui.overlay.NativeDataCaptureOverlay;
import com.scandit.datacapture.core.ui.overlay.DataCaptureOverlay;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class j implements DataCaptureOverlay, LocationSelection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4171b;

    public j(NativeBarcodeArOverlay _NativeBarcodeArOverlay) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeBarcodeArOverlay, "_NativeBarcodeArOverlay");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f4170a = _NativeBarcodeArOverlay;
        NativeDataCaptureOverlay nativeDataCaptureOverlayAsDataCaptureOverlay = _NativeBarcodeArOverlay.asDataCaptureOverlay();
        Intrinsics.checkNotNullExpressionValue(nativeDataCaptureOverlayAsDataCaptureOverlay, "asDataCaptureOverlay(...)");
        this.f4171b = nativeDataCaptureOverlayAsDataCaptureOverlay;
    }

    public j(NativeRadiusLocationSelection _NativeRadiusLocationSelection) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeRadiusLocationSelection, "_NativeRadiusLocationSelection");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f4170a = _NativeRadiusLocationSelection;
        NativeLocationSelection nativeLocationSelectionAsLocationSelection = _NativeRadiusLocationSelection.asLocationSelection();
        Intrinsics.checkNotNullExpressionValue(nativeLocationSelectionAsLocationSelection, "asLocationSelection(...)");
        this.f4171b = nativeLocationSelectionAsLocationSelection;
    }

    @Override // com.scandit.datacapture.core.ui.overlay.DataCaptureOverlay
    public NativeDataCaptureOverlay _dataCaptureOverlayImpl() {
        return (NativeDataCaptureOverlay) this.f4171b;
    }

    @Override // com.scandit.datacapture.core.area.LocationSelection
    public NativeLocationSelection _locationSelectionImpl() {
        return (NativeLocationSelection) this.f4171b;
    }
}
