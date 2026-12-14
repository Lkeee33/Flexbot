package com.google.android.material.motion;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Property;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import androidx.activity.BackEventCompat;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.android.material.R$dimen;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.ClippableRoundedCornerLayout;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class MaterialMainContainerBackHelper extends MaterialBackAnimationHelper<View> {
    private static final float MIN_SCALE = 0.9f;

    @Nullable
    public float[] expandedCornerRadii;

    @Nullable
    public Rect initialHideFromClipBounds;

    @Nullable
    public Rect initialHideToClipBounds;
    public float initialTouchY;
    public final float maxTranslationY;
    public final float minEdgeGap;

    public MaterialMainContainerBackHelper(@NonNull View view) {
        super(view);
        Resources resources = view.getResources();
        this.minEdgeGap = resources.getDimension(R$dimen.m3_back_progress_main_container_min_edge_gap);
        this.maxTranslationY = resources.getDimension(R$dimen.m3_back_progress_main_container_max_translation_y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$createCornerAnimator$0(float f2, Object obj, Object obj2) {
        return lerpCornerRadii((float[]) obj, (float[]) obj2, f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$createCornerAnimator$1(ClippableRoundedCornerLayout clippableRoundedCornerLayout, ValueAnimator valueAnimator) {
        clippableRoundedCornerLayout.updateClipBoundsAndCornerRadii((float[]) valueAnimator.getAnimatedValue(), clippableRoundedCornerLayout.getLeft(), clippableRoundedCornerLayout.getTop(), clippableRoundedCornerLayout.getRight(), clippableRoundedCornerLayout.getBottom());
    }

    private static float[] lerpCornerRadii(float[] fArr, float f2, float f3) {
        return new float[]{AnimationUtils.lerp(fArr[0], f2, f3), AnimationUtils.lerp(fArr[1], f2, f3), AnimationUtils.lerp(fArr[2], f2, f3), AnimationUtils.lerp(fArr[3], f2, f3), AnimationUtils.lerp(fArr[4], f2, f3), AnimationUtils.lerp(fArr[5], f2, f3), AnimationUtils.lerp(fArr[6], f2, f3), AnimationUtils.lerp(fArr[7], f2, f3)};
    }

    private static float[] lerpCornerRadii(float[] fArr, float[] fArr2, float f2) {
        return new float[]{AnimationUtils.lerp(fArr[0], fArr2[0], f2), AnimationUtils.lerp(fArr[1], fArr2[1], f2), AnimationUtils.lerp(fArr[2], fArr2[2], f2), AnimationUtils.lerp(fArr[3], fArr2[3], f2), AnimationUtils.lerp(fArr[4], fArr2[4], f2), AnimationUtils.lerp(fArr[5], fArr2[5], f2), AnimationUtils.lerp(fArr[6], fArr2[6], f2), AnimationUtils.lerp(fArr[7], fArr2[7], f2)};
    }

    @NonNull
    public final AnimatorSet createResetScaleAndTranslationAnimator(@Nullable final View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        V v2 = this.view;
        animatorSet.playTogether(ObjectAnimator.ofFloat(v2, (Property<V, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(v2, (Property<V, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(v2, (Property<V, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(v2, (Property<V, Float>) View.TRANSLATION_Y, 0.0f));
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.motion.MaterialMainContainerBackHelper.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                View view2 = view;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }
        });
        return animatorSet;
    }

    @NonNull
    public final float[] getExpandedCornerRadii() {
        float[] fArr;
        RoundedCorner roundedCorner;
        RoundedCorner roundedCorner2;
        RoundedCorner roundedCorner3;
        RoundedCorner roundedCorner4;
        if (this.expandedCornerRadii == null) {
            V v2 = this.view;
            WindowInsets rootWindowInsets = v2.getRootWindowInsets();
            if (rootWindowInsets != null) {
                DisplayMetrics displayMetrics = v2.getResources().getDisplayMetrics();
                int i2 = displayMetrics.widthPixels;
                int i3 = displayMetrics.heightPixels;
                int[] iArr = new int[2];
                v2.getLocationOnScreen(iArr);
                int i4 = iArr[0];
                int i5 = iArr[1];
                int width = v2.getWidth();
                int height = v2.getHeight();
                int radius = (i4 == 0 && i5 == 0 && (roundedCorner4 = rootWindowInsets.getRoundedCorner(0)) != null) ? roundedCorner4.getRadius() : 0;
                int i6 = width + i4;
                int radius2 = (i6 < i2 || i5 != 0 || (roundedCorner3 = rootWindowInsets.getRoundedCorner(1)) == null) ? 0 : roundedCorner3.getRadius();
                int radius3 = (i6 < i2 || i5 + height < i3 || (roundedCorner2 = rootWindowInsets.getRoundedCorner(2)) == null) ? 0 : roundedCorner2.getRadius();
                int radius4 = (i4 != 0 || i5 + height < i3 || (roundedCorner = rootWindowInsets.getRoundedCorner(3)) == null) ? 0 : roundedCorner.getRadius();
                float f2 = radius;
                float f3 = radius2;
                float f4 = radius3;
                float f5 = radius4;
                fArr = new float[]{f2, f2, f3, f3, f4, f4, f5, f5};
            } else {
                fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
            }
            this.expandedCornerRadii = fArr;
        }
        return this.expandedCornerRadii;
    }

    public final void updateBackProgress(@NonNull BackEventCompat backEventCompat, @Nullable View view, float f2) {
        if (this.backEvent == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        BackEventCompat backEventCompat2 = this.backEvent;
        this.backEvent = backEventCompat;
        if (backEventCompat2 == null) {
            return;
        }
        if (view != null && view.getVisibility() != 4) {
            view.setVisibility(4);
        }
        boolean z2 = backEventCompat.getSwipeEdge() == 0;
        float progress = backEventCompat.getProgress();
        float touchY = backEventCompat.getTouchY();
        float interpolation = this.progressInterpolator.getInterpolation(progress);
        V v2 = this.view;
        float width = v2.getWidth();
        float height = v2.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float fLerp = AnimationUtils.lerp(1.0f, 0.9f, interpolation);
        float f3 = this.minEdgeGap;
        float fLerp2 = AnimationUtils.lerp(0.0f, Math.max(0.0f, ((width - (0.9f * width)) / 2.0f) - f3), interpolation) * (z2 ? 1 : -1);
        float fMin = Math.min(Math.max(0.0f, ((height - (fLerp * height)) / 2.0f) - f3), this.maxTranslationY);
        float f4 = touchY - this.initialTouchY;
        float fLerp3 = AnimationUtils.lerp(0.0f, fMin, Math.abs(f4) / height) * Math.signum(f4);
        if (Float.isNaN(fLerp) || Float.isNaN(fLerp2) || Float.isNaN(fLerp3)) {
            return;
        }
        v2.setScaleX(fLerp);
        v2.setScaleY(fLerp);
        v2.setTranslationX(fLerp2);
        v2.setTranslationY(fLerp3);
        if (v2 instanceof ClippableRoundedCornerLayout) {
            ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) v2;
            clippableRoundedCornerLayout.updateClipBoundsAndCornerRadii(lerpCornerRadii(getExpandedCornerRadii(), f2, interpolation), clippableRoundedCornerLayout.getLeft(), clippableRoundedCornerLayout.getTop(), clippableRoundedCornerLayout.getRight(), clippableRoundedCornerLayout.getBottom());
        }
    }
}
