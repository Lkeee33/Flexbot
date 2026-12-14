package com.scandit.datacapture.barcode.capture;

import com.scandit.datacapture.barcode.internal.module.capture.NativeSymbologySettings;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class SymbologySettingsProxyAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeSymbologySettings f3796a;

    public SymbologySettingsProxyAdapter(NativeSymbologySettings _NativeSymbologySettings) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeSymbologySettings, "_NativeSymbologySettings");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f3796a = _NativeSymbologySettings;
    }
}
