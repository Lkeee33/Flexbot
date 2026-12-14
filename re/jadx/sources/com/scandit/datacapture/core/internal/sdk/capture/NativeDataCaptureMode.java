package com.scandit.datacapture.core.internal.sdk.capture;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeDataCaptureMode {

    @DjinniGenerated
    public static final class CppProxy extends NativeDataCaptureMode {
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

        private native boolean native_canCoexistWithMode(long j2, NativeDataCaptureMode nativeDataCaptureMode);

        private native NativeDataCaptureContext native_getContext(long j2);

        private native String native_getSettingsAsJson(long j2, boolean z2);

        private native boolean native_isAttachedToContext(long j2);

        private native boolean native_isEnabled(long j2);

        private native boolean native_isPaused(long j2);

        private native void native_onContextAttached(long j2, NativeDataCaptureContext nativeDataCaptureContext);

        private native void native_onContextDetached(long j2, NativeDataCaptureContext nativeDataCaptureContext);

        private native void native_setEnabled(long j2, boolean z2);

        private native void native_setPaused(long j2, boolean z2);

        @Override // com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureMode
        public boolean canCoexistWithMode(NativeDataCaptureMode nativeDataCaptureMode) {
            return native_canCoexistWithMode(this.nativeRef, nativeDataCaptureMode);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureMode
        public NativeDataCaptureContext getContext() {
            return native_getContext(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureMode
        public String getSettingsAsJson(boolean z2) {
            return native_getSettingsAsJson(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureMode
        public boolean isAttachedToContext() {
            return native_isAttachedToContext(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureMode
        public boolean isEnabled() {
            return native_isEnabled(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureMode
        public boolean isPaused() {
            return native_isPaused(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureMode
        public void onContextAttached(NativeDataCaptureContext nativeDataCaptureContext) {
            native_onContextAttached(this.nativeRef, nativeDataCaptureContext);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureMode
        public void onContextDetached(NativeDataCaptureContext nativeDataCaptureContext) {
            native_onContextDetached(this.nativeRef, nativeDataCaptureContext);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureMode
        public void setEnabled(boolean z2) {
            native_setEnabled(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureMode
        public void setPaused(boolean z2) {
            native_setPaused(this.nativeRef, z2);
        }
    }

    public abstract boolean canCoexistWithMode(NativeDataCaptureMode nativeDataCaptureMode);

    public abstract NativeDataCaptureContext getContext();

    public abstract String getSettingsAsJson(boolean z2);

    public abstract boolean isAttachedToContext();

    public abstract boolean isEnabled();

    public abstract boolean isPaused();

    public abstract void onContextAttached(NativeDataCaptureContext nativeDataCaptureContext);

    public abstract void onContextDetached(NativeDataCaptureContext nativeDataCaptureContext);

    public abstract void setEnabled(boolean z2);

    public abstract void setPaused(boolean z2);
}
