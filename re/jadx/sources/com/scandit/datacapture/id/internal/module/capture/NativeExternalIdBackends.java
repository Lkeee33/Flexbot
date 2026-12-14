package com.scandit.datacapture.id.internal.module.capture;

import com.scandit.datacapture.id.internal.module.NativeIdCaptureBackend;
import com.scandit.datacapture.id.internal.module.iso_mdl.NativeIsoMdlBleBackend;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeExternalIdBackends {

    @DjinniGenerated
    public static final class CppProxy extends NativeExternalIdBackends {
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

        private native NativeIsoMdlBleBackend native_getIsoMdlBleBackend(long j2);

        private native NativeIdCaptureBackend native_getVizBackend(long j2);

        private native void native_setIsoMdlBleBackend(long j2, NativeIsoMdlBleBackend nativeIsoMdlBleBackend);

        private native void native_setVizBackend(long j2, NativeIdCaptureBackend nativeIdCaptureBackend);

        @Override // com.scandit.datacapture.id.internal.module.capture.NativeExternalIdBackends
        public NativeIsoMdlBleBackend getIsoMdlBleBackend() {
            return native_getIsoMdlBleBackend(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.capture.NativeExternalIdBackends
        public NativeIdCaptureBackend getVizBackend() {
            return native_getVizBackend(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.capture.NativeExternalIdBackends
        public void setIsoMdlBleBackend(NativeIsoMdlBleBackend nativeIsoMdlBleBackend) {
            native_setIsoMdlBleBackend(this.nativeRef, nativeIsoMdlBleBackend);
        }

        @Override // com.scandit.datacapture.id.internal.module.capture.NativeExternalIdBackends
        public void setVizBackend(NativeIdCaptureBackend nativeIdCaptureBackend) {
            native_setVizBackend(this.nativeRef, nativeIdCaptureBackend);
        }
    }

    public static native NativeExternalIdBackends create();

    public abstract NativeIsoMdlBleBackend getIsoMdlBleBackend();

    public abstract NativeIdCaptureBackend getVizBackend();

    public abstract void setIsoMdlBleBackend(NativeIsoMdlBleBackend nativeIsoMdlBleBackend);

    public abstract void setVizBackend(NativeIdCaptureBackend nativeIdCaptureBackend);
}
