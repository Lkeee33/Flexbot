package com.scandit.datacapture.barcode.internal.module.generator;

import com.scandit.datacapture.core.common.buffer.EncodingRange;
import com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureContext;
import com.scandit.datacapture.core.internal.sdk.component.NativeDataCaptureComponent;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeGenerator {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodeGenerator {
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

        private native NativeDataCaptureComponent native_asDataCaptureComponent(long j2);

        private native NativeBarcodeGeneratorGenerateResult native_generate(long j2, byte[] bArr, ArrayList<EncodingRange> arrayList);

        private native String native_getIdentifier(long j2);

        @Override // com.scandit.datacapture.barcode.internal.module.generator.NativeBarcodeGenerator
        public NativeDataCaptureComponent asDataCaptureComponent() {
            return native_asDataCaptureComponent(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.generator.NativeBarcodeGenerator
        public NativeBarcodeGeneratorGenerateResult generate(byte[] bArr, ArrayList<EncodingRange> arrayList) {
            return native_generate(this.nativeRef, bArr, arrayList);
        }

        @Override // com.scandit.datacapture.barcode.internal.module.generator.NativeBarcodeGenerator
        public String getIdentifier() {
            return native_getIdentifier(this.nativeRef);
        }
    }

    public static native NativeBarcodeGeneratorFactoryResult create(NativeDataCaptureContext nativeDataCaptureContext, NativeBarcodeGeneratorSymbology nativeBarcodeGeneratorSymbology, NativeBarcodeGeneratorOptions nativeBarcodeGeneratorOptions);

    public static native NativeBarcodeGeneratorOptions createDefaultOptions(NativeBarcodeGeneratorSymbology nativeBarcodeGeneratorSymbology);

    public abstract NativeDataCaptureComponent asDataCaptureComponent();

    public abstract NativeBarcodeGeneratorGenerateResult generate(byte[] bArr, ArrayList<EncodingRange> arrayList);

    public abstract String getIdentifier();
}
