package com.scandit.datacapture.barcode.selection.internal.module.capture;

import com.scandit.datacapture.barcode.selection.capture.BarcodeSelectionFreezeBehavior;
import com.scandit.datacapture.barcode.selection.capture.BarcodeSelectionTapBehavior;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeTapSelection {

    @DjinniGenerated
    public static final class CppProxy extends NativeTapSelection {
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

        private native NativeSelectionType native_asSelectionType(long j2);

        private native BarcodeSelectionFreezeBehavior native_getFreezeBehavior(long j2);

        private native boolean native_getShouldFreezeOnDoubleTap(long j2);

        private native BarcodeSelectionTapBehavior native_getTapBehavior(long j2);

        private native void native_setFreezeBehavior(long j2, BarcodeSelectionFreezeBehavior barcodeSelectionFreezeBehavior);

        private native void native_setShouldFreezeOnDoubleTap(long j2, boolean z2);

        private native void native_setTapBehavior(long j2, BarcodeSelectionTapBehavior barcodeSelectionTapBehavior);

        private native String native_toJson(long j2);

        @Override // com.scandit.datacapture.barcode.selection.internal.module.capture.NativeTapSelection
        public NativeSelectionType asSelectionType() {
            return native_asSelectionType(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.selection.internal.module.capture.NativeTapSelection
        public BarcodeSelectionFreezeBehavior getFreezeBehavior() {
            return native_getFreezeBehavior(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.selection.internal.module.capture.NativeTapSelection
        public boolean getShouldFreezeOnDoubleTap() {
            return native_getShouldFreezeOnDoubleTap(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.selection.internal.module.capture.NativeTapSelection
        public BarcodeSelectionTapBehavior getTapBehavior() {
            return native_getTapBehavior(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.selection.internal.module.capture.NativeTapSelection
        public void setFreezeBehavior(BarcodeSelectionFreezeBehavior barcodeSelectionFreezeBehavior) {
            native_setFreezeBehavior(this.nativeRef, barcodeSelectionFreezeBehavior);
        }

        @Override // com.scandit.datacapture.barcode.selection.internal.module.capture.NativeTapSelection
        public void setShouldFreezeOnDoubleTap(boolean z2) {
            native_setShouldFreezeOnDoubleTap(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.barcode.selection.internal.module.capture.NativeTapSelection
        public void setTapBehavior(BarcodeSelectionTapBehavior barcodeSelectionTapBehavior) {
            native_setTapBehavior(this.nativeRef, barcodeSelectionTapBehavior);
        }

        @Override // com.scandit.datacapture.barcode.selection.internal.module.capture.NativeTapSelection
        public String toJson() {
            return native_toJson(this.nativeRef);
        }
    }

    public static native NativeTapSelection create();

    public abstract NativeSelectionType asSelectionType();

    public abstract BarcodeSelectionFreezeBehavior getFreezeBehavior();

    public abstract boolean getShouldFreezeOnDoubleTap();

    public abstract BarcodeSelectionTapBehavior getTapBehavior();

    public abstract void setFreezeBehavior(BarcodeSelectionFreezeBehavior barcodeSelectionFreezeBehavior);

    public abstract void setShouldFreezeOnDoubleTap(boolean z2);

    public abstract void setTapBehavior(BarcodeSelectionTapBehavior barcodeSelectionTapBehavior);

    public abstract String toJson();
}
