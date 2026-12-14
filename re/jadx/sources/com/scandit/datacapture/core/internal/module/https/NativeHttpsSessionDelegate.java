package com.scandit.datacapture.core.internal.module.https;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeHttpsSessionDelegate {

    @DjinniGenerated
    public static final class CppProxy extends NativeHttpsSessionDelegate {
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

        private native void native_didComplete(long j2, NativeHttpsSession nativeHttpsSession, NativeHttpsTask nativeHttpsTask);

        @Override // com.scandit.datacapture.core.internal.module.https.NativeHttpsSessionDelegate
        public void didComplete(NativeHttpsSession nativeHttpsSession, NativeHttpsTask nativeHttpsTask) {
            native_didComplete(this.nativeRef, nativeHttpsSession, nativeHttpsTask);
        }
    }

    public abstract void didComplete(NativeHttpsSession nativeHttpsSession, NativeHttpsTask nativeHttpsTask);
}
