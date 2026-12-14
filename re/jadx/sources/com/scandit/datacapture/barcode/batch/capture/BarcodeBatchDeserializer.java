package com.scandit.datacapture.barcode.batch.capture;

import com.scandit.datacapture.barcode.batch.internal.module.serialization.NativeBarcodeTrackingDeserializer;
import com.scandit.datacapture.core.capture.serialization.DataCaptureModeDeserializer;
import com.scandit.datacapture.core.internal.module.serialization.NativeDataCaptureModeDeserializer;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/scandit/datacapture/barcode/batch/capture/BarcodeBatchDeserializer;", "Lcom/scandit/datacapture/core/capture/serialization/DataCaptureModeDeserializer;", "", "<init>", "()V", "com/scandit/datacapture/barcode/batch/capture/e", "com/scandit/datacapture/barcode/batch/capture/f", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
public final class BarcodeBatchDeserializer implements DataCaptureModeDeserializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2956f f3696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BarcodeBatchDeserializerProxyAdapter f3697b;

    public BarcodeBatchDeserializer() {
        C2956f c2956f = new C2956f();
        BarcodeBatchDeserializerHelperReversedAdapter barcodeBatchDeserializerHelperReversedAdapter = new BarcodeBatchDeserializerHelperReversedAdapter(c2956f);
        NativeBarcodeTrackingDeserializer nativeBarcodeTrackingDeserializerCreate = NativeBarcodeTrackingDeserializer.create(barcodeBatchDeserializerHelperReversedAdapter);
        Intrinsics.checkNotNullExpressionValue(nativeBarcodeTrackingDeserializerCreate, "create(...)");
        this.f3696a = c2956f;
        this.f3697b = new BarcodeBatchDeserializerProxyAdapter(nativeBarcodeTrackingDeserializerCreate);
        ProxyCacheKt.getGlobalProxyCache().getOrPut(Reflection.getOrCreateKotlinClass(BarcodeBatchDeserializerHelper.class), c2956f, new C2954d(barcodeBatchDeserializerHelperReversedAdapter));
        Intrinsics.checkNotNullParameter(this, "deserializer");
        Intrinsics.checkNotNullParameter(this, "deserializer");
        nativeBarcodeTrackingDeserializerCreate.setListener(new BarcodeBatchDeserializerListenerReversedAdapter(new C2955e(this), this));
    }

    @Override // com.scandit.datacapture.core.capture.serialization.DataCaptureModeDeserializer
    public final NativeDataCaptureModeDeserializer _modeDeserializerImpl() {
        return this.f3697b.f3705c;
    }
}
