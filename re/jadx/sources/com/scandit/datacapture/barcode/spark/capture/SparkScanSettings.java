package com.scandit.datacapture.barcode.spark.capture;

import com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanSettings;
import com.scandit.datacapture.core.source.BatterySavingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/barcode/spark/capture/SparkScanSettings;", "", "<init>", "()V", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
public final class SparkScanSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SparkScanSettingsProxyAdapter f5718a;

    /* JADX WARN: Illegal instructions before constructor call */
    public SparkScanSettings() {
        NativeSparkScanSettings nativeSparkScanSettingsCreate = NativeSparkScanSettings.create();
        Intrinsics.checkNotNullExpressionValue(nativeSparkScanSettingsCreate, "create(...)");
        this(nativeSparkScanSettingsCreate);
    }

    public SparkScanSettings(NativeSparkScanSettings impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.f5718a = new SparkScanSettingsProxyAdapter(impl);
        BatterySavingMode batterySavingMode = BatterySavingMode.ON;
    }
}
