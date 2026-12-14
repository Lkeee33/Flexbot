package com.scandit.datacapture.barcode.internal.module.pick.capture;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodePickActionListener {
    public abstract void onObservationStarted(NativeBarcodePick nativeBarcodePick);

    public abstract void onObservationStopped(NativeBarcodePick nativeBarcodePick);

    public abstract void onPick(String str, NativeBarcodePickActionCallback nativeBarcodePickActionCallback);

    public abstract void onUnpick(String str, NativeBarcodePickActionCallback nativeBarcodePickActionCallback);
}
