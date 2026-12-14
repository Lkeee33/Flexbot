package com.scandit.datacapture.id.internal.module.verification;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeVerificationResult {

    @DjinniGenerated
    public static final class CppProxy extends NativeVerificationResult {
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

        private native NativeAamvaBarcodeVerifierResult native_getAamvaBarcodeVerification(long j2);

        private native NativeDataConsistencyResult native_getDataConsistencyResult(long j2);

        private native String native_toJson(long j2);

        @Override // com.scandit.datacapture.id.internal.module.verification.NativeVerificationResult
        public NativeAamvaBarcodeVerifierResult getAamvaBarcodeVerification() {
            return native_getAamvaBarcodeVerification(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.verification.NativeVerificationResult
        public NativeDataConsistencyResult getDataConsistencyResult() {
            return native_getDataConsistencyResult(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.verification.NativeVerificationResult
        public String toJson() {
            return native_toJson(this.nativeRef);
        }
    }

    public abstract NativeAamvaBarcodeVerifierResult getAamvaBarcodeVerification();

    public abstract NativeDataConsistencyResult getDataConsistencyResult();

    public abstract String toJson();
}
