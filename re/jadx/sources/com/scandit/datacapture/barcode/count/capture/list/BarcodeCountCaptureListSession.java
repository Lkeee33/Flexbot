package com.scandit.datacapture.barcode.count.capture.list;

import io.ktor.http.Url$encodedQuery$2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeCountCaptureListSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f3853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f3854b;

    public BarcodeCountCaptureListSession(a getImpl) {
        Intrinsics.checkNotNullParameter(getImpl, "getImpl");
        this.f3853a = getImpl;
        this.f3854b = LazyKt.lazy(new Url$encodedQuery$2(this, 1));
    }
}
