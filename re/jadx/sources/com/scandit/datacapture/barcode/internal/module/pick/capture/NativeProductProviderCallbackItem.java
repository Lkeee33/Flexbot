package com.scandit.datacapture.barcode.internal.module.pick.capture;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeProductProviderCallbackItem {

    @DjinniGenerated
    public static final class CppProxy extends NativeProductProviderCallbackItem {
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

        private native String native_getToBeTransformedData(long j2);

        private native String native_getTransformationResult(long j2);

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeProductProviderCallbackItem
        public String getToBeTransformedData() {
            return native_getToBeTransformedData(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.pick.capture.NativeProductProviderCallbackItem
        public String getTransformationResult() {
            return native_getTransformationResult(this.nativeRef);
        }
    }

    public static native NativeProductProviderCallbackItem create(String str, String str2);

    public abstract String getToBeTransformedData();

    public abstract String getTransformationResult();
}
