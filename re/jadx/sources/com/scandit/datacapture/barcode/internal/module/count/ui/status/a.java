package com.scandit.datacapture.barcode.internal.module.count.ui.status;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class a extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f4668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f4669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearGradient f4670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f4671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f4673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ValueAnimator f4674g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setStrokeWidth(0.0f);
        this.f4668a = paint;
        this.f4669b = new Matrix();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(1500L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.scandit.datacapture.barcode.internal.module.count.ui.status.a$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                a.a(this.f$0, valueAnimator);
            }
        });
        this.f4674g = valueAnimatorOfFloat;
    }

    public static final void a(a this$0, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.f4671d = ((Float) animatedValue).floatValue();
        Matrix matrix = this$0.f4669b;
        matrix.reset();
        matrix.postTranslate(this$0.f4673f * this$0.f4671d, 0.0f);
        LinearGradient linearGradient = this$0.f4670c;
        if (linearGradient != null) {
            linearGradient.setLocalMatrix(matrix);
        }
        this$0.invalidate();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.f4674g.cancel();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f2 = this.f4672e;
        canvas.drawCircle(f2, f2, f2, this.f4668a);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        float f2 = i2;
        this.f4672e = f2 / 2.0f;
        this.f4673f = f2 * 2.0f;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.f4673f, 0.0f, new int[]{-1, -16777216, -1}, (float[]) null, Shader.TileMode.REPEAT);
        this.f4670c = linearGradient;
        this.f4668a.setShader(linearGradient);
        this.f4674g.start();
    }
}
