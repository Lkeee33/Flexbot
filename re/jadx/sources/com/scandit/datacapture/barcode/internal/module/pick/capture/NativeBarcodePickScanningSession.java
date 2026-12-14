package com.scandit.datacapture.barcode.internal.module.pick.capture;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodePickScanningSession {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodePickScanningSession {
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

        private native HashSet<String> native_getPickedObjects(long j2);

        private native HashSet<String> native_getScannedObjects(long j2);

        private native String native_toJson(long j2);

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePickScanningSession
        public HashSet<String> getPickedObjects() {
            return native_getPickedObjects(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePickScanningSession
        public HashSet<String> getScannedObjects() {
            return native_getScannedObjects(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePickScanningSession
        public String toJson() {
            return native_toJson(this.nativeRef);
        }
    }

    public abstract HashSet<String> getPickedObjects();

    public abstract HashSet<String> getScannedObjects();

    public abstract String toJson();
}
