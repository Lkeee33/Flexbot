package com.scandit.datacapture.barcode.batch.capture;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeBatchSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2951a f3711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f3712b;

    public BarcodeBatchSession(C2951a getImpl) {
        Intrinsics.checkNotNullParameter(getImpl, "getImpl");
        this.f3711a = getImpl;
        this.f3712b = LazyKt.lazy(new G(this));
    }
}
