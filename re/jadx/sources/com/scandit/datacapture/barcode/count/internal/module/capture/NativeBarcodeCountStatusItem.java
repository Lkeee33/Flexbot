package com.scandit.datacapture.barcode.count.internal.module.capture;

import com.scandit.datacapture.barcode.batch.internal.module.data.NativeTrackedBarcode;
import com.scandit.datacapture.barcode.count.ui.view.BarcodeCountStatus;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeCountStatusItem {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodeCountStatusItem {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final long nativeRef;

        private CppProxy(long j2) {
            new AtomicBoolean(false);
            if (j2 == 0) {
                throw new RuntimeException("nativeRef is zero");
            }
            this.nativeRef = j2;
            NativeObjectManager.register(this, j2);
        }

        public static native void nativeDestroy(long j2);

        private native BarcodeCountStatus native_getStatus(long j2);

        private native NativeTrackedBarcode native_getTrackedBarcode(long j2);

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountStatusItem
        public BarcodeCountStatus getStatus() {
            return native_getStatus(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountStatusItem
        public NativeTrackedBarcode getTrackedBarcode() {
            return native_getTrackedBarcode(this.nativeRef);
        }
    }

    public static native NativeBarcodeCountStatusItem create(NativeTrackedBarcode nativeTrackedBarcode, BarcodeCountStatus barcodeCountStatus);

    public abstract BarcodeCountStatus getStatus();

    public abstract NativeTrackedBarcode getTrackedBarcode();
}
