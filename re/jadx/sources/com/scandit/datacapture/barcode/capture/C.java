package com.scandit.datacapture.barcode.capture;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class C extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BarcodeCaptureDeserializer f3785a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(BarcodeCaptureDeserializer barcodeCaptureDeserializer) {
        super(0);
        this.f3785a = barcodeCaptureDeserializer;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f3785a;
    }
}
