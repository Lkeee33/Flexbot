package com.scandit.datacapture.barcode.internal.module.find.ui;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt__MathJVMKt;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.internal.module.find.ui.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3031e extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3031e f5008a = new C3031e();

    public C3031e() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Lazy lazy = m.f5015f;
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(C3035i.b() * 2));
    }
}
