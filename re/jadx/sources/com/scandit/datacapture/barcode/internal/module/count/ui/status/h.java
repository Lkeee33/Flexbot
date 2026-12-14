package com.scandit.datacapture.barcode.internal.module.count.ui.status;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class h extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f4682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f4683b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, boolean z2) {
        super(0);
        this.f4682a = mVar;
        this.f4683b = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f4682a.a(true, this.f4683b);
        return Unit.INSTANCE;
    }
}
