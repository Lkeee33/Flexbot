package com.scandit.datacapture.barcode.count.internal.module.capture;

import com.scandit.datacapture.barcode.internal.sdk.data.NativeBarcode;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeSpatialGridElement {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodeSpatialGridElement {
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

        private native NativeBarcode native_mainBarcode(long j2);

        private native NativeBarcode native_subBarcode(long j2);

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeSpatialGridElement
        public NativeBarcode mainBarcode() {
            return native_mainBarcode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeSpatialGridElement
        public NativeBarcode subBarcode() {
            return native_subBarcode(this.nativeRef);
        }
    }

    public abstract NativeBarcode mainBarcode();

    public abstract NativeBarcode subBarcode();
}
