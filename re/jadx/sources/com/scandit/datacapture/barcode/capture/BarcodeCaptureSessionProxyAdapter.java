package com.scandit.datacapture.barcode.capture;

import com.scandit.datacapture.barcode.internal.module.capture.NativeBarcodeCaptureSession;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeCaptureSessionProxyAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeBarcodeCaptureSession f3781a;

    public BarcodeCaptureSessionProxyAdapter(NativeBarcodeCaptureSession _NativeBarcodeCaptureSession) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeBarcodeCaptureSession, "_NativeBarcodeCaptureSession");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f3781a = _NativeBarcodeCaptureSession;
    }
}
