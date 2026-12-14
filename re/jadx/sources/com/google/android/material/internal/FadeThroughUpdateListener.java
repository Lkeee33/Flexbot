package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.ActionMenuView;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class FadeThroughUpdateListener implements ValueAnimator.AnimatorUpdateListener {
    public final float[] alphas = new float[2];

    @Nullable
    public final View fadeInView;

    @Nullable
    public final View fadeOutView;

    public FadeThroughUpdateListener(@Nullable ActionMenuView actionMenuView, @Nullable ActionMenuView actionMenuView2) {
        this.fadeOutView = actionMenuView;
        this.fadeInView = actionMenuView2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float[] fArr = this.alphas;
        FadeThroughUtils.calculateFadeOutAndInAlphas(fFloatValue, fArr);
        View view = this.fadeOutView;
        if (view != null) {
            view.setAlpha(fArr[0]);
        }
        View view2 = this.fadeInView;
        if (view2 != null) {
            view2.setAlpha(fArr[1]);
        }
    }
}
