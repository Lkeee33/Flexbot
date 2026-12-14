package com.scandit.datacapture.core.internal.module.https.scandit;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class M implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f6339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f6340b;

    public M(n0 trustFactory) {
        Intrinsics.checkNotNullParameter(trustFactory, "trustFactory");
        this.f6339a = LazyKt.lazy(new L(trustFactory));
        this.f6340b = LazyKt.lazy(new K(this));
    }
}
