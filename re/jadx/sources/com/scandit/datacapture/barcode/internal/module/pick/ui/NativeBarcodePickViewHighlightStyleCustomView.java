package com.scandit.datacapture.barcode.internal.module.pick.ui;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodePickViewHighlightStyleCustomView {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodePickViewHighlightStyleCustomView {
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

        private native NativeBarcodePickViewHighlightStyle native_asHighlightStyle(long j2);

        private native boolean native_getFitViewsToBarcode(long j2);

        private native int native_getMinimumHighlightHeight(long j2);

        private native int native_getMinimumHighlightWidth(long j2);

        private native NativeBarcodePickStatusIconSettings native_getStatusIconSettings(long j2);

        private native void native_setFitViewsToBarcode(long j2, boolean z2);

        private native void native_setMinimumHighlightHeight(long j2, int i2);

        private native void native_setMinimumHighlightWidth(long j2, int i2);

        private native void native_setStatusIconSettings(long j2, NativeBarcodePickStatusIconSettings nativeBarcodePickStatusIconSettings);

        private native String native_toJson(long j2);

        @Override // com.scandit.datacapture.barcode.internal.module.pick.ui.NativeBarcodePickViewHighlightStyleCustomView
        public NativeBarcodePickViewHighlightStyle asHighlightStyle() {
            return native_asHighlightStyle(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.ui.NativeBarcodePickViewHighlightStyleCustomView
        public boolean getFitViewsToBarcode() {
            return native_getFitViewsToBarcode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.ui.NativeBarcodePickViewHighlightStyleCustomView
        public int getMinimumHighlightHeight() {
            return native_getMinimumHighlightHeight(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.ui.NativeBarcodePickViewHighlightStyleCustomView
        public int getMinimumHighlightWidth() {
            return native_getMinimumHighlightWidth(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.ui.NativeBarcodePickViewHighlightStyleCustomView
        public NativeBarcodePickStatusIconSettings getStatusIconSettings() {
            return native_getStatusIconSettings(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.ui.NativeBarcodePickViewHighlightStyleCustomView
        public void setFitViewsToBarcode(boolean z2) {
            native_setFitViewsToBarcode(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.ui.NativeBarcodePickViewHighlightStyleCustomView
        public void setMinimumHighlightHeight(int i2) {
            native_setMinimumHighlightHeight(this.nativeRef, i2);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.ui.NativeBarcodePickViewHighlightStyleCustomView
        public void setMinimumHighlightWidth(int i2) {
            native_setMinimumHighlightWidth(this.nativeRef, i2);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.ui.NativeBarcodePickViewHighlightStyleCustomView
        public void setStatusIconSettings(NativeBarcodePickStatusIconSettings nativeBarcodePickStatusIconSettings) {
            native_setStatusIconSettings(this.nativeRef, nativeBarcodePickStatusIconSettings);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.ui.NativeBarcodePickViewHighlightStyleCustomView
        public String toJson() {
            return native_toJson(this.nativeRef);
        }
    }

    public static native NativeBarcodePickViewHighlightStyleCustomView create();

    public abstract NativeBarcodePickViewHighlightStyle asHighlightStyle();

    public abstract boolean getFitViewsToBarcode();

    public abstract int getMinimumHighlightHeight();

    public abstract int getMinimumHighlightWidth();

    public abstract NativeBarcodePickStatusIconSettings getStatusIconSettings();

    public abstract void setFitViewsToBarcode(boolean z2);

    public abstract void setMinimumHighlightHeight(int i2);

    public abstract void setMinimumHighlightWidth(int i2);

    public abstract void setStatusIconSettings(NativeBarcodePickStatusIconSettings nativeBarcodePickStatusIconSettings);

    public abstract String toJson();
}
