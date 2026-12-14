package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import androidx.annotation.AnimatorRes;

/* JADX INFO: loaded from: classes12.dex */
public interface MotionStrategy {
    AnimatorSet createAnimator();

    @AnimatorRes
    int getDefaultMotionSpecResource();

    void onAnimationCancel();

    void onAnimationEnd();

    void onAnimationStart(Animator animator);

    void performNow();

    boolean shouldCancel();
}
