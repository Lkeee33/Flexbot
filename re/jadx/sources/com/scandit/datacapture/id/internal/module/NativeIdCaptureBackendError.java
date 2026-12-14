package com.scandit.datacapture.id.internal.module;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeIdCaptureBackendError {

    @DjinniGenerated
    public static final class CppProxy extends NativeIdCaptureBackendError {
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

        private native String native_getMessage(long j2);

        private native NativeIdCaptureBackendErrorType native_getType(long j2);

        @Override // com.scandit.datacapture.id.internal.module.NativeIdCaptureBackendError
        public String getMessage() {
            return native_getMessage(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.NativeIdCaptureBackendError
        public NativeIdCaptureBackendErrorType getType() {
            return native_getType(this.nativeRef);
        }
    }

    public static native NativeIdCaptureBackendError create(NativeIdCaptureBackendErrorType nativeIdCaptureBackendErrorType, String str);

    public abstract String getMessage();

    public abstract NativeIdCaptureBackendErrorType getType();
}
