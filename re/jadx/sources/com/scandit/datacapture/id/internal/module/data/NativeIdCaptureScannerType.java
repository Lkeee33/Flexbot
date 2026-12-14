package com.scandit.datacapture.id.internal.module.data;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeIdCaptureScannerType {

    @DjinniGenerated
    public static final class CppProxy extends NativeIdCaptureScannerType {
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

        private native boolean native_isBarcodeEnabled(long j2);

        private native boolean native_isFull(long j2);

        private native boolean native_isMrzEnabled(long j2);

        private native boolean native_isVizEnabled(long j2);

        @Override // com.scandit.datacapture.id.internal.module.data.NativeIdCaptureScannerType
        public boolean isBarcodeEnabled() {
            return native_isBarcodeEnabled(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeIdCaptureScannerType
        public boolean isFull() {
            return native_isFull(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeIdCaptureScannerType
        public boolean isMrzEnabled() {
            return native_isMrzEnabled(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeIdCaptureScannerType
        public boolean isVizEnabled() {
            return native_isVizEnabled(this.nativeRef);
        }
    }

    public static native NativeIdCaptureScannerType full();

    public static native NativeIdCaptureScannerType simple(NativeIdCaptureScannerTypeOptions nativeIdCaptureScannerTypeOptions);

    public abstract boolean isBarcodeEnabled();

    public abstract boolean isFull();

    public abstract boolean isMrzEnabled();

    public abstract boolean isVizEnabled();
}
