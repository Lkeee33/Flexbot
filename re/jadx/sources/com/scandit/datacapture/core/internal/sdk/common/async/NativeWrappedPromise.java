package com.scandit.datacapture.core.internal.sdk.common.async;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeWrappedPromise {

    @DjinniGenerated
    public static final class CppProxy extends NativeWrappedPromise {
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

        private native boolean native_hasValue(long j2);

        private native void native_setDone(long j2);

        private native void native_setError(long j2);

        @Override // com.scandit.datacapture.core.internal.sdk.common.async.NativeWrappedPromise
        public boolean hasValue() {
            return native_hasValue(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.common.async.NativeWrappedPromise
        public void setDone() {
            native_setDone(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.common.async.NativeWrappedPromise
        public void setError() {
            native_setError(this.nativeRef);
        }
    }

    public abstract boolean hasValue();

    public abstract void setDone();

    public abstract void setError();
}
