package com.scandit.datacapture.barcode.spark.capture;

import com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanSession;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class SparkScanSessionProxyAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeSparkScanSession f5716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final GuavaMapMakerProxyCache f5717b;

    public SparkScanSessionProxyAdapter(NativeSparkScanSession _NativeSparkScanSession) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeSparkScanSession, "_NativeSparkScanSession");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f5716a = _NativeSparkScanSession;
        this.f5717b = proxyCache;
    }
}
