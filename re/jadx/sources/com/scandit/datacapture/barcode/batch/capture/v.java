package com.scandit.datacapture.barcode.batch.capture;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class v extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BarcodeBatchDeserializer f3728a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(BarcodeBatchDeserializer barcodeBatchDeserializer) {
        super(0);
        this.f3728a = barcodeBatchDeserializer;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f3728a;
    }
}
