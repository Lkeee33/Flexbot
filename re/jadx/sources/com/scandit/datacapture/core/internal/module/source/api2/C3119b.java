package com.scandit.datacapture.core.internal.module.source.api2;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.scandit.datacapture.core.internal.module.source.api2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3119b extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3119b f6504a = new C3119b();

    public C3119b() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            throw new IllegalArgumentException("Can only create the handler from a Looper thread");
        }
        Intrinsics.checkNotNullExpressionValue(looperMyLooper, "requireNotNull(...)");
        if (Intrinsics.areEqual(looperMyLooper, Looper.getMainLooper())) {
            return null;
        }
        return new Handler(looperMyLooper);
    }
}
