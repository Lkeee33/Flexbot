package com.scandit.datacapture.barcode.internal.module.count.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.scandit.datacapture.core.internal.sdk.utils.PixelExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class j extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f4574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f4575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f4576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f4577f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f4578g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4579h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ValueAnimator f4580i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4572a = PixelExtensionsKt.pxFromDp$default(3.0f, (Context) null, 1, (Object) null);
        this.f4573b = PixelExtensionsKt.pxFromDp$default(8.0f, (Context) null, 1, (Object) null);
        this.f4574c = new Path();
        int iArgb = Color.argb(77, 255, 255, 255);
        Paint paint = new Paint();
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setColor(iArgb);
        paint.setAntiAlias(true);
        this.f4575d = paint;
        this.f4576e = new Path();
        Paint paint2 = new Paint();
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setColor(-1);
        paint2.setAntiAlias(true);
        this.f4577f = paint2;
        this.f4578g = new RectF();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 359);
        valueAnimatorOfInt.setDuration(500L);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.scandit.datacapture.barcode.internal.module.count.ui.j$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                j.b(this.f$0, valueAnimator);
            }
        });
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, 359);
        valueAnimatorOfInt2.setDuration(1000L);
        valueAnimatorOfInt2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt2.setRepeatMode(1);
        valueAnimatorOfInt2.setRepeatCount(-1);
        valueAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.scandit.datacapture.barcode.internal.module.count.ui.j$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                j.a(this.f$0, valueAnimator);
            }
        });
        this.f4580i = valueAnimatorOfInt2;
    }

    public static void a(j jVar) {
        boolean z2;
        float f2 = jVar.f4573b;
        RectF rectF = jVar.f4578g;
        Paint paint = jVar.f4575d;
        Paint paint2 = jVar.f4577f;
        boolean z3 = true;
        if (paint2.getStrokeWidth() == f2) {
            z2 = false;
        } else {
            paint2.setStrokeWidth(f2);
            z2 = true;
        }
        if (paint.getStrokeWidth() == f2) {
            z3 = z2;
        } else {
            paint.setStrokeWidth(f2);
        }
        if (z3) {
            int width = jVar.getWidth();
            float strokeWidth = paint2.getStrokeWidth() / 2;
            rectF.left = strokeWidth;
            rectF.top = strokeWidth;
            float f3 = width - strokeWidth;
            rectF.right = f3;
            rectF.bottom = f3;
            Path path = jVar.f4574c;
            path.reset();
            path.arcTo(rectF, -90.0f, 359.0f);
        }
        jVar.f4580i.start();
    }

    public static final void a(j this$0, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        float fIntValue = ((Integer) animatedValue).intValue();
        Path path = this$0.f4576e;
        path.reset();
        path.arcTo(this$0.f4578g, fIntValue - 90.0f, 30.0f);
        this$0.invalidate();
    }

    public static final void b(j this$0, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        float f2 = 359;
        this$0.f4579h = ((Integer) animatedValue).intValue() / f2;
        Path path = this$0.f4576e;
        path.reset();
        path.arcTo(this$0.f4578g, -90.0f, this$0.f4579h * f2);
        this$0.invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawPath(this.f4574c, this.f4575d);
        canvas.drawPath(this.f4576e, this.f4577f);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        float strokeWidth = this.f4577f.getStrokeWidth() / 2;
        RectF rectF = this.f4578g;
        rectF.left = strokeWidth;
        rectF.top = strokeWidth;
        float f2 = i2 - strokeWidth;
        rectF.right = f2;
        rectF.bottom = f2;
        Path path = this.f4574c;
        path.reset();
        path.arcTo(rectF, -90.0f, 359.0f);
    }
}
