package com.scandit.datacapture.core.internal.sdk.ui.animation;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class b extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f7076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f7077b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(View view, Function1 function1) {
        super(1);
        this.f7076a = view;
        this.f7077b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AnimationSpecKt.applySpec(this.f7076a, (AnimationSpec) this.f7077b.invoke(Float.valueOf(((Number) obj).floatValue())));
        return Unit.INSTANCE;
    }
}
