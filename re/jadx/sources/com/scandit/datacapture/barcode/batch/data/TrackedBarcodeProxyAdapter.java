package com.scandit.datacapture.barcode.batch.data;

import com.scandit.datacapture.barcode.batch.internal.module.data.NativeTrackedBarcode;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class TrackedBarcodeProxyAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeTrackedBarcode f3735a;

    public TrackedBarcodeProxyAdapter(NativeTrackedBarcode _NativeTrackedBarcode) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeTrackedBarcode, "_NativeTrackedBarcode");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f3735a = _NativeTrackedBarcode;
    }
}
