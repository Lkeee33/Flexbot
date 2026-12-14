package com.scandit.datacapture.barcode.internal.module.count.ui.status;

import android.view.View;
import android.view.animation.LinearInterpolator;
import com.facebook.react.modules.debug.FpsDebugFrameCallback$$ExternalSyntheticLambda0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class j extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f4685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f4686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f4687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f4688d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(View view, boolean z2, boolean z3, Function0 function0) {
        super(0);
        this.f4685a = view;
        this.f4686b = z2;
        this.f4687c = z3;
        this.f4688d = function0;
    }

    public static final void a(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float f2 = this.f4686b ? 1.0f : 0.0f;
        View view = this.f4685a;
        boolean z2 = this.f4687c;
        Function0 function0 = this.f4688d;
        if (z2) {
            view.animate().setInterpolator(new LinearInterpolator()).setDuration(200L).alpha(f2).withEndAction(new FpsDebugFrameCallback$$ExternalSyntheticLambda0(function0, 1)).start();
        } else {
            view.setAlpha(f2);
            function0.invoke();
        }
        return Unit.INSTANCE;
    }
}
