package com.scandit.datacapture.barcode.capture;

import com.scandit.datacapture.barcode.internal.module.capture.NativeBarcodeCaptureSettings;
import com.scandit.datacapture.barcode.internal.module.spark.data.O;
import com.scandit.datacapture.barcode.internal.sdk.BarcodeNativeTypeFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class D extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f3786a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D(Object obj, int i2) {
        super(0);
        this.$r8$classId = i2;
        this.f3786a = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                BarcodeNativeTypeFactory barcodeNativeTypeFactory = BarcodeNativeTypeFactory.INSTANCE;
                NativeBarcodeCaptureSettings nativeBarcodeCaptureSettings = (NativeBarcodeCaptureSettings) this.f3786a;
                barcodeNativeTypeFactory.getClass();
                return BarcodeNativeTypeFactory.convert(nativeBarcodeCaptureSettings);
            default:
                ((O) this.f3786a).getClass();
                return Unit.INSTANCE;
        }
    }
}
