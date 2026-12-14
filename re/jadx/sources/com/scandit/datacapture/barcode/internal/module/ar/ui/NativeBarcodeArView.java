package com.scandit.datacapture.barcode.internal.module.ar.ui;

import com.scandit.datacapture.core.common.geometry.Anchor;
import com.scandit.datacapture.core.internal.sdk.json.NativeJsonValue;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeArView {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodeArView {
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

        private native Anchor native_getCameraSwitchControlPosition(long j2);

        private native boolean native_getShouldShowCameraSwitchControl(long j2);

        private native boolean native_getShouldShowTorchControl(long j2);

        private native boolean native_getShouldShowZoomControl(long j2);

        private native Anchor native_getTorchControlPosition(long j2);

        private native Anchor native_getZoomControlPosition(long j2);

        private native void native_setCameraSwitchControlPosition(long j2, Anchor anchor);

        private native void native_setShouldShowCameraSwitchControl(long j2, boolean z2);

        private native void native_setShouldShowTorchControl(long j2, boolean z2);

        private native void native_setShouldShowZoomControl(long j2, boolean z2);

        private native void native_setTorchControlPosition(long j2, Anchor anchor);

        private native void native_setZoomControlPosition(long j2, Anchor anchor);

        private native void native_updateFromJson(long j2, NativeJsonValue nativeJsonValue);

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArView
        public Anchor getCameraSwitchControlPosition() {
            return native_getCameraSwitchControlPosition(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArView
        public boolean getShouldShowCameraSwitchControl() {
            return native_getShouldShowCameraSwitchControl(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArView
        public boolean getShouldShowTorchControl() {
            return native_getShouldShowTorchControl(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArView
        public boolean getShouldShowZoomControl() {
            return native_getShouldShowZoomControl(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArView
        public Anchor getTorchControlPosition() {
            return native_getTorchControlPosition(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArView
        public Anchor getZoomControlPosition() {
            return native_getZoomControlPosition(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArView
        public void setCameraSwitchControlPosition(Anchor anchor) {
            native_setCameraSwitchControlPosition(this.nativeRef, anchor);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArView
        public void setShouldShowCameraSwitchControl(boolean z2) {
            native_setShouldShowCameraSwitchControl(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArView
        public void setShouldShowTorchControl(boolean z2) {
            native_setShouldShowTorchControl(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArView
        public void setShouldShowZoomControl(boolean z2) {
            native_setShouldShowZoomControl(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArView
        public void setTorchControlPosition(Anchor anchor) {
            native_setTorchControlPosition(this.nativeRef, anchor);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArView
        public void setZoomControlPosition(Anchor anchor) {
            native_setZoomControlPosition(this.nativeRef, anchor);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArView
        public void updateFromJson(NativeJsonValue nativeJsonValue) {
            native_updateFromJson(this.nativeRef, nativeJsonValue);
        }
    }

    public static native NativeBarcodeArView create();

    public static native NativeBarcodeArView fromJson(NativeJsonValue nativeJsonValue);

    public abstract Anchor getCameraSwitchControlPosition();

    public abstract boolean getShouldShowCameraSwitchControl();

    public abstract boolean getShouldShowTorchControl();

    public abstract boolean getShouldShowZoomControl();

    public abstract Anchor getTorchControlPosition();

    public abstract Anchor getZoomControlPosition();

    public abstract void setCameraSwitchControlPosition(Anchor anchor);

    public abstract void setShouldShowCameraSwitchControl(boolean z2);

    public abstract void setShouldShowTorchControl(boolean z2);

    public abstract void setShouldShowZoomControl(boolean z2);

    public abstract void setTorchControlPosition(Anchor anchor);

    public abstract void setZoomControlPosition(Anchor anchor);

    public abstract void updateFromJson(NativeJsonValue nativeJsonValue);
}
