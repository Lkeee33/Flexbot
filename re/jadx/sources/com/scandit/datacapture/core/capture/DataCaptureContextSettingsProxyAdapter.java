package com.scandit.datacapture.core.capture;

import com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureContextSettings;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class DataCaptureContextSettingsProxyAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeDataCaptureContextSettings f5839a;

    public DataCaptureContextSettingsProxyAdapter(NativeDataCaptureContextSettings _NativeDataCaptureContextSettings) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeDataCaptureContextSettings, "_NativeDataCaptureContextSettings");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f5839a = _NativeDataCaptureContextSettings;
    }
}
