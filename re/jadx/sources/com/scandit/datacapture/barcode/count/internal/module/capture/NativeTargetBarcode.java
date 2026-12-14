package com.scandit.datacapture.barcode.count.internal.module.capture;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeTargetBarcode {

    @DjinniGenerated
    public static final class CppProxy extends NativeTargetBarcode {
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

        private native String native_getData(long j2);

        private native int native_getQuantity(long j2);

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeTargetBarcode
        public String getData() {
            return native_getData(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.count.internal.module.capture.NativeTargetBarcode
        public int getQuantity() {
            return native_getQuantity(this.nativeRef);
        }
    }

    public static native NativeTargetBarcode create(String str, int i2);

    public abstract String getData();

    public abstract int getQuantity();
}
