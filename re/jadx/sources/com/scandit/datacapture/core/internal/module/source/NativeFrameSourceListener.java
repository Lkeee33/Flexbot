package com.scandit.datacapture.core.internal.module.source;

import com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureContext;
import com.scandit.datacapture.core.internal.sdk.data.NativeFrameData;
import com.scandit.datacapture.core.source.FrameSourceState;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeFrameSourceListener {

    @DjinniGenerated
    public static final class CppProxy extends NativeFrameSourceListener {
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

        private native void native_onDataCaptureContextAttached(long j2, NativeDataCaptureContext nativeDataCaptureContext);

        private native void native_onDataCaptureContextDetached(long j2, NativeDataCaptureContext nativeDataCaptureContext);

        private native void native_onFrameOutputAndroid(long j2, NativeFrameSource nativeFrameSource, NativeFrameData nativeFrameData);

        private native void native_onObservationStarted(long j2, NativeFrameSource nativeFrameSource);

        private native void native_onObservationStopped(long j2, NativeFrameSource nativeFrameSource);

        private native void native_onStateChanged(long j2, NativeFrameSource nativeFrameSource, FrameSourceState frameSourceState);

        @Override // com.scandit.datacapture.core.internal.module.source.NativeFrameSourceListener
        public void onDataCaptureContextAttached(NativeDataCaptureContext nativeDataCaptureContext) {
            native_onDataCaptureContextAttached(this.nativeRef, nativeDataCaptureContext);
        }

        @Override // com.scandit.datacapture.core.internal.module.source.NativeFrameSourceListener
        public void onDataCaptureContextDetached(NativeDataCaptureContext nativeDataCaptureContext) {
            native_onDataCaptureContextDetached(this.nativeRef, nativeDataCaptureContext);
        }

        @Override // com.scandit.datacapture.core.internal.module.source.NativeFrameSourceListener
        public void onFrameOutputAndroid(NativeFrameSource nativeFrameSource, NativeFrameData nativeFrameData) {
            native_onFrameOutputAndroid(this.nativeRef, nativeFrameSource, nativeFrameData);
        }

        @Override // com.scandit.datacapture.core.internal.module.source.NativeFrameSourceListener
        public void onObservationStarted(NativeFrameSource nativeFrameSource) {
            native_onObservationStarted(this.nativeRef, nativeFrameSource);
        }

        @Override // com.scandit.datacapture.core.internal.module.source.NativeFrameSourceListener
        public void onObservationStopped(NativeFrameSource nativeFrameSource) {
            native_onObservationStopped(this.nativeRef, nativeFrameSource);
        }

        @Override // com.scandit.datacapture.core.internal.module.source.NativeFrameSourceListener
        public void onStateChanged(NativeFrameSource nativeFrameSource, FrameSourceState frameSourceState) {
            native_onStateChanged(this.nativeRef, nativeFrameSource, frameSourceState);
        }
    }

    public abstract void onDataCaptureContextAttached(NativeDataCaptureContext nativeDataCaptureContext);

    public abstract void onDataCaptureContextDetached(NativeDataCaptureContext nativeDataCaptureContext);

    public abstract void onFrameOutputAndroid(NativeFrameSource nativeFrameSource, NativeFrameData nativeFrameData);

    public abstract void onObservationStarted(NativeFrameSource nativeFrameSource);

    public abstract void onObservationStopped(NativeFrameSource nativeFrameSource);

    public abstract void onStateChanged(NativeFrameSource nativeFrameSource, FrameSourceState frameSourceState);
}
