package com.scandit.datacapture.barcode.internal.module.count.ui.viewholders;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3015p0 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f4917a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3015p0(boolean z2) {
        super(1);
        this.f4917a = z2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        com.scandit.datacapture.barcode.internal.module.ui.b it = (com.scandit.datacapture.barcode.internal.module.ui.b) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setEnabled(this.f4917a);
        return Unit.INSTANCE;
    }
}
