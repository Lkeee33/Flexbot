package com.scandit.datacapture.core.capture;

import com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureMode;

/* JADX INFO: loaded from: classes19.dex */
public interface DataCaptureMode {
    NativeDataCaptureMode _dataCaptureModeImpl();

    void _setDataCaptureContext(DataCaptureContext dataCaptureContext);

    DataCaptureContext getDataCaptureContext();
}
