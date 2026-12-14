package com.scandit.datacapture.barcode.ar.ui.annotations;

import android.content.Context;
import androidx.annotation.UiThread;
import com.scandit.datacapture.barcode.data.Barcode;

/* JADX INFO: loaded from: classes19.dex */
public interface BarcodeArAnnotationProvider {

    public interface Callback {
    }

    @UiThread
    void annotationForBarcode(Context context, Barcode barcode, Callback callback);
}
