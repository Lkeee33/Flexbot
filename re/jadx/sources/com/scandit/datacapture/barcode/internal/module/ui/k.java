package com.scandit.datacapture.barcode.internal.module.ui;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function3 f5520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f5521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f5522d;

    public k(Function1 selectedItemForTouchLocation, Function3 shouldAcceptItemForTouch, Function1 onTouchConfirmed) {
        Intrinsics.checkNotNullParameter(selectedItemForTouchLocation, "selectedItemForTouchLocation");
        Intrinsics.checkNotNullParameter(shouldAcceptItemForTouch, "shouldAcceptItemForTouch");
        Intrinsics.checkNotNullParameter(onTouchConfirmed, "onTouchConfirmed");
        this.f5519a = selectedItemForTouchLocation;
        this.f5520b = shouldAcceptItemForTouch;
        this.f5521c = onTouchConfirmed;
    }
}
