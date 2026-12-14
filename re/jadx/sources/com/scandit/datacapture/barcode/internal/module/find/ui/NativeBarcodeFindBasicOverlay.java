package com.scandit.datacapture.barcode.internal.module.find.ui;

import com.scandit.datacapture.barcode.internal.module.find.capture.NativeBarcodeFind;
import com.scandit.datacapture.core.internal.sdk.ui.overlay.NativeDataCaptureOverlay;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeFindBasicOverlay {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodeFindBasicOverlay {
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

        private native boolean native_getShouldShowScanAreaGuides(long j2);

        private native boolean native_isDisplayingLogo(long j2);

        private native void native_setGuidanceHandler(long j2, NativeBarcodeFindGuidanceHandler nativeBarcodeFindGuidanceHandler);

        private native void native_setShouldShowHint(long j2, boolean z2);

        private native void native_setShouldShowScanAreaGuides(long j2, boolean z2);

        private native void native_setTextForAllItemsFoundSuccessfullyHint(long j2, String str);

        private native void native_setTextForItemListUpdatedHint(long j2, String str);

        private native void native_setTextForItemListUpdatedWhenPausedHint(long j2, String str);

        private native void native_setTextForMoveCloserToBarcodesHint(long j2, String str);

        private native void native_setTextForPointAtBarcodesToSearchHint(long j2, String str);

        private native void native_setTextForTapShutterToPauseScreenHint(long j2, String str);

        private native void native_setTextForTapShutterToResumeScreenHint(long j2, String str);

        private native void native_setUserGuidanceEnabled(long j2, boolean z2);

        @Override // com.scandit.datacapture.barcode.internal.module.find.ui.NativeBarcodeFindBasicOverlay
        public NativeDataCaptureOverlay asDataCaptureOverlay() {
            return native_asDataCaptureOverlay(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.find.ui.NativeBarcodeFindBasicOverlay
        public boolean getShouldShowScanAreaGuides() {
            return native_getShouldShowScanAreaGuides(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.find.ui.NativeBarcodeFindBasicOverlay
        public boolean isDisplayingLogo() {
            return native_isDisplayingLogo(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.find.ui.NativeBarcodeFindBasicOverlay
        public void setGuidanceHandler(NativeBarcodeFindGuidanceHandler nativeBarcodeFindGuidanceHandler) {
            native_setGuidanceHandler(this.nativeRef, nativeBarcodeFindGuidanceHandler);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.find.ui.NativeBarcodeFindBasicOverlay
        public void setShouldShowHint(boolean z2) {
            native_setShouldShowHint(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.find.ui.NativeBarcodeFindBasicOverlay
        public void setShouldShowScanAreaGuides(boolean z2) {
            native_setShouldShowScanAreaGuides(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.find.ui.NativeBarcodeFindBasicOverlay
        public void setTextForAllItemsFoundSuccessfullyHint(String str) {
            native_setTextForAllItemsFoundSuccessfullyHint(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.find.ui.NativeBarcodeFindBasicOverlay
        public void setTextForItemListUpdatedHint(String str) {
            native_setTextForItemListUpdatedHint(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.find.ui.NativeBarcodeFindBasicOverlay
        public void setTextForItemListUpdatedWhenPausedHint(String str) {
            native_setTextForItemListUpdatedWhenPausedHint(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.find.ui.NativeBarcodeFindBasicOverlay
        public void setTextForMoveCloserToBarcodesHint(String str) {
            native_setTextForMoveCloserToBarcodesHint(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.find.ui.NativeBarcodeFindBasicOverlay
        public void setTextForPointAtBarcodesToSearchHint(String str) {
            native_setTextForPointAtBarcodesToSearchHint(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.find.ui.NativeBarcodeFindBasicOverlay
        public void setTextForTapShutterToPauseScreenHint(String str) {
            native_setTextForTapShutterToPauseScreenHint(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.find.ui.NativeBarcodeFindBasicOverlay
        public void setTextForTapShutterToResumeScreenHint(String str) {
            native_setTextForTapShutterToResumeScreenHint(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.find.ui.NativeBarcodeFindBasicOverlay
        public void setUserGuidanceEnabled(boolean z2) {
            native_setUserGuidanceEnabled(this.nativeRef, z2);
        }
    }

    public static native NativeBarcodeFindBasicOverlay create(NativeBarcodeFind nativeBarcodeFind);

    public abstract NativeDataCaptureOverlay asDataCaptureOverlay();

    public abstract boolean getShouldShowScanAreaGuides();

    public abstract boolean isDisplayingLogo();

    public abstract void setGuidanceHandler(NativeBarcodeFindGuidanceHandler nativeBarcodeFindGuidanceHandler);

    public abstract void setShouldShowHint(boolean z2);

    public abstract void setShouldShowScanAreaGuides(boolean z2);

    public abstract void setTextForAllItemsFoundSuccessfullyHint(String str);

    public abstract void setTextForItemListUpdatedHint(String str);

    public abstract void setTextForItemListUpdatedWhenPausedHint(String str);

    public abstract void setTextForMoveCloserToBarcodesHint(String str);

    public abstract void setTextForPointAtBarcodesToSearchHint(String str);

    public abstract void setTextForTapShutterToPauseScreenHint(String str);

    public abstract void setTextForTapShutterToResumeScreenHint(String str);

    public abstract void setUserGuidanceEnabled(boolean z2);
}
