package com.scandit.datacapture.core.internal.module.source;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeAbstractCamera {

    @DjinniGenerated
    public static final class CppProxy extends NativeAbstractCamera {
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

        private native NativeFrameSource native_asFrameSource(long j2);

        private native void native_flushPendingTasks(long j2);

        @Override // com.scandit.datacapture.core.internal.module.source.NativeAbstractCamera
        public NativeFrameSource asFrameSource() {
            return native_asFrameSource(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.module.source.NativeAbstractCamera
        public void flushPendingTasks() {
            native_flushPendingTasks(this.nativeRef);
        }
    }

    public abstract NativeFrameSource asFrameSource();

    public abstract void flushPendingTasks();
}
