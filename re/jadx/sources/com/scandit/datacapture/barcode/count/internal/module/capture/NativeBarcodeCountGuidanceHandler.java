package com.scandit.datacapture.barcode.count.internal.module.capture;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeCountGuidanceHandler {
    public abstract void clear();

    public abstract void setMoveCloserAndRescan(boolean z2, String str);

    public abstract void setMoveFurtherAndRescan(boolean z2, String str);

    public abstract void setScanning(boolean z2, String str);

    public abstract void setScanningProgress(int i2);

    public abstract void setTapToScan(boolean z2, String str);
}
