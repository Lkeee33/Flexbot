package com.scandit.datacapture.barcode.capture;

import com.scandit.datacapture.barcode.internal.sdk.BarcodeNativeTypeFactory;
import com.scandit.datacapture.barcode.internal.sdk.data.NativeBarcode;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeCaptureSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f3780a;

    public BarcodeCaptureSession(C2960c getImpl) {
        Intrinsics.checkNotNullParameter(getImpl, "getImpl");
        this.f3780a = LazyKt.lazy(new com.scandit.datacapture.core.json.g(getImpl, 1));
    }

    public final ArrayList get_newlyRecognizedBarcodes() {
        ArrayList<NativeBarcode> newlyRecognizedBarcodes = ((BarcodeCaptureSessionProxyAdapter) this.f3780a.getValue()).f3781a.getNewlyRecognizedBarcodes();
        BarcodeNativeTypeFactory barcodeNativeTypeFactory = BarcodeNativeTypeFactory.INSTANCE;
        Intrinsics.checkNotNull(newlyRecognizedBarcodes);
        barcodeNativeTypeFactory.getClass();
        return BarcodeNativeTypeFactory.convertNativeBarcodeList(newlyRecognizedBarcodes);
    }
}
