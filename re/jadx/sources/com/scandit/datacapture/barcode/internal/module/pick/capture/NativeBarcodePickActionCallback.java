package com.scandit.datacapture.barcode.internal.module.pick.capture;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodePickActionCallback {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodePickActionCallback {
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

        private native void native_onResponse(long j2, String str, boolean z2);

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePickActionCallback
        public void onResponse(String str, boolean z2) {
            native_onResponse(this.nativeRef, str, z2);
        }
    }

    public abstract void onResponse(String str, boolean z2);
}
