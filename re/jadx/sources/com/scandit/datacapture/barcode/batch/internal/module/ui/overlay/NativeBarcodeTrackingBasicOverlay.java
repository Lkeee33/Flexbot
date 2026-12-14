package com.scandit.datacapture.barcode.batch.internal.module.ui.overlay;

import com.scandit.datacapture.barcode.batch.internal.module.capture.NativeBarcodeTracking;
import com.scandit.datacapture.barcode.batch.internal.module.data.NativeTrackedBarcode;
import com.scandit.datacapture.core.internal.sdk.ui.overlay.NativeDataCaptureOverlay;
import com.scandit.datacapture.core.internal.sdk.ui.overlay.NativeProfilingOverlay;
import com.scandit.datacapture.core.internal.sdk.ui.style.NativeBrush;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeTrackingBasicOverlay {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodeTrackingBasicOverlay {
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

        private native NativeDataCaptureOverlay native_asDataCaptureOverlay(long j2);

        private native void native_clearTrackedBarcodeBrushes(long j2);

        private native boolean native_getBoolProperty(long j2, String str);

        private native NativeBrush native_getDefaultBrush(long j2);

        private native NativeBarcodeTrackingBasicOverlayListener native_getListener(long j2);

        private native boolean native_getShouldShowScanAreaGuides(long j2);

        private native NativeBarcodeTrackingBasicOverlayStyle native_getStyle(long j2);

        private native void native_setBoolProperty(long j2, String str, boolean z2);

        private native void native_setDefaultBrush(long j2, NativeBrush nativeBrush);

        private native void native_setListener(long j2, NativeBarcodeTrackingBasicOverlayListener nativeBarcodeTrackingBasicOverlayListener);

        private native void native_setProfilingOverlay(long j2, NativeProfilingOverlay nativeProfilingOverlay);

        private native void native_setShouldShowScanAreaGuides(long j2, boolean z2);

        private native void native_setTrackedBarcodeBrush(long j2, NativeTrackedBarcode nativeTrackedBarcode, NativeBrush nativeBrush);

        @Override // com.scandit.datacapture.barcode.batch.internal.module.ui.overlay.NativeBarcodeTrackingBasicOverlay
        public NativeDataCaptureOverlay asDataCaptureOverlay() {
            return native_asDataCaptureOverlay(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.batch.internal.module.ui.overlay.NativeBarcodeTrackingBasicOverlay
        public void clearTrackedBarcodeBrushes() {
            native_clearTrackedBarcodeBrushes(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.batch.internal.module.ui.overlay.NativeBarcodeTrackingBasicOverlay
        public boolean getBoolProperty(String str) {
            return native_getBoolProperty(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.barcode.batch.internal.module.ui.overlay.NativeBarcodeTrackingBasicOverlay
        public NativeBrush getDefaultBrush() {
            return native_getDefaultBrush(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.batch.internal.module.ui.overlay.NativeBarcodeTrackingBasicOverlay
        public NativeBarcodeTrackingBasicOverlayListener getListener() {
            return native_getListener(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.batch.internal.module.ui.overlay.NativeBarcodeTrackingBasicOverlay
        public boolean getShouldShowScanAreaGuides() {
            return native_getShouldShowScanAreaGuides(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.batch.internal.module.ui.overlay.NativeBarcodeTrackingBasicOverlay
        public NativeBarcodeTrackingBasicOverlayStyle getStyle() {
            return native_getStyle(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.batch.internal.module.ui.overlay.NativeBarcodeTrackingBasicOverlay
        public void setBoolProperty(String str, boolean z2) {
            native_setBoolProperty(this.nativeRef, str, z2);
        }

        @Override // com.scandit.datacapture.barcode.batch.internal.module.ui.overlay.NativeBarcodeTrackingBasicOverlay
        public void setDefaultBrush(NativeBrush nativeBrush) {
            native_setDefaultBrush(this.nativeRef, nativeBrush);
        }

        @Override // com.scandit.datacapture.barcode.batch.internal.module.ui.overlay.NativeBarcodeTrackingBasicOverlay
        public void setListener(NativeBarcodeTrackingBasicOverlayListener nativeBarcodeTrackingBasicOverlayListener) {
            native_setListener(this.nativeRef, nativeBarcodeTrackingBasicOverlayListener);
        }

        @Override // com.scandit.datacapture.barcode.batch.internal.module.ui.overlay.NativeBarcodeTrackingBasicOverlay
        public void setProfilingOverlay(NativeProfilingOverlay nativeProfilingOverlay) {
            native_setProfilingOverlay(this.nativeRef, nativeProfilingOverlay);
        }

        @Override // com.scandit.datacapture.barcode.batch.internal.module.ui.overlay.NativeBarcodeTrackingBasicOverlay
        public void setShouldShowScanAreaGuides(boolean z2) {
            native_setShouldShowScanAreaGuides(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.barcode.batch.internal.module.ui.overlay.NativeBarcodeTrackingBasicOverlay
        public void setTrackedBarcodeBrush(NativeTrackedBarcode nativeTrackedBarcode, NativeBrush nativeBrush) {
            native_setTrackedBarcodeBrush(this.nativeRef, nativeTrackedBarcode, nativeBrush);
        }
    }

    public static native NativeBarcodeTrackingBasicOverlay create(NativeBarcodeTracking nativeBarcodeTracking, NativeBarcodeTrackingBasicOverlayStyle nativeBarcodeTrackingBasicOverlayStyle);

    public static native NativeBarcodeTrackingBasicOverlay createWithDefaultStyle(NativeBarcodeTracking nativeBarcodeTracking);

    public static native NativeBrush defaultBrush();

    public static native NativeBrush getDefaultBrushForStyle(NativeBarcodeTrackingBasicOverlayStyle nativeBarcodeTrackingBasicOverlayStyle);

    public abstract NativeDataCaptureOverlay asDataCaptureOverlay();

    public abstract void clearTrackedBarcodeBrushes();

    public abstract boolean getBoolProperty(String str);

    public abstract NativeBrush getDefaultBrush();

    public abstract NativeBarcodeTrackingBasicOverlayListener getListener();

    public abstract boolean getShouldShowScanAreaGuides();

    public abstract NativeBarcodeTrackingBasicOverlayStyle getStyle();

    public abstract void setBoolProperty(String str, boolean z2);

    public abstract void setDefaultBrush(NativeBrush nativeBrush);

    public abstract void setListener(NativeBarcodeTrackingBasicOverlayListener nativeBarcodeTrackingBasicOverlayListener);

    public abstract void setProfilingOverlay(NativeProfilingOverlay nativeProfilingOverlay);

    public abstract void setShouldShowScanAreaGuides(boolean z2);

    public abstract void setTrackedBarcodeBrush(NativeTrackedBarcode nativeTrackedBarcode, NativeBrush nativeBrush);
}
