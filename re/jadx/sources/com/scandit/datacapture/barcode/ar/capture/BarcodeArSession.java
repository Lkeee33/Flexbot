package com.scandit.datacapture.barcode.ar.capture;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeArSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.scandit.datacapture.barcode.internal.module.ar.capture.a f3447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f3448b;

    public BarcodeArSession(com.scandit.datacapture.barcode.internal.module.ar.capture.a getImpl) {
        Intrinsics.checkNotNullParameter(getImpl, "getImpl");
        this.f3447a = getImpl;
        this.f3448b = LazyKt.lazy(new c(this, 0));
    }
}
