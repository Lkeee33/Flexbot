package com.scandit.datacapture.barcode.internal.module.pick.capture;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeProductProviderCallback {

    @DjinniGenerated
    public static final class CppProxy extends NativeProductProviderCallback {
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

        private native void native_onData(long j2, ArrayList<NativeProductProviderCallbackItem> arrayList);

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeProductProviderCallback
        public void onData(ArrayList<NativeProductProviderCallbackItem> arrayList) {
            native_onData(this.nativeRef, arrayList);
        }
    }

    public abstract void onData(ArrayList<NativeProductProviderCallbackItem> arrayList);
}
