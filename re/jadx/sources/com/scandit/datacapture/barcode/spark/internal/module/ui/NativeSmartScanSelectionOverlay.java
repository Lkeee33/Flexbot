package com.scandit.datacapture.barcode.spark.internal.module.ui;

import com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScan;
import com.scandit.datacapture.core.internal.sdk.ui.overlay.NativeDataCaptureOverlay;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeSmartScanSelectionOverlay {

    @DjinniGenerated
    public static final class CppProxy extends NativeSmartScanSelectionOverlay {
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

        private native void native_onErrorFeedbackEmitted(long j2, boolean z2);

        @Override // com.scandit.datacapture.barcode.spark.internal.module.ui.NativeSmartScanSelectionOverlay
        public NativeDataCaptureOverlay asDataCaptureOverlay() {
            return native_asDataCaptureOverlay(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.spark.internal.module.ui.NativeSmartScanSelectionOverlay
        public void onErrorFeedbackEmitted(boolean z2) {
            native_onErrorFeedbackEmitted(this.nativeRef, z2);
        }
    }

    public static native NativeSmartScanSelectionOverlay create(NativeSparkScan nativeSparkScan);

    public abstract NativeDataCaptureOverlay asDataCaptureOverlay();

    public abstract void onErrorFeedbackEmitted(boolean z2);
}
