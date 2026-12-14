package com.scandit.datacapture.barcode.spark.internal.module.capture;

import com.scandit.datacapture.barcode.spark.ui.SparkScanViewState;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeSparkScanStateMachine {

    @DjinniGenerated
    public static final class CppProxy extends NativeSparkScanStateMachine {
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

        private native void native_addScanningModeListenerAsync(long j2, NativeSparkScanScanningModeHandlerListener nativeSparkScanScanningModeHandlerListener);

        private native void native_addSparkScanViewUiListenerAsync(long j2, NativeSparkScanViewUiListener nativeSparkScanViewUiListener);

        private native void native_forceViewState(long j2, SparkScanViewState sparkScanViewState);

        private native NativeSparkScanScanningMode native_getScanningMode(long j2);

        private native SparkScanViewState native_getViewState(long j2);

        private native void native_onCameraSwitchButtonTapped(long j2);

        private native void native_onScanningBehaviorButtonTapped(long j2);

        private native void native_onTargetModeButtonTapped(long j2);

        private native void native_onTorchButtonTapped(long j2);

        private native void native_onZoomIn(long j2);

        private native void native_onZoomOut(long j2);

        private native void native_removeScanningModeListenerAsync(long j2, NativeSparkScanScanningModeHandlerListener nativeSparkScanScanningModeHandlerListener);

        private native void native_setScanningMode(long j2, NativeSparkScanScanningMode nativeSparkScanScanningMode);

        private native void native_setToastPresenterDelegate(long j2, NativeSparkScanToastPresenterDelegate nativeSparkScanToastPresenterDelegate);

        private native void native_setViewHandlerDelegate(long j2, NativeSparkScanViewHandlerDelegate nativeSparkScanViewHandlerDelegate);

        private native void native_setViewState(long j2, SparkScanViewState sparkScanViewState);

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanStateMachine
        public void addScanningModeListenerAsync(NativeSparkScanScanningModeHandlerListener nativeSparkScanScanningModeHandlerListener) {
            native_addScanningModeListenerAsync(this.nativeRef, nativeSparkScanScanningModeHandlerListener);
        }

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanStateMachine
        public void addSparkScanViewUiListenerAsync(NativeSparkScanViewUiListener nativeSparkScanViewUiListener) {
            native_addSparkScanViewUiListenerAsync(this.nativeRef, nativeSparkScanViewUiListener);
        }

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanStateMachine
        public void forceViewState(SparkScanViewState sparkScanViewState) {
            native_forceViewState(this.nativeRef, sparkScanViewState);
        }

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanStateMachine
        public NativeSparkScanScanningMode getScanningMode() {
            return native_getScanningMode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanStateMachine
        public SparkScanViewState getViewState() {
            return native_getViewState(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanStateMachine
        public void onCameraSwitchButtonTapped() {
            native_onCameraSwitchButtonTapped(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanStateMachine
        public void onScanningBehaviorButtonTapped() {
            native_onScanningBehaviorButtonTapped(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanStateMachine
        public void onTargetModeButtonTapped() {
            native_onTargetModeButtonTapped(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanStateMachine
        public void onTorchButtonTapped() {
            native_onTorchButtonTapped(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanStateMachine
        public void onZoomIn() {
            native_onZoomIn(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanStateMachine
        public void onZoomOut() {
            native_onZoomOut(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanStateMachine
        public void removeScanningModeListenerAsync(NativeSparkScanScanningModeHandlerListener nativeSparkScanScanningModeHandlerListener) {
            native_removeScanningModeListenerAsync(this.nativeRef, nativeSparkScanScanningModeHandlerListener);
        }

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanStateMachine
        public void setScanningMode(NativeSparkScanScanningMode nativeSparkScanScanningMode) {
            native_setScanningMode(this.nativeRef, nativeSparkScanScanningMode);
        }

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanStateMachine
        public void setToastPresenterDelegate(NativeSparkScanToastPresenterDelegate nativeSparkScanToastPresenterDelegate) {
            native_setToastPresenterDelegate(this.nativeRef, nativeSparkScanToastPresenterDelegate);
        }

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanStateMachine
        public void setViewHandlerDelegate(NativeSparkScanViewHandlerDelegate nativeSparkScanViewHandlerDelegate) {
            native_setViewHandlerDelegate(this.nativeRef, nativeSparkScanViewHandlerDelegate);
        }

        @Override // com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanStateMachine
        public void setViewState(SparkScanViewState sparkScanViewState) {
            native_setViewState(this.nativeRef, sparkScanViewState);
        }
    }

    public static native NativeSparkScanStateMachine createForTests();

    public abstract void addScanningModeListenerAsync(NativeSparkScanScanningModeHandlerListener nativeSparkScanScanningModeHandlerListener);

    public abstract void addSparkScanViewUiListenerAsync(NativeSparkScanViewUiListener nativeSparkScanViewUiListener);

    public abstract void forceViewState(SparkScanViewState sparkScanViewState);

    public abstract NativeSparkScanScanningMode getScanningMode();

    public abstract SparkScanViewState getViewState();

    public abstract void onCameraSwitchButtonTapped();

    public abstract void onScanningBehaviorButtonTapped();

    public abstract void onTargetModeButtonTapped();

    public abstract void onTorchButtonTapped();

    public abstract void onZoomIn();

    public abstract void onZoomOut();

    public abstract void removeScanningModeListenerAsync(NativeSparkScanScanningModeHandlerListener nativeSparkScanScanningModeHandlerListener);

    public abstract void setScanningMode(NativeSparkScanScanningMode nativeSparkScanScanningMode);

    public abstract void setToastPresenterDelegate(NativeSparkScanToastPresenterDelegate nativeSparkScanToastPresenterDelegate);

    public abstract void setViewHandlerDelegate(NativeSparkScanViewHandlerDelegate nativeSparkScanViewHandlerDelegate);

    public abstract void setViewState(SparkScanViewState sparkScanViewState);
}
