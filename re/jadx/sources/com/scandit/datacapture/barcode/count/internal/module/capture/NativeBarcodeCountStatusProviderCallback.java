package com.scandit.datacapture.barcode.count.internal.module.capture;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeCountStatusProviderCallback {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodeCountStatusProviderCallback {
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

        private native void native_onStatusReady(long j2, NativeBarcodeCountStatusResult nativeBarcodeCountStatusResult);

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountStatusProviderCallback
        public void onStatusReady(NativeBarcodeCountStatusResult nativeBarcodeCountStatusResult) {
            native_onStatusReady(this.nativeRef, nativeBarcodeCountStatusResult);
        }
    }

    public abstract void onStatusReady(NativeBarcodeCountStatusResult nativeBarcodeCountStatusResult);
}
