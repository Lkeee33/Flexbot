package com.scandit.datacapture.barcode.spark.capture;

import com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanSettings;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class SparkScanSettingsProxyAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeSparkScanSettings f5719a;

    public SparkScanSettingsProxyAdapter(NativeSparkScanSettings _NativeSparkScanSettings) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeSparkScanSettings, "_NativeSparkScanSettings");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.f5719a = _NativeSparkScanSettings;
    }
}
