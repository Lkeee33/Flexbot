package com.scandit.datacapture.barcode.count.ui.overlay;

import android.view.Surface;
import com.scandit.datacapture.barcode.batch.internal.module.data.NativeTrackedBarcode;
import com.scandit.datacapture.barcode.internal.sdk.BarcodeNativeTypeFactory;
import com.scandit.datacapture.core.internal.module.source.api2.t0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class A extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f3892a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A(Object obj, int i2) {
        super(0);
        this.$r8$classId = i2;
        this.f3892a = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                BarcodeNativeTypeFactory barcodeNativeTypeFactory = BarcodeNativeTypeFactory.INSTANCE;
                NativeTrackedBarcode nativeTrackedBarcode = (NativeTrackedBarcode) this.f3892a;
                barcodeNativeTypeFactory.getClass();
                return BarcodeNativeTypeFactory.convert(nativeTrackedBarcode);
            default:
                return new Surface(((t0) this.f3892a).f6615b);
        }
    }
}
