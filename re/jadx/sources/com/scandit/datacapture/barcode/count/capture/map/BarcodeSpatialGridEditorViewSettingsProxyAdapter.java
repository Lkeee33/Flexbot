package com.scandit.datacapture.barcode.count.capture.map;

import com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeSpatialGridEditorViewSettings;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeSpatialGridEditorViewSettingsProxyAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeBarcodeSpatialGridEditorViewSettings f3877a;

    public BarcodeSpatialGridEditorViewSettingsProxyAdapter(NativeBarcodeSpatialGridEditorViewSettings _NativeBarcodeSpatialGridEditorViewSettings) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeBarcodeSpatialGridEditorViewSettings, "_NativeBarcodeSpatialGridEditorViewSettings");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f3877a = _NativeBarcodeSpatialGridEditorViewSettings;
    }
}
