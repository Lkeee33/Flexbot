package com.scandit.datacapture.barcode.count.internal.module.capture;

import com.scandit.datacapture.barcode.batch.internal.module.data.NativeTrackedBarcode;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeCountStatusListener {
    public abstract void onAbortStatusMode();

    public abstract void onBarcodeStatusesLoading(ArrayList<NativeTrackedBarcode> arrayList);

    public abstract void onBarcodeStatusesReady(ArrayList<NativeBarcodeCountStatusItem> arrayList);

    public abstract void onHideLoading();

    public abstract void onShowLoading();
}
