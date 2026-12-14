package com.scandit.datacapture.id.internal.module.verification;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeAamvaBarcodeVerifierFuture {

    @DjinniGenerated
    public static final class CppProxy extends NativeAamvaBarcodeVerifierFuture {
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

        private native void native_then(long j2, NativeAamvaBarcodeVerifierCallable nativeAamvaBarcodeVerifierCallable);

        @Override // com.scandit.datacapture.id.internal.module.verification.NativeAamvaBarcodeVerifierFuture
        public void then(NativeAamvaBarcodeVerifierCallable nativeAamvaBarcodeVerifierCallable) {
            native_then(this.nativeRef, nativeAamvaBarcodeVerifierCallable);
        }
    }

    public abstract void then(NativeAamvaBarcodeVerifierCallable nativeAamvaBarcodeVerifierCallable);
}
