package com.scandit.datacapture.barcode.internal.module.count.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.scandit.datacapture.core.internal.sdk.utils.PixelExtensionsKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class r extends LinearLayout {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f4659h = PixelExtensionsKt.pxFromDp$default(-2, (Context) null, 1, (Object) null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f4660i = PixelExtensionsKt.pxFromDp$default(-5, (Context) null, 1, (Object) null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f4661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f4662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f4663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f4664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ViewPropertyAnimator f4665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewPropertyAnimator f4666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ViewPropertyAnimator f4667g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4661a = q.UP;
        setOrientation(1);
        ImageView imageView = new ImageView(context);
        addView(imageView);
        this.f4662b = imageView;
        ImageView imageView2 = new ImageView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, f4659h, 0, 0);
        imageView2.setLayoutParams(layoutParams);
        addView(imageView2);
        this.f4663c = imageView2;
        ImageView imageView3 = new ImageView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(0, f4660i, 0, 0);
        imageView3.setLayoutParams(layoutParams2);
        addView(imageView3);
        this.f4664d = imageView3;
    }

    public static final void a(r this$0, View this_with) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_with, "$this_with");
        this$0.a(this_with, 0L);
    }

    public final ViewPropertyAnimator a(final View view, long j2) {
        view.setAlpha(1.0f);
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction = view.animate().setDuration(1667L).setInterpolator(new LinearInterpolator()).alpha(0.0f).setStartDelay(j2).withEndAction(new Runnable() { // from class: com.scandit.datacapture.barcode.internal.module.count.ui.r$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                r.a(this.f$0, view);
            }
        });
        viewPropertyAnimatorWithEndAction.start();
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorWithEndAction, "with(...)");
        return viewPropertyAnimatorWithEndAction;
    }

    public final void a() {
        ViewPropertyAnimator viewPropertyAnimator = this.f4665e;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.f4666f;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimator3 = this.f4667g;
        if (viewPropertyAnimator3 != null) {
            viewPropertyAnimator3.cancel();
        }
        int iOrdinal = this.f4661a.ordinal();
        long j2 = 667;
        long j3 = 0;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            j3 = 667;
            j2 = 0;
        }
        this.f4665e = a(this.f4662b, j2);
        this.f4666f = a(this.f4663c, 333L);
        this.f4667g = a(this.f4664d, j3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPropertyAnimator viewPropertyAnimator = this.f4665e;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.f4666f;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimator3 = this.f4667g;
        if (viewPropertyAnimator3 != null) {
            viewPropertyAnimator3.cancel();
        }
        this.f4665e = null;
        this.f4666f = null;
        this.f4667g = null;
    }
}
