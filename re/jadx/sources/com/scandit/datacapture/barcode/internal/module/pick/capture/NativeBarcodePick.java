package com.scandit.datacapture.barcode.internal.module.pick.capture;

import com.scandit.datacapture.barcode.batch.internal.module.data.NativeTrackedObject;
import com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureContext;
import com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureMode;
import com.scandit.datacapture.core.internal.sdk.capture.NativeFeedback;
import com.scandit.datacapture.core.internal.sdk.common.async.NativeWrappedFuture;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodePick {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodePick {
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

        private native void native_addActionListenerAsync(long j2, NativeBarcodePickActionListener nativeBarcodePickActionListener);

        private native void native_addListenerAsync(long j2, NativeBarcodePickListener nativeBarcodePickListener);

        private native void native_addPublicListenerAsync(long j2, NativeBarcodePickPublicListener nativeBarcodePickPublicListener);

        private native void native_addScanningListenerAsync(long j2, NativeBarcodePickScanningListener nativeBarcodePickScanningListener);

        private native void native_addStatusListenerAsync(long j2, NativeBarcodePickStatusListener nativeBarcodePickStatusListener);

        private native NativeWrappedFuture native_applySettingsWrapped(long j2, NativeBarcodePickSettings nativeBarcodePickSettings);

        private native NativeDataCaptureMode native_asDataCaptureMode(long j2);

        private native void native_completeActionForItem(long j2, String str, boolean z2);

        private native void native_freezeAsync(long j2);

        private native NativeFeedback native_getCodePickedFeedback(long j2);

        private native NativeDataCaptureContext native_getContext(long j2);

        private native NativeBarcodePickSession native_getSession(long j2);

        private native NativeFeedback native_getToPickCodeScannedFeedback(long j2);

        private native void native_handleTapAsync(long j2, NativeTrackedObject nativeTrackedObject, NativeBarcodePickSelectItemActionCallback nativeBarcodePickSelectItemActionCallback);

        private native boolean native_isEnabled(long j2);

        private native void native_notifyStatusShownWhilePausedUpdatedAsync(long j2, boolean z2);

        private native void native_pauseAsync(long j2);

        private native void native_removeActionListenerAsync(long j2, NativeBarcodePickActionListener nativeBarcodePickActionListener);

        private native void native_removeListenerAsync(long j2, NativeBarcodePickListener nativeBarcodePickListener);

        private native void native_removePublicListenerAsync(long j2, NativeBarcodePickPublicListener nativeBarcodePickPublicListener);

        private native void native_removeScanningListenerAsync(long j2, NativeBarcodePickScanningListener nativeBarcodePickScanningListener);

        private native void native_removeStatusListenerAsync(long j2, NativeBarcodePickStatusListener nativeBarcodePickStatusListener);

        private native void native_reset(long j2);

        private native void native_setCodePickedFeedback(long j2, NativeFeedback nativeFeedback);

        private native void native_setEnabled(long j2, boolean z2);

        private native void native_setToPickCodeScannedFeedback(long j2, NativeFeedback nativeFeedback);

        private native void native_startAsync(long j2);

        private native void native_stopAsync(long j2);

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public void addActionListenerAsync(NativeBarcodePickActionListener nativeBarcodePickActionListener) {
            native_addActionListenerAsync(this.nativeRef, nativeBarcodePickActionListener);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public void addListenerAsync(NativeBarcodePickListener nativeBarcodePickListener) {
            native_addListenerAsync(this.nativeRef, nativeBarcodePickListener);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public void addPublicListenerAsync(NativeBarcodePickPublicListener nativeBarcodePickPublicListener) {
            native_addPublicListenerAsync(this.nativeRef, nativeBarcodePickPublicListener);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public void addScanningListenerAsync(NativeBarcodePickScanningListener nativeBarcodePickScanningListener) {
            native_addScanningListenerAsync(this.nativeRef, nativeBarcodePickScanningListener);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public void addStatusListenerAsync(NativeBarcodePickStatusListener nativeBarcodePickStatusListener) {
            native_addStatusListenerAsync(this.nativeRef, nativeBarcodePickStatusListener);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public NativeWrappedFuture applySettingsWrapped(NativeBarcodePickSettings nativeBarcodePickSettings) {
            return native_applySettingsWrapped(this.nativeRef, nativeBarcodePickSettings);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public NativeDataCaptureMode asDataCaptureMode() {
            return native_asDataCaptureMode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public void completeActionForItem(String str, boolean z2) {
            native_completeActionForItem(this.nativeRef, str, z2);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public void freezeAsync() {
            native_freezeAsync(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public NativeFeedback getCodePickedFeedback() {
            return native_getCodePickedFeedback(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public NativeDataCaptureContext getContext() {
            return native_getContext(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public NativeBarcodePickSession getSession() {
            return native_getSession(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public NativeFeedback getToPickCodeScannedFeedback() {
            return native_getToPickCodeScannedFeedback(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public void handleTapAsync(NativeTrackedObject nativeTrackedObject, NativeBarcodePickSelectItemActionCallback nativeBarcodePickSelectItemActionCallback) {
            native_handleTapAsync(this.nativeRef, nativeTrackedObject, nativeBarcodePickSelectItemActionCallback);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public boolean isEnabled() {
            return native_isEnabled(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public void notifyStatusShownWhilePausedUpdatedAsync(boolean z2) {
            native_notifyStatusShownWhilePausedUpdatedAsync(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public void pauseAsync() {
            native_pauseAsync(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public void removeActionListenerAsync(NativeBarcodePickActionListener nativeBarcodePickActionListener) {
            native_removeActionListenerAsync(this.nativeRef, nativeBarcodePickActionListener);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public void removeListenerAsync(NativeBarcodePickListener nativeBarcodePickListener) {
            native_removeListenerAsync(this.nativeRef, nativeBarcodePickListener);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public void removePublicListenerAsync(NativeBarcodePickPublicListener nativeBarcodePickPublicListener) {
            native_removePublicListenerAsync(this.nativeRef, nativeBarcodePickPublicListener);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public void removeScanningListenerAsync(NativeBarcodePickScanningListener nativeBarcodePickScanningListener) {
            native_removeScanningListenerAsync(this.nativeRef, nativeBarcodePickScanningListener);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public void removeStatusListenerAsync(NativeBarcodePickStatusListener nativeBarcodePickStatusListener) {
            native_removeStatusListenerAsync(this.nativeRef, nativeBarcodePickStatusListener);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public void reset() {
            native_reset(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public void setCodePickedFeedback(NativeFeedback nativeFeedback) {
            native_setCodePickedFeedback(this.nativeRef, nativeFeedback);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public void setEnabled(boolean z2) {
            native_setEnabled(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public void setToPickCodeScannedFeedback(NativeFeedback nativeFeedback) {
            native_setToPickCodeScannedFeedback(this.nativeRef, nativeFeedback);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public void startAsync() {
            native_startAsync(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeBarcodePick
        public void stopAsync() {
            native_stopAsync(this.nativeRef);
        }
    }

    public static native NativeBarcodePick create(NativeDataCaptureContext nativeDataCaptureContext, NativeBarcodePickSettings nativeBarcodePickSettings, NativeProductProvider nativeProductProvider);

    public abstract void addActionListenerAsync(NativeBarcodePickActionListener nativeBarcodePickActionListener);

    public abstract void addListenerAsync(NativeBarcodePickListener nativeBarcodePickListener);

    public abstract void addPublicListenerAsync(NativeBarcodePickPublicListener nativeBarcodePickPublicListener);

    public abstract void addScanningListenerAsync(NativeBarcodePickScanningListener nativeBarcodePickScanningListener);

    public abstract void addStatusListenerAsync(NativeBarcodePickStatusListener nativeBarcodePickStatusListener);

    public abstract NativeWrappedFuture applySettingsWrapped(NativeBarcodePickSettings nativeBarcodePickSettings);

    public abstract NativeDataCaptureMode asDataCaptureMode();

    public abstract void completeActionForItem(String str, boolean z2);

    public abstract void freezeAsync();

    public abstract NativeFeedback getCodePickedFeedback();

    public abstract NativeDataCaptureContext getContext();

    public abstract NativeBarcodePickSession getSession();

    public abstract NativeFeedback getToPickCodeScannedFeedback();

    public abstract void handleTapAsync(NativeTrackedObject nativeTrackedObject, NativeBarcodePickSelectItemActionCallback nativeBarcodePickSelectItemActionCallback);

    public abstract boolean isEnabled();

    public abstract void notifyStatusShownWhilePausedUpdatedAsync(boolean z2);

    public abstract void pauseAsync();

    public abstract void removeActionListenerAsync(NativeBarcodePickActionListener nativeBarcodePickActionListener);

    public abstract void removeListenerAsync(NativeBarcodePickListener nativeBarcodePickListener);

    public abstract void removePublicListenerAsync(NativeBarcodePickPublicListener nativeBarcodePickPublicListener);

    public abstract void removeScanningListenerAsync(NativeBarcodePickScanningListener nativeBarcodePickScanningListener);

    public abstract void removeStatusListenerAsync(NativeBarcodePickStatusListener nativeBarcodePickStatusListener);

    public abstract void reset();

    public abstract void setCodePickedFeedback(NativeFeedback nativeFeedback);

    public abstract void setEnabled(boolean z2);

    public abstract void setToPickCodeScannedFeedback(NativeFeedback nativeFeedback);

    public abstract void startAsync();

    public abstract void stopAsync();
}
