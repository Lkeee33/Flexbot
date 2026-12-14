package com.scandit.datacapture.barcode.spark.internal.module.capture;

import com.scandit.datacapture.barcode.spark.ui.SparkScanPreviewBehavior;
import com.scandit.datacapture.barcode.spark.ui.SparkScanScanningBehavior;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeSparkScanScanningMode {

    @DjinniGenerated
    public static final class CppProxy extends NativeSparkScanScanningMode {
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

        private native SparkScanPreviewBehavior native_getPreviewBehavior(long j2);

        private native SparkScanScanningBehavior native_getScanningBehavior(long j2);

        private native NativeSparkScanScanningModeType native_getType(long j2);

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanScanningMode
        public SparkScanPreviewBehavior getPreviewBehavior() {
            return native_getPreviewBehavior(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanScanningMode
        public SparkScanScanningBehavior getScanningBehavior() {
            return native_getScanningBehavior(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanScanningMode
        public NativeSparkScanScanningModeType getType() {
            return native_getType(this.nativeRef);
        }
    }

    public abstract SparkScanPreviewBehavior getPreviewBehavior();

    public abstract SparkScanScanningBehavior getScanningBehavior();

    public abstract NativeSparkScanScanningModeType getType();
}
