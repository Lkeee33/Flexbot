package com.scandit.datacapture.core.internal.module.gl;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lambda f6286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6288c;

    /* JADX WARN: Multi-variable type inference failed */
    public k(int i2, int i3, Function1 surfaceCallback) {
        Intrinsics.checkNotNullParameter(surfaceCallback, "surfaceCallback");
        this.f6286a = (Lambda) surfaceCallback;
        this.f6287b = i2;
        this.f6288c = i3;
    }
}
