package com.scandit.datacapture.barcode.internal.module.pick.ui;

import com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePickState;
import com.scandit.datacapture.core.internal.sdk.ui.style.NativeBrush;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodePickViewHighlightStyleDefaults {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodePickViewHighlightStyleDefaults {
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
    }

    public static native NativeBrush brushForPickState(NativeBarcodePickState nativeBarcodePickState, NativeBarcodePickViewHighlightType nativeBarcodePickViewHighlightType);

    public static native boolean fitViewsToBarcode();

    public static native int minimumHighlightHeight();

    public static native int minimumHighlightWidth();
}
