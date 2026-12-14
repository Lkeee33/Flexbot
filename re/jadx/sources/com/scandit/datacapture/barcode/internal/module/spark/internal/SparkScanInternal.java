package com.scandit.datacapture.barcode.internal.module.spark.internal;

import com.scandit.datacapture.barcode.capture.i;
import com.scandit.datacapture.barcode.spark.capture.SparkScanSession;
import com.scandit.datacapture.barcode.spark.capture.SparkScanSettings;
import com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScan;
import com.scandit.datacapture.core.capture.DataCaptureContext;
import com.scandit.datacapture.core.capture.DataCaptureMode;
import com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureMode;
import com.scandit.datacapture.core.internal.sdk.common.async.NativeWrappedFuture;
import com.scandit.datacapture.core.internal.sdk.extensions.NativeExtensionsKt;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class SparkScanInternal implements DataCaptureMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f5200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DataCaptureContext f5201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArraySet f5202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparkScanSession f5203d;

    public SparkScanInternal(SparkScanSettings sparkScanSettings) {
        NativeSparkScan impl = NativeSparkScan.create(null, sparkScanSettings.f5718a.f5719a);
        Intrinsics.checkNotNullExpressionValue(impl, "create(...)");
        Intrinsics.checkNotNullParameter(impl, "impl");
        t tVar = new t(impl);
        this.f5200a = tVar;
        this.f5202c = new CopyOnWriteArraySet();
        this.f5203d = new SparkScanSession(new i(impl, 2));
        tVar.f5215a.addListenerAsync(new s(new h(this), this));
    }

    public static void a(SparkScanInternal sparkScanInternal, SparkScanSettings settings) {
        sparkScanInternal.getClass();
        Intrinsics.checkNotNullParameter(settings, "settings");
        NativeWrappedFuture nativeWrappedFutureApplySettingsWrapped = sparkScanInternal.f5200a.f5215a.applySettingsWrapped(settings.f5718a.f5719a);
        Intrinsics.checkNotNullExpressionValue(nativeWrappedFutureApplySettingsWrapped, "applySettingsWrapped(...)");
        NativeExtensionsKt.andThen(nativeWrappedFutureApplySettingsWrapped, (Runnable) null);
    }

    @Override // com.scandit.datacapture.core.capture.DataCaptureMode
    public final NativeDataCaptureMode _dataCaptureModeImpl() {
        return this.f5200a.f5216b;
    }

    @Override // com.scandit.datacapture.core.capture.DataCaptureMode
    public final void _setDataCaptureContext(DataCaptureContext dataCaptureContext) {
        this.f5201b = dataCaptureContext;
    }

    @Override // com.scandit.datacapture.core.capture.DataCaptureMode
    public final DataCaptureContext getDataCaptureContext() {
        return this.f5201b;
    }
}
