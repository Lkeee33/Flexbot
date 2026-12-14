package com.scandit.datacapture.id.internal.module.capture;

import com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureContext;
import com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureMode;
import com.scandit.datacapture.id.internal.module.settings.NativeIdCaptureSettings;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeIdCapture {

    @DjinniGenerated
    public static final class CppProxy extends NativeIdCapture {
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

        private native void native_addListenerAsync(long j2, NativeIdCaptureListener nativeIdCaptureListener);

        private native void native_applySettings(long j2, NativeIdCaptureSettings nativeIdCaptureSettings, NativeExternalIdBackends nativeExternalIdBackends);

        private native NativeDataCaptureMode native_asDataCaptureMode(long j2);

        private native NativeDataCaptureContext native_getContext(long j2);

        private native String native_getExternalTransactionId(long j2);

        private native boolean native_isAttachedToContext(long j2);

        private native boolean native_isEnabled(long j2);

        private native void native_removeListenerAsync(long j2, NativeIdCaptureListener nativeIdCaptureListener);

        private native void native_reset(long j2);

        private native void native_setEnabled(long j2, boolean z2);

        private native void native_setExternalTransactionId(long j2, String str);

        private native void native_setFeedback(long j2, NativeIdCaptureFeedback nativeIdCaptureFeedback);

        @Override // com.scandit.datacapture.id.internal.module.capture.NativeIdCapture
        public void addListenerAsync(NativeIdCaptureListener nativeIdCaptureListener) {
            native_addListenerAsync(this.nativeRef, nativeIdCaptureListener);
        }

        @Override // com.scandit.datacapture.id.internal.module.capture.NativeIdCapture
        public void applySettings(NativeIdCaptureSettings nativeIdCaptureSettings, NativeExternalIdBackends nativeExternalIdBackends) {
            native_applySettings(this.nativeRef, nativeIdCaptureSettings, nativeExternalIdBackends);
        }

        @Override // com.scandit.datacapture.id.internal.module.capture.NativeIdCapture
        public NativeDataCaptureMode asDataCaptureMode() {
            return native_asDataCaptureMode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.capture.NativeIdCapture
        public NativeDataCaptureContext getContext() {
            return native_getContext(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.capture.NativeIdCapture
        public String getExternalTransactionId() {
            return native_getExternalTransactionId(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.capture.NativeIdCapture
        public boolean isAttachedToContext() {
            return native_isAttachedToContext(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.capture.NativeIdCapture
        public boolean isEnabled() {
            return native_isEnabled(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.capture.NativeIdCapture
        public void removeListenerAsync(NativeIdCaptureListener nativeIdCaptureListener) {
            native_removeListenerAsync(this.nativeRef, nativeIdCaptureListener);
        }

        @Override // com.scandit.datacapture.id.internal.module.capture.NativeIdCapture
        public void reset() {
            native_reset(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.capture.NativeIdCapture
        public void setEnabled(boolean z2) {
            native_setEnabled(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.id.internal.module.capture.NativeIdCapture
        public void setExternalTransactionId(String str) {
            native_setExternalTransactionId(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.capture.NativeIdCapture
        public void setFeedback(NativeIdCaptureFeedback nativeIdCaptureFeedback) {
            native_setFeedback(this.nativeRef, nativeIdCaptureFeedback);
        }
    }

    public abstract void addListenerAsync(NativeIdCaptureListener nativeIdCaptureListener);

    public abstract void applySettings(NativeIdCaptureSettings nativeIdCaptureSettings, NativeExternalIdBackends nativeExternalIdBackends);

    public abstract NativeDataCaptureMode asDataCaptureMode();

    public abstract NativeDataCaptureContext getContext();

    public abstract String getExternalTransactionId();

    public abstract boolean isAttachedToContext();

    public abstract boolean isEnabled();

    public abstract void removeListenerAsync(NativeIdCaptureListener nativeIdCaptureListener);

    public abstract void reset();

    public abstract void setEnabled(boolean z2);

    public abstract void setExternalTransactionId(String str);

    public abstract void setFeedback(NativeIdCaptureFeedback nativeIdCaptureFeedback);
}
