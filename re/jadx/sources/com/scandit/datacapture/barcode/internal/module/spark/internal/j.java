package com.scandit.datacapture.barcode.internal.module.spark.internal;

import com.scandit.datacapture.barcode.spark.capture.SparkScanSession;
import com.scandit.datacapture.core.data.FrameData;

/* JADX INFO: loaded from: classes19.dex */
public interface j {
    void onBarcodeScanned(SparkScanInternal sparkScanInternal, SparkScanSession sparkScanSession, FrameData frameData);

    void onSessionUpdated(SparkScanInternal sparkScanInternal, SparkScanSession sparkScanSession, FrameData frameData);
}
