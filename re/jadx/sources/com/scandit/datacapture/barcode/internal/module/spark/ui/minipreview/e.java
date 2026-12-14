package com.scandit.datacapture.barcode.internal.module.spark.ui.minipreview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import io.ktor.http.Url$encodedPathAndQuery$2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class e extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f5400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f5401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Url$encodedPathAndQuery$2 f5402c;

    public e(ValueAnimator valueAnimator, ValueAnimator valueAnimator2, Url$encodedPathAndQuery$2 url$encodedPathAndQuery$2) {
        this.f5400a = valueAnimator;
        this.f5401b = valueAnimator2;
        this.f5402c = url$encodedPathAndQuery$2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.f5400a.removeAllUpdateListeners();
        this.f5401b.removeAllUpdateListeners();
        animation.removeAllListeners();
        this.f5402c.invoke();
    }
}
