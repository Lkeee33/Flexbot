package com.scandit.datacapture.core.internal.module.ui.hint;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class B extends Animatable2.AnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f6847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AnimatedVectorDrawable f6848b;

    public B(ImageView imageView, AnimatedVectorDrawable animatedVectorDrawable) {
        this.f6847a = imageView;
        this.f6848b = animatedVectorDrawable;
    }

    public static final void a(AnimatedVectorDrawable animation) {
        Intrinsics.checkNotNullParameter(animation, "$animation");
        animation.start();
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        this.f6847a.post(new B$$ExternalSyntheticLambda0(this.f6848b, 0));
    }
}
