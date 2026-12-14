package com.scandit.datacapture.core.internal.module.ui.control.layout;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class b extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ControlLayout f6814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f6815b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ControlLayout controlLayout, View view) {
        super(1);
        this.f6814a = controlLayout;
        this.f6815b = view;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ControlLayout it = (ControlLayout) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f6814a.removeView(this.f6815b);
        return Unit.INSTANCE;
    }
}
