package com.scandit.datacapture.barcode.internal.module.ar.ui;

import com.scandit.datacapture.core.internal.sdk.json.NativeJsonValue;
import com.scandit.datacapture.core.source.CameraPosition;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeArViewSettings {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodeArViewSettings {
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

        private native CameraPosition native_getCameraPosition(long j2);

        private native boolean native_getHapticEnabled(long j2);

        private native boolean native_getSoundEnabled(long j2);

        private native void native_setCameraPosition(long j2, CameraPosition cameraPosition);

        private native void native_setHapticEnabled(long j2, boolean z2);

        private native void native_setSoundEnabled(long j2, boolean z2);

        private native void native_updateFromJson(long j2, NativeJsonValue nativeJsonValue);

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArViewSettings
        public CameraPosition getCameraPosition() {
            return native_getCameraPosition(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArViewSettings
        public boolean getHapticEnabled() {
            return native_getHapticEnabled(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArViewSettings
        public boolean getSoundEnabled() {
            return native_getSoundEnabled(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArViewSettings
        public void setCameraPosition(CameraPosition cameraPosition) {
            native_setCameraPosition(this.nativeRef, cameraPosition);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArViewSettings
        public void setHapticEnabled(boolean z2) {
            native_setHapticEnabled(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArViewSettings
        public void setSoundEnabled(boolean z2) {
            native_setSoundEnabled(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArViewSettings
        public void updateFromJson(NativeJsonValue nativeJsonValue) {
            native_updateFromJson(this.nativeRef, nativeJsonValue);
        }
    }

    public static native NativeBarcodeArViewSettings create();

    public static native NativeBarcodeArViewSettings fromJson(NativeJsonValue nativeJsonValue);

    public abstract CameraPosition getCameraPosition();

    public abstract boolean getHapticEnabled();

    public abstract boolean getSoundEnabled();

    public abstract void setCameraPosition(CameraPosition cameraPosition);

    public abstract void setHapticEnabled(boolean z2);

    public abstract void setSoundEnabled(boolean z2);

    public abstract void updateFromJson(NativeJsonValue nativeJsonValue);
}
