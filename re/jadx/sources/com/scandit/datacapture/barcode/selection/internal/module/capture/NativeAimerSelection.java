package com.scandit.datacapture.barcode.selection.internal.module.capture;

import com.scandit.datacapture.barcode.selection.capture.BarcodeSelectionAimerBehavior;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeAimerSelection {

    @DjinniGenerated
    public static final class CppProxy extends NativeAimerSelection {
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

        private native BarcodeSelectionAimerBehavior native_getAimerBehavior(long j2);

        private native NativeSelectionStrategy native_getSelectionStrategy(long j2);

        private native void native_setAimerBehavior(long j2, BarcodeSelectionAimerBehavior barcodeSelectionAimerBehavior);

        private native void native_setSelectionStrategy(long j2, NativeSelectionStrategy nativeSelectionStrategy);

        private native String native_toJson(long j2);

        @Override // com.scandit.datacapture.barcode.selection.internal.module.capture.NativeAimerSelection
        public NativeSelectionType asSelectionType() {
            return native_asSelectionType(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.selection.internal.module.capture.NativeAimerSelection
        public BarcodeSelectionAimerBehavior getAimerBehavior() {
            return native_getAimerBehavior(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.selection.internal.module.capture.NativeAimerSelection
        public NativeSelectionStrategy getSelectionStrategy() {
            return native_getSelectionStrategy(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.selection.internal.module.capture.NativeAimerSelection
        public void setAimerBehavior(BarcodeSelectionAimerBehavior barcodeSelectionAimerBehavior) {
            native_setAimerBehavior(this.nativeRef, barcodeSelectionAimerBehavior);
        }

        @Override // com.scandit.datacapture.barcode.selection.internal.module.capture.NativeAimerSelection
        public void setSelectionStrategy(NativeSelectionStrategy nativeSelectionStrategy) {
            native_setSelectionStrategy(this.nativeRef, nativeSelectionStrategy);
        }

        @Override // com.scandit.datacapture.barcode.selection.internal.module.capture.NativeAimerSelection
        public String toJson() {
            return native_toJson(this.nativeRef);
        }
    }

    public static native NativeAimerSelection create();

    public abstract NativeSelectionType asSelectionType();

    public abstract BarcodeSelectionAimerBehavior getAimerBehavior();

    public abstract NativeSelectionStrategy getSelectionStrategy();

    public abstract void setAimerBehavior(BarcodeSelectionAimerBehavior barcodeSelectionAimerBehavior);

    public abstract void setSelectionStrategy(NativeSelectionStrategy nativeSelectionStrategy);

    public abstract String toJson();
}
