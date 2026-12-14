package com.scandit.datacapture.barcode.internal.module.pick.ui;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodePickStatusIconSettings {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodePickStatusIconSettings {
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

        private native int native_getMaxSize(long j2);

        private native int native_getMinSize(long j2);

        private native float native_getSizeToHighlightSizeRatio(long j2);

        private native void native_setMaxSize(long j2, int i2);

        private native void native_setMinSize(long j2, int i2);

        private native void native_setSizeToHighlightSizeRatio(long j2, float f2);

        @Override // com.scandit.datacapture.barcode.internal.module.pick.ui.NativeBarcodePickStatusIconSettings
        public int getMaxSize() {
            return native_getMaxSize(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.ui.NativeBarcodePickStatusIconSettings
        public int getMinSize() {
            return native_getMinSize(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.ui.NativeBarcodePickStatusIconSettings
        public float getSizeToHighlightSizeRatio() {
            return native_getSizeToHighlightSizeRatio(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.ui.NativeBarcodePickStatusIconSettings
        public void setMaxSize(int i2) {
            native_setMaxSize(this.nativeRef, i2);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.ui.NativeBarcodePickStatusIconSettings
        public void setMinSize(int i2) {
            native_setMinSize(this.nativeRef, i2);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.ui.NativeBarcodePickStatusIconSettings
        public void setSizeToHighlightSizeRatio(float f2) {
            native_setSizeToHighlightSizeRatio(this.nativeRef, f2);
        }
    }

    public static native NativeBarcodePickStatusIconSettings create();

    public abstract int getMaxSize();

    public abstract int getMinSize();

    public abstract float getSizeToHighlightSizeRatio();

    public abstract void setMaxSize(int i2);

    public abstract void setMinSize(int i2);

    public abstract void setSizeToHighlightSizeRatio(float f2);
}
