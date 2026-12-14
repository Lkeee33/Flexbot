package com.scandit.datacapture.barcode.batch.capture;

import com.scandit.datacapture.barcode.batch.internal.module.capture.NativeBarcodeTrackingSession;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class G extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BarcodeBatchSession f3719a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(BarcodeBatchSession barcodeBatchSession) {
        super(0);
        this.f3719a = barcodeBatchSession;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new BarcodeBatchSessionProxyAdapter((NativeBarcodeTrackingSession) this.f3719a.f3711a.invoke());
    }
}
