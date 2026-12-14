package com.scandit.datacapture.barcode.count.internal.module.capture;

import com.scandit.datacapture.barcode.internal.module.common.NativeBarcodeDataTransformer;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeCountCaptureList {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodeCountCaptureList {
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

        private native void native_addListenerAsync(long j2, NativeBarcodeCountCaptureListListener nativeBarcodeCountCaptureListListener);

        private native NativeBarcodeCountCaptureListSession native_getSession(long j2);

        private native int native_getTargetBarcodesQuantity(long j2);

        private native void native_setBarcodeCountTransformer(long j2, NativeBarcodeDataTransformer nativeBarcodeDataTransformer);

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountCaptureList
        public void addListenerAsync(NativeBarcodeCountCaptureListListener nativeBarcodeCountCaptureListListener) {
            native_addListenerAsync(this.nativeRef, nativeBarcodeCountCaptureListListener);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountCaptureList
        public NativeBarcodeCountCaptureListSession getSession() {
            return native_getSession(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountCaptureList
        public int getTargetBarcodesQuantity() {
            return native_getTargetBarcodesQuantity(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountCaptureList
        public void setBarcodeCountTransformer(NativeBarcodeDataTransformer nativeBarcodeDataTransformer) {
            native_setBarcodeCountTransformer(this.nativeRef, nativeBarcodeDataTransformer);
        }
    }

    public static native NativeBarcodeCountCaptureList createForAndroid(HashSet<NativeTargetBarcode> hashSet);

    public abstract void addListenerAsync(NativeBarcodeCountCaptureListListener nativeBarcodeCountCaptureListListener);

    public abstract NativeBarcodeCountCaptureListSession getSession();

    public abstract int getTargetBarcodesQuantity();

    public abstract void setBarcodeCountTransformer(NativeBarcodeDataTransformer nativeBarcodeDataTransformer);
}
