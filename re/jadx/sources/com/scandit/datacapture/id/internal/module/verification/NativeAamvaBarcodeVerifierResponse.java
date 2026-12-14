package com.scandit.datacapture.id.internal.module.verification;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeAamvaBarcodeVerifierResponse {

    @DjinniGenerated
    public static final class CppProxy extends NativeAamvaBarcodeVerifierResponse {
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

        private native NativeAamvaBarcodeVerifierError native_getError(long j2);

        private native NativeAamvaBarcodeVerifierResult native_getResult(long j2);

        private native boolean native_isSuccess(long j2);

        @Override // com.scandit.datacapture.id.internal.module.verification.NativeAamvaBarcodeVerifierResponse
        public NativeAamvaBarcodeVerifierError getError() {
            return native_getError(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.verification.NativeAamvaBarcodeVerifierResponse
        public NativeAamvaBarcodeVerifierResult getResult() {
            return native_getResult(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.verification.NativeAamvaBarcodeVerifierResponse
        public boolean isSuccess() {
            return native_isSuccess(this.nativeRef);
        }
    }

    public abstract NativeAamvaBarcodeVerifierError getError();

    public abstract NativeAamvaBarcodeVerifierResult getResult();

    public abstract boolean isSuccess();
}
