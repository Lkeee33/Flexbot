package com.scandit.datacapture.barcode.spark.internal.module.capture;

import com.scandit.datacapture.barcode.internal.sdk.data.NativeBarcode;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeSparkScanSession {

    @DjinniGenerated
    public static final class CppProxy extends NativeSparkScanSession {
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

        private native void native_clear(long j2);

        private native long native_getFrameSeqIdAndroid(long j2);

        private native NativeBarcode native_getNewlyRecognizedBarcode(long j2);

        private native String native_toJson(long j2);

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanSession
        public void clear() {
            native_clear(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanSession
        public long getFrameSeqIdAndroid() {
            return native_getFrameSeqIdAndroid(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanSession
        public NativeBarcode getNewlyRecognizedBarcode() {
            return native_getNewlyRecognizedBarcode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanSession
        public String toJson() {
            return native_toJson(this.nativeRef);
        }
    }

    public abstract void clear();

    public abstract long getFrameSeqIdAndroid();

    public abstract NativeBarcode getNewlyRecognizedBarcode();

    public abstract String toJson();
}
