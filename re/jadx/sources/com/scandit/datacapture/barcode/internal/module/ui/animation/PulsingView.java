package com.scandit.datacapture.barcode.internal.module.ui.animation;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class PulsingView extends View implements Animatable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f5487h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f5490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AnimatorSet f5491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Path f5492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f5494g;

    public PulsingView(Context context, int i2, int i3, int[] iArr) {
        Path path;
        super(context);
        this.f5488a = i2;
        this.f5489b = i3;
        this.f5490c = iArr;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(iArr);
        gradientDrawable.setGradientType(1);
        gradientDrawable.setShape(1);
        gradientDrawable.setGradientRadius(i2 / 2.0f);
        setBackground(gradientDrawable);
        setVisibility(8);
        if (i3 == 0) {
            path = null;
        } else {
            path = new Path();
            float f2 = i2 / 2;
            path.addCircle(f2, f2, i3 / 2, Path.Direction.CW);
        }
        this.f5492e = path;
    }

    public static final void a(PulsingView pulsingView) {
        if (pulsingView.f5493f) {
            pulsingView.setVisibility(0);
            pulsingView.setAlpha(1.0f);
            pulsingView.f5494g = 0.0f;
            pulsingView.invalidate();
            pulsingView.a(new a(pulsingView));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(PulsingView this$0, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.f5494g = ((Float) animatedValue).floatValue();
        this$0.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(PulsingView this$0, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.setAlpha(((Float) animatedValue).floatValue());
    }

    public final void a(a aVar) {
        AnimatorSet animatorSet = this.f5491d;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
        valueAnimatorOfFloat.setDuration(1000L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.scandit.datacapture.barcode.internal.module.ui.animation.PulsingView$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PulsingView.a(this.f$0, valueAnimator);
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.setStartDelay(600L);
        valueAnimatorOfFloat2.setDuration(400L);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.scandit.datacapture.barcode.internal.module.ui.animation.PulsingView$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PulsingView.b(this.f$0, valueAnimator);
            }
        });
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet2.addListener(new b(this, aVar));
        animatorSet2.start();
        this.f5491d = animatorSet2;
    }

    public final void a(int[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Arrays.equals(this.f5490c, value)) {
            return;
        }
        this.f5490c = value;
        Drawable background = getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable == null) {
            return;
        }
        gradientDrawable.setColors(value);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.save();
        Path path = this.f5492e;
        if (path != null) {
            canvas.clipOutPath(path);
        }
        float f2 = this.f5488a / 2.0f;
        float f3 = this.f5494g;
        canvas.scale(f3, f3, f2, f2);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f5493f;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z2 = this.f5493f;
        if (z2 && z2) {
            setVisibility(0);
            setAlpha(1.0f);
            this.f5494g = 0.0f;
            invalidate();
            a(new a(this));
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.f5491d;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.f5491d = null;
        setVisibility(8);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (this.f5493f) {
            return;
        }
        this.f5493f = true;
        if (isAttachedToWindow()) {
            setVisibility(0);
            if (this.f5493f) {
                setVisibility(0);
                setAlpha(1.0f);
                this.f5494g = 0.0f;
                invalidate();
                a(new a(this));
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        AnimatorSet animatorSet = this.f5491d;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.f5491d = null;
        setVisibility(8);
        this.f5493f = false;
    }
}
