package com.scandit.datacapture.barcode.internal.module.count.ui.status;

import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.facebook.react.modules.debug.FpsDebugFrameCallback$$ExternalSyntheticLambda1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class l extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f4690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f4691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f4692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f4693d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ImageView imageView, boolean z2, boolean z3, k kVar) {
        super(0);
        this.f4690a = imageView;
        this.f4691b = z2;
        this.f4692c = z3;
        this.f4693d = kVar;
    }

    public static final void a(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float f2 = this.f4691b ? 1.0f : 0.0f;
        ImageView imageView = this.f4690a;
        if (this.f4692c) {
            imageView.animate().setInterpolator(new LinearInterpolator()).setDuration(200L).scaleX(f2).scaleY(f2).withEndAction(new FpsDebugFrameCallback$$ExternalSyntheticLambda1(this.f4693d, 1)).start();
        } else {
            imageView.setScaleX(f2);
            imageView.setScaleY(f2);
        }
        return Unit.INSTANCE;
    }
}
