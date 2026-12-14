package com.scandit.datacapture.core.internal.sdk.ui.cardscarousel;

import android.view.animation.AnimationUtils;

/* JADX INFO: loaded from: classes19.dex */
public final class AnimatedGradientTextView$updater$1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AnimatedGradientTextView f7085a;

    public AnimatedGradientTextView$updater$1(AnimatedGradientTextView animatedGradientTextView) {
        this.f7085a = animatedGradientTextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        AnimatedGradientTextView animatedGradientTextView = this.f7085a;
        animatedGradientTextView.f7080c = ((jCurrentAnimationTimeMillis - animatedGradientTextView.f7082e) % 2500) / 2500.0f;
        animatedGradientTextView.postDelayed(this, 16L);
        animatedGradientTextView.invalidate();
    }
}
