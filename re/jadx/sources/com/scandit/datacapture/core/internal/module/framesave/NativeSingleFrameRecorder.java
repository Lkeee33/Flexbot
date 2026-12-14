package com.scandit.datacapture.core.internal.module.framesave;

import com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureContext;
import com.scandit.datacapture.core.internal.sdk.data.NativeFrameData;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeSingleFrameRecorder {

    @DjinniGenerated
    public static final class CppProxy extends NativeSingleFrameRecorder {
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

        private native void native_saveAsync(long j2, NativeFrameData nativeFrameData, NativeDataCaptureContext nativeDataCaptureContext);

        private native void native_saveAsyncWithPrefix(long j2, String str, NativeFrameData nativeFrameData, NativeDataCaptureContext nativeDataCaptureContext);

        private native void native_waitUntilSavesAreCompleted(long j2);

        @Override // com.scandit.datacapture.core.internal.module.framesave.NativeSingleFrameRecorder
        public void saveAsync(NativeFrameData nativeFrameData, NativeDataCaptureContext nativeDataCaptureContext) {
            native_saveAsync(this.nativeRef, nativeFrameData, nativeDataCaptureContext);
        }

        @Override // com.scandit.datacapture.core.internal.module.framesave.NativeSingleFrameRecorder
        public void saveAsyncWithPrefix(String str, NativeFrameData nativeFrameData, NativeDataCaptureContext nativeDataCaptureContext) {
            native_saveAsyncWithPrefix(this.nativeRef, str, nativeFrameData, nativeDataCaptureContext);
        }

        @Override // com.scandit.datacapture.core.internal.module.framesave.NativeSingleFrameRecorder
        public void waitUntilSavesAreCompleted() {
            native_waitUntilSavesAreCompleted(this.nativeRef);
        }
    }

    public static native NativeSingleFrameRecorder create(String str);

    public abstract void saveAsync(NativeFrameData nativeFrameData, NativeDataCaptureContext nativeDataCaptureContext);

    public abstract void saveAsyncWithPrefix(String str, NativeFrameData nativeFrameData, NativeDataCaptureContext nativeDataCaptureContext);

    public abstract void waitUntilSavesAreCompleted();
}
