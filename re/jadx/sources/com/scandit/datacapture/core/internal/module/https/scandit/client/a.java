package com.scandit.datacapture.core.internal.module.https.scandit.client;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f6356a;

    public a() {
        AtomicInteger generator = (AtomicInteger) h.f6368a.getValue();
        Intrinsics.checkNotNullParameter(generator, "generator");
        this.f6356a = generator;
    }
}
