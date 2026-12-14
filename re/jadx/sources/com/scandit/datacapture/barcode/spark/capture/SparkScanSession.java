package com.scandit.datacapture.barcode.spark.capture;

import com.scandit.datacapture.barcode.capture.i;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class SparkScanSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f5715a;

    public SparkScanSession(i getImpl) {
        Intrinsics.checkNotNullParameter(getImpl, "getImpl");
        this.f5715a = LazyKt.lazy(new a(getImpl));
    }
}
