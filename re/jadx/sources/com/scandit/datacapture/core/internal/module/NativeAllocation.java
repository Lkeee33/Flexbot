package com.scandit.datacapture.core.internal.module;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeAllocation {

    @DjinniGenerated
    public static final class CppProxy extends NativeAllocation {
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

        private native ByteBuffer native_getBuffer(long j2);

        private native void native_release(long j2);

        @Override // com.scandit.datacapture.core.internal.module.NativeAllocation
        public ByteBuffer getBuffer() {
            return native_getBuffer(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.module.NativeAllocation
        public void release() {
            native_release(this.nativeRef);
        }
    }

    public static native NativeAllocation allocate(int i2);

    public abstract ByteBuffer getBuffer();

    public abstract void release();
}
