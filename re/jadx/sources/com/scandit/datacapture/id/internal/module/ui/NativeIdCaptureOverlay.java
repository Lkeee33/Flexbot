package com.scandit.datacapture.id.internal.module.ui;

import com.scandit.datacapture.core.internal.sdk.ui.overlay.NativeDataCaptureOverlay;
import com.scandit.datacapture.core.internal.sdk.ui.style.NativeBrush;
import com.scandit.datacapture.id.internal.module.capture.NativeIdCapture;
import com.scandit.datacapture.id.ui.IdLayoutLineStyle;
import com.scandit.datacapture.id.ui.IdLayoutStyle;
import com.scandit.datacapture.id.ui.TextHintPosition;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeIdCaptureOverlay {

    @DjinniGenerated
    public static final class CppProxy extends NativeIdCaptureOverlay {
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

        private native NativeDataCaptureOverlay native_asDataCaptureOverlay(long j2);

        private native NativeBrush native_getCapturedBrush(long j2);

        private native IdLayoutLineStyle native_getIdLayoutLineStyle(long j2);

        private native IdLayoutStyle native_getIdLayoutStyle(long j2);

        private native NativeBrush native_getLocalizedBrush(long j2);

        private native NativeBrush native_getRejectedBrush(long j2);

        private native boolean native_getShowTextHints(long j2);

        private native TextHintPosition native_getTextHintPosition(long j2);

        private native void native_onBluetoothEnabled(long j2);

        private native void native_onCancelButtonPressed(long j2);

        private native void native_setBackSideTextHint(long j2, String str);

        private native void native_setCapturedBrush(long j2, NativeBrush nativeBrush);

        private native void native_setFrontSideTextHint(long j2, String str);

        private native void native_setIdLayoutLineStyle(long j2, IdLayoutLineStyle idLayoutLineStyle);

        private native void native_setIdLayoutStyle(long j2, IdLayoutStyle idLayoutStyle);

        private native void native_setLocalizedBrush(long j2, NativeBrush nativeBrush);

        private native void native_setRejectedBrush(long j2, NativeBrush nativeBrush);

        private native void native_setShowTextHints(long j2, boolean z2);

        private native void native_setTextHintPosition(long j2, TextHintPosition textHintPosition);

        private native void native_setUiListener(long j2, NativeIdCaptureOverlayUiListener nativeIdCaptureOverlayUiListener);

        @Override // com.scandit.datacapture.id.internal.module.ui.NativeIdCaptureOverlay
        public NativeDataCaptureOverlay asDataCaptureOverlay() {
            return native_asDataCaptureOverlay(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.ui.NativeIdCaptureOverlay
        public NativeBrush getCapturedBrush() {
            return native_getCapturedBrush(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.ui.NativeIdCaptureOverlay
        public IdLayoutLineStyle getIdLayoutLineStyle() {
            return native_getIdLayoutLineStyle(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.ui.NativeIdCaptureOverlay
        public IdLayoutStyle getIdLayoutStyle() {
            return native_getIdLayoutStyle(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.ui.NativeIdCaptureOverlay
        public NativeBrush getLocalizedBrush() {
            return native_getLocalizedBrush(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.ui.NativeIdCaptureOverlay
        public NativeBrush getRejectedBrush() {
            return native_getRejectedBrush(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.ui.NativeIdCaptureOverlay
        public boolean getShowTextHints() {
            return native_getShowTextHints(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.ui.NativeIdCaptureOverlay
        public TextHintPosition getTextHintPosition() {
            return native_getTextHintPosition(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.ui.NativeIdCaptureOverlay
        public void onBluetoothEnabled() {
            native_onBluetoothEnabled(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.ui.NativeIdCaptureOverlay
        public void onCancelButtonPressed() {
            native_onCancelButtonPressed(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.ui.NativeIdCaptureOverlay
        public void setBackSideTextHint(String str) {
            native_setBackSideTextHint(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.ui.NativeIdCaptureOverlay
        public void setCapturedBrush(NativeBrush nativeBrush) {
            native_setCapturedBrush(this.nativeRef, nativeBrush);
        }

        @Override // com.scandit.datacapture.id.internal.module.ui.NativeIdCaptureOverlay
        public void setFrontSideTextHint(String str) {
            native_setFrontSideTextHint(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.id.internal.module.ui.NativeIdCaptureOverlay
        public void setIdLayoutLineStyle(IdLayoutLineStyle idLayoutLineStyle) {
            native_setIdLayoutLineStyle(this.nativeRef, idLayoutLineStyle);
        }

        @Override // com.scandit.datacapture.id.internal.module.ui.NativeIdCaptureOverlay
        public void setIdLayoutStyle(IdLayoutStyle idLayoutStyle) {
            native_setIdLayoutStyle(this.nativeRef, idLayoutStyle);
        }

        @Override // com.scandit.datacapture.id.internal.module.ui.NativeIdCaptureOverlay
        public void setLocalizedBrush(NativeBrush nativeBrush) {
            native_setLocalizedBrush(this.nativeRef, nativeBrush);
        }

        @Override // com.scandit.datacapture.id.internal.module.ui.NativeIdCaptureOverlay
        public void setRejectedBrush(NativeBrush nativeBrush) {
            native_setRejectedBrush(this.nativeRef, nativeBrush);
        }

        @Override // com.scandit.datacapture.id.internal.module.ui.NativeIdCaptureOverlay
        public void setShowTextHints(boolean z2) {
            native_setShowTextHints(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.id.internal.module.ui.NativeIdCaptureOverlay
        public void setTextHintPosition(TextHintPosition textHintPosition) {
            native_setTextHintPosition(this.nativeRef, textHintPosition);
        }

        @Override // com.scandit.datacapture.id.internal.module.ui.NativeIdCaptureOverlay
        public void setUiListener(NativeIdCaptureOverlayUiListener nativeIdCaptureOverlayUiListener) {
            native_setUiListener(this.nativeRef, nativeIdCaptureOverlayUiListener);
        }
    }

    public static native NativeIdCaptureOverlay create(NativeIdCapture nativeIdCapture);

    public static native NativeBrush defaultCapturedBrush();

    public static native IdLayoutLineStyle defaultIdLayoutLineStyle();

    public static native IdLayoutStyle defaultIdLayoutStyle();

    public static native NativeBrush defaultLocalizedBrush();

    public static native NativeBrush defaultRejectedBrush();

    public abstract NativeDataCaptureOverlay asDataCaptureOverlay();

    public abstract NativeBrush getCapturedBrush();

    public abstract IdLayoutLineStyle getIdLayoutLineStyle();

    public abstract IdLayoutStyle getIdLayoutStyle();

    public abstract NativeBrush getLocalizedBrush();

    public abstract NativeBrush getRejectedBrush();

    public abstract boolean getShowTextHints();

    public abstract TextHintPosition getTextHintPosition();

    public abstract void onBluetoothEnabled();

    public abstract void onCancelButtonPressed();

    public abstract void setBackSideTextHint(String str);

    public abstract void setCapturedBrush(NativeBrush nativeBrush);

    public abstract void setFrontSideTextHint(String str);

    public abstract void setIdLayoutLineStyle(IdLayoutLineStyle idLayoutLineStyle);

    public abstract void setIdLayoutStyle(IdLayoutStyle idLayoutStyle);

    public abstract void setLocalizedBrush(NativeBrush nativeBrush);

    public abstract void setRejectedBrush(NativeBrush nativeBrush);

    public abstract void setShowTextHints(boolean z2);

    public abstract void setTextHintPosition(TextHintPosition textHintPosition);

    public abstract void setUiListener(NativeIdCaptureOverlayUiListener nativeIdCaptureOverlayUiListener);
}
