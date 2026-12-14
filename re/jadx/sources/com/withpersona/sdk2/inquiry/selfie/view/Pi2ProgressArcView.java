package com.withpersona.sdk2.inquiry.selfie.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.withpersona.sdk2.inquiry.selfie.R$styleable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Pi2ProgressArcView.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000e2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/withpersona/sdk2/inquiry/selfie/view/Pi2ProgressArcView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "newColor", "", "setStrokeColor", "(I)V", "", "newWidth", "setStrokeWidth", "(F)V", "progress", "Lkotlin/Function0;", "onAnimationEnd", "setProgress", "(FLkotlin/jvm/functions/Function0;)V", "setIndeterminate", "()V", "Companion", "selfie_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Pi2ProgressArcView extends View {
    private static final float DEFAULT_CIRCLE_SIZE = 0.4f;
    private static final float DEFAULT_PROGRESS = 0.0f;
    private static final float DEFAULT_START_ANGLE = 270.0f;
    private static final int DEFAULT_STROKE_WIDTH_DP = 4;
    private static final long MAX_ANIMATION_DURATION = 1000;
    private static final float MAX_PROGRESS = 100.0f;
    private static final long ROTATION_DURATION_MS = 300;
    public float _rotation;
    public ValueAnimator animator;
    public ValueAnimator indeterminateAnimator;
    public final Paint paint;
    public float progress;
    public ValueAnimator rotateToZeroAnimator;
    public final float size;
    public final float startAngle;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Pi2ProgressArcView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Pi2ProgressArcView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Pi2ProgressArcView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        this.paint = paint;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Pi2ProgressArcView, i2, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.size = typedArrayObtainStyledAttributes.getFloat(R$styleable.Pi2ProgressArcView_pi2InnerCircleSize, 0.4f);
            this.startAngle = typedArrayObtainStyledAttributes.getFloat(R$styleable.Pi2ProgressArcView_pi2StartAngle, DEFAULT_START_ANGLE);
            this.progress = typedArrayObtainStyledAttributes.getFloat(R$styleable.Pi2ProgressArcView_pi2Progress, 0.0f);
            paint.setColor(typedArrayObtainStyledAttributes.getColor(R$styleable.Pi2ProgressArcView_pi2StrokeColor, -1));
            paint.setStrokeWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.Pi2ProgressArcView_pi2StrokeWidth, 4));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.BUTT);
            typedArrayObtainStyledAttributes.recycle();
            setWillNotDraw(false);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public /* synthetic */ Pi2ProgressArcView(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setProgress$default(Pi2ProgressArcView pi2ProgressArcView, float f2, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        pi2ProgressArcView.setProgress(f2, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setProgressInternal$lambda$8$lambda$5(Pi2ProgressArcView pi2ProgressArcView, ValueAnimator valueAnimator, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        pi2ProgressArcView.progress = ((Float) animatedValue).floatValue();
        pi2ProgressArcView.invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        float fMin = this.size * Math.min(getWidth(), getHeight());
        Paint paint = this.paint;
        float strokeWidth = fMin - (paint.getStrokeWidth() / 2);
        float f2 = width;
        float f3 = height;
        canvas.drawArc(f2 - strokeWidth, f3 - strokeWidth, f2 + strokeWidth, f3 + strokeWidth, this.startAngle + this._rotation, (this.progress * 360) / 100.0f, false, paint);
    }

    public final void setIndeterminate() {
        ValueAnimator valueAnimator = this.rotateToZeroAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.indeterminateAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        setProgressInternal(25.0f, null);
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 100.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.withpersona.sdk2.inquiry.selfie.view.Pi2ProgressArcView$setIndeterminate$1$1
            public float lastProgress;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                Object animatedValue = valueAnimatorOfFloat.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                float fAbs = Math.abs(fFloatValue - this.lastProgress);
                Pi2ProgressArcView pi2ProgressArcView = this;
                pi2ProgressArcView._rotation = (pi2ProgressArcView._rotation + fAbs) % 360;
                this.lastProgress = fFloatValue;
                pi2ProgressArcView.invalidate();
            }
        });
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(2);
        valueAnimatorOfFloat.start();
        this.indeterminateAnimator = valueAnimatorOfFloat;
    }

    public final void setProgress(float progress, Function0<Unit> onAnimationEnd) {
        ValueAnimator valueAnimator = this.indeterminateAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this._rotation != 0.0f) {
            final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 100.0f);
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.withpersona.sdk2.inquiry.selfie.view.Pi2ProgressArcView$rotateToZero$1$1
                public float lastProgress;

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    Object animatedValue = valueAnimatorOfFloat.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) animatedValue).floatValue();
                    float fAbs = Math.abs(fFloatValue - this.lastProgress);
                    Pi2ProgressArcView pi2ProgressArcView = this;
                    float f2 = pi2ProgressArcView._rotation;
                    pi2ProgressArcView._rotation = (pi2ProgressArcView._rotation + fAbs) % 360;
                    if (f2 > pi2ProgressArcView._rotation) {
                        pi2ProgressArcView._rotation = 0.0f;
                        animator.cancel();
                    }
                    this.lastProgress = fFloatValue;
                    pi2ProgressArcView.invalidate();
                }
            });
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.setRepeatCount(-1);
            valueAnimatorOfFloat.setRepeatMode(2);
            valueAnimatorOfFloat.start();
            this.rotateToZeroAnimator = valueAnimatorOfFloat;
        }
        setProgressInternal(progress, onAnimationEnd);
    }

    public final void setProgressInternal(float f2, final Function0<Unit> function0) {
        if (this.progress == f2) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f3 = this.progress;
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f3, f2);
        valueAnimatorOfFloat.setDuration((long) (1000 * (Math.abs(f2 - f3) / 100.0f)));
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.withpersona.sdk2.inquiry.selfie.view.Pi2ProgressArcView$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                Pi2ProgressArcView.setProgressInternal$lambda$8$lambda$5(this, valueAnimatorOfFloat, valueAnimator2);
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.withpersona.sdk2.inquiry.selfie.view.Pi2ProgressArcView$setProgressInternal$lambda$8$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkParameterIsNotNull(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkParameterIsNotNull(animator, "animator");
                Function0 function1 = function0;
                if (function1 != null) {
                    this.postDelayed(new Runnable(function1) { // from class: com.withpersona.sdk2.inquiry.selfie.view.Pi2ProgressArcView$sam$java_lang_Runnable$0
                        public final /* synthetic */ Function0 function;

                        {
                            Intrinsics.checkNotNullParameter(function1, "function");
                            this.function = function1;
                        }

                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.function.invoke();
                        }
                    }, 100L);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkParameterIsNotNull(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkParameterIsNotNull(animator, "animator");
            }
        });
        valueAnimatorOfFloat.start();
        this.animator = valueAnimatorOfFloat;
    }

    public final void setStrokeColor(int newColor) {
        this.paint.setColor(newColor);
    }

    public final void setStrokeWidth(float newWidth) {
        this.paint.setStrokeWidth(newWidth);
    }
}
