package com.scandit.datacapture.id.internal.module.verification;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeAamvaBarcodeVerifierError {

    @DjinniGenerated
    public static final class CppProxy extends NativeAamvaBarcodeVerifierError {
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

        private native String native_getError(long j2);

        private native String native_getServerResponseJson(long j2);

        @Override // com.scandit.datacapture.id.internal.module.verification.NativeAamvaBarcodeVerifierError
        public String getError() {
            return native_getError(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.verification.NativeAamvaBarcodeVerifierError
        public String getServerResponseJson() {
            return native_getServerResponseJson(this.nativeRef);
        }
    }

    public static native NativeAamvaBarcodeVerifierError create(String str);

    public abstract String getError();

    public abstract String getServerResponseJson();
}
