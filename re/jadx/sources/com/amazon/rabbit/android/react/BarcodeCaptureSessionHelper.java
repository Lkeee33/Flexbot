package com.amazon.rabbit.android.react;

import com.scandit.datacapture.barcode.capture.BarcodeCaptureSession;
import com.scandit.datacapture.barcode.data.Barcode;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class BarcodeCaptureSessionHelper {
    public static List<Barcode> getNewlyRecognizedBarcodes(BarcodeCaptureSession barcodeCaptureSession) {
        return barcodeCaptureSession.get_newlyRecognizedBarcodes();
    }
}
