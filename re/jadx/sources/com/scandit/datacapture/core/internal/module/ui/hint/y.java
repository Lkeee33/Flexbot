package com.scandit.datacapture.core.internal.module.ui.hint;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class y extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f6900a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar) {
        super(0);
        this.f6900a = zVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f6900a.b();
        return Unit.INSTANCE;
    }
}
