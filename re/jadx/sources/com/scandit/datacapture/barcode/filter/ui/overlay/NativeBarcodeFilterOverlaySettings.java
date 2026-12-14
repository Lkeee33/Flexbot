package com.scandit.datacapture.barcode.filter.ui.overlay;

import com.scandit.datacapture.core.internal.sdk.ui.style.NativeBrush;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeFilterOverlaySettings {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodeFilterOverlaySettings {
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

        private native NativeBrush native_getBrush(long j2);

        private native NativeBarcodeFilterHighlightType native_getOverlayType(long j2);

        private native void native_setBarcodeFilterHighlightType(long j2, NativeBarcodeFilterHighlightType nativeBarcodeFilterHighlightType);

        private native void native_setBrush(long j2, NativeBrush nativeBrush);

        @Override // com.scandit.datacapture.barcode.filter.ui.overlay.NativeBarcodeFilterOverlaySettings
        public NativeBrush getBrush() {
            return native_getBrush(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.filter.ui.overlay.NativeBarcodeFilterOverlaySettings
        public NativeBarcodeFilterHighlightType getOverlayType() {
            return native_getOverlayType(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.filter.ui.overlay.NativeBarcodeFilterOverlaySettings
        public void setBarcodeFilterHighlightType(NativeBarcodeFilterHighlightType nativeBarcodeFilterHighlightType) {
            native_setBarcodeFilterHighlightType(this.nativeRef, nativeBarcodeFilterHighlightType);
        }

        @Override // com.scandit.datacapture.barcode.filter.ui.overlay.NativeBarcodeFilterOverlaySettings
        public void setBrush(NativeBrush nativeBrush) {
            native_setBrush(this.nativeRef, nativeBrush);
        }
    }

    public static native NativeBarcodeFilterOverlaySettings create();

    public abstract NativeBrush getBrush();

    public abstract NativeBarcodeFilterHighlightType getOverlayType();

    public abstract void setBarcodeFilterHighlightType(NativeBarcodeFilterHighlightType nativeBarcodeFilterHighlightType);

    public abstract void setBrush(NativeBrush nativeBrush);
}
