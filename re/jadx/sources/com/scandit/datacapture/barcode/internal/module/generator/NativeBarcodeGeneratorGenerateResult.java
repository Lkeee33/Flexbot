package com.scandit.datacapture.barcode.internal.module.generator;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeGeneratorGenerateResult {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodeGeneratorGenerateResult {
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

        private native String native_error(long j2);

        private native boolean native_ok(long j2);

        private native NativeBarcodeGeneratorImage native_value(long j2);

        @Override // com.scandit.datacapture.barcode.internal.module.generator.NativeBarcodeGeneratorGenerateResult
        public String error() {
            return native_error(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.generator.NativeBarcodeGeneratorGenerateResult
        public boolean ok() {
            return native_ok(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.generator.NativeBarcodeGeneratorGenerateResult
        public NativeBarcodeGeneratorImage value() {
            return native_value(this.nativeRef);
        }
    }

    public abstract String error();

    public abstract boolean ok();

    public abstract NativeBarcodeGeneratorImage value();
}
