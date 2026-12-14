package com.scandit.datacapture.barcode.spark.internal.module.capture;

import com.scandit.datacapture.barcode.spark.ui.SparkScanViewState;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeSparkScanViewUiListener {
    public abstract void onScanningModeChanged(NativeSparkScanScanningMode nativeSparkScanScanningMode, NativeSparkScanScanningMode nativeSparkScanScanningMode2);

    public abstract void onViewStateChanged(SparkScanViewState sparkScanViewState);
}
