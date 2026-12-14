package com.scandit.datacapture.id.internal.module.verification;

import com.scandit.datacapture.id.verification.aamvabarcode.AamvaBarcodeVerificationStatus;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeAamvaBarcodeVerifierResult {

    @DjinniGenerated
    public static final class CppProxy extends NativeAamvaBarcodeVerifierResult {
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

        private native boolean native_allChecksPassed(long j2);

        private native String native_getServerResponseJson(long j2);

        private native AamvaBarcodeVerificationStatus native_getVerificationStatus(long j2);

        private native String native_toJson(long j2);

        @Override // com.scandit.datacapture.id.internal.module.verification.NativeAamvaBarcodeVerifierResult
        public boolean allChecksPassed() {
            return native_allChecksPassed(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.verification.NativeAamvaBarcodeVerifierResult
        public String getServerResponseJson() {
            return native_getServerResponseJson(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.verification.NativeAamvaBarcodeVerifierResult
        public AamvaBarcodeVerificationStatus getVerificationStatus() {
            return native_getVerificationStatus(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.verification.NativeAamvaBarcodeVerifierResult
        public String toJson() {
            return native_toJson(this.nativeRef);
        }
    }

    public static native NativeAamvaBarcodeVerifierResult create(AamvaBarcodeVerificationStatus aamvaBarcodeVerificationStatus);

    public abstract boolean allChecksPassed();

    public abstract String getServerResponseJson();

    public abstract AamvaBarcodeVerificationStatus getVerificationStatus();

    public abstract String toJson();
}
