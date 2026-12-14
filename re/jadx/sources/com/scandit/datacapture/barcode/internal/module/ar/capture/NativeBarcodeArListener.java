package com.scandit.datacapture.barcode.internal.module.ar.capture;

import com.scandit.datacapture.core.internal.sdk.data.NativeFrameData;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeArListener {
    public abstract void onObservationStarted(NativeBarcodeAr nativeBarcodeAr);

    public abstract void onObservationStopped(NativeBarcodeAr nativeBarcodeAr);

    public abstract void onSessionUpdated(NativeBarcodeAr nativeBarcodeAr, NativeBarcodeArSession nativeBarcodeArSession, NativeFrameData nativeFrameData);
}
