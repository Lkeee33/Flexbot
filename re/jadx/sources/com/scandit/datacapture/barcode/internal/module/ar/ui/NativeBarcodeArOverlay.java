package com.scandit.datacapture.barcode.internal.module.ar.ui;

import com.scandit.datacapture.core.common.geometry.Quadrilateral;
import com.scandit.datacapture.core.internal.sdk.ui.overlay.NativeDataCaptureOverlay;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeArOverlay {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodeArOverlay {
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

        private native NativeBarcodeArAnnotationVariation native_getAnnotationVariationForQuadPxSize(long j2, Quadrilateral quadrilateral, float f2);

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArOverlay
        public NativeDataCaptureOverlay asDataCaptureOverlay() {
            return native_asDataCaptureOverlay(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArOverlay
        public NativeBarcodeArAnnotationVariation getAnnotationVariationForQuadPxSize(Quadrilateral quadrilateral, float f2) {
            return native_getAnnotationVariationForQuadPxSize(this.nativeRef, quadrilateral, f2);
        }
    }

    public static native NativeBarcodeArOverlay create();

    public abstract NativeDataCaptureOverlay asDataCaptureOverlay();

    public abstract NativeBarcodeArAnnotationVariation getAnnotationVariationForQuadPxSize(Quadrilateral quadrilateral, float f2);
}
