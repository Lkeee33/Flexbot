package com.google.android.material.search;

import android.animation.ValueAnimator;
import com.amazon.visualnav.internal.ui.views.NavigationBannerDrawerHandler;
import com.google.android.material.internal.FadeThroughDrawable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class SearchViewAnimationHelper$$ExternalSyntheticLambda3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SearchViewAnimationHelper$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                SearchViewAnimationHelper.lambda$addFadeThroughDrawableAnimatorIfNeeded$5((FadeThroughDrawable) obj, valueAnimator);
                break;
            default:
                NavigationBannerDrawerHandler.animateHeight$lambda$0$0((NavigationBannerDrawerHandler) obj, valueAnimator);
                break;
        }
    }
}
