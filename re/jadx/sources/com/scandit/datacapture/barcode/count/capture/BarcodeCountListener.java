package com.scandit.datacapture.barcode.count.capture;

/* JADX INFO: loaded from: classes19.dex */
public interface BarcodeCountListener {
    void onObservationStarted();

    void onObservationStopped();

    void onScan();

    void onSessionUpdated();
}
