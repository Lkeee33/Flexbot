package com.withpersona.sdk2.inquiry.governmentid.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.ColorInt;
import androidx.appcompat.R;
import com.facebook.react.uimanager.ViewProps;
import com.withpersona.sdk2.inquiry.shared.ExtensionsKt;
import com.withpersona.sdk2.inquiry.shared.ResToolsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanningView.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0013\u0018\u0000 &2\u00020\u0001:\u0001&B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bR*\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u001a\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t8\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010 \u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t8\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR$\u0010%\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0011\"\u0004\b$\u0010\u0013¨\u0006'"}, d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/view/ScanningView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "value", "cornerRadius", "F", "getCornerRadius", "()F", "setCornerRadius", "(F)V", "", "isScanningAnimationEnabled", "Z", "()Z", "setScanningAnimationEnabled", "(Z)V", "highlightColor", "I", "getHighlightColor", "()I", "setHighlightColor", "(I)V", ViewProps.BORDER_COLOR, "getBorderColor", "setBorderColor", "getStrokeWidth", "setStrokeWidth", "strokeWidth", "Companion", "government-id_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScanningView extends View {
    private static final long ANIMATION_LOOP_DURATION_MS = 4000;
    public static final int DEFAULT_CAMERA_FEED_BORDER_COLOR = -1;
    public static final double DEFAULT_CORNER_RADIUS_DP = 8.0d;
    public static final double DEFAULT_STROKE_WIDTH_DP = 3.0d;
    public float animationRotation;
    public final ValueAnimator animator;

    @ColorInt
    public int borderColor;
    public float cornerRadius;
    public SweepGradient gradient;
    public final Matrix gradientMatrix;

    @ColorInt
    public int highlightColor;
    public boolean isScanningAnimationEnabled;
    public final Paint paint;
    public Path path;

    public ScanningView(Context context) {
        super(context);
        this.gradientMatrix = new Matrix();
        this.cornerRadius = (float) ExtensionsKt.getDpToPx(8.0d);
        this.isScanningAnimationEnabled = true;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.highlightColor = ResToolsKt.getColorFromAttr$default(context2, R.attr.colorPrimary, null, false, 6, null);
        this.borderColor = -1;
        this.gradient = generateGradient();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth((float) ExtensionsKt.getDpToPx(3.0d));
        paint.setShader(this.gradient);
        this.paint = paint;
        this.path = generatePath();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(4000L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.withpersona.sdk2.inquiry.governmentid.view.ScanningView$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ScanningView.lambda$2$lambda$1(this.f$0, valueAnimator);
            }
        });
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.start();
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "apply(...)");
        this.animator = valueAnimatorOfFloat;
    }

    public ScanningView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.gradientMatrix = new Matrix();
        this.cornerRadius = (float) ExtensionsKt.getDpToPx(8.0d);
        this.isScanningAnimationEnabled = true;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.highlightColor = ResToolsKt.getColorFromAttr$default(context2, R.attr.colorPrimary, null, false, 6, null);
        this.borderColor = -1;
        this.gradient = generateGradient();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth((float) ExtensionsKt.getDpToPx(3.0d));
        paint.setShader(this.gradient);
        this.paint = paint;
        this.path = generatePath();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(4000L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.withpersona.sdk2.inquiry.governmentid.view.ScanningView$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ScanningView.lambda$2$lambda$1(this.f$0, valueAnimator);
            }
        });
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.start();
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "apply(...)");
        this.animator = valueAnimatorOfFloat;
    }

    public ScanningView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.gradientMatrix = new Matrix();
        this.cornerRadius = (float) ExtensionsKt.getDpToPx(8.0d);
        this.isScanningAnimationEnabled = true;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.highlightColor = ResToolsKt.getColorFromAttr$default(context2, R.attr.colorPrimary, null, false, 6, null);
        this.borderColor = -1;
        this.gradient = generateGradient();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth((float) ExtensionsKt.getDpToPx(3.0d));
        paint.setShader(this.gradient);
        this.paint = paint;
        this.path = generatePath();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(4000L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.withpersona.sdk2.inquiry.governmentid.view.ScanningView$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ScanningView.lambda$2$lambda$1(this.f$0, valueAnimator);
            }
        });
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.start();
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "apply(...)");
        this.animator = valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lambda$2$lambda$1(ScanningView scanningView, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction() * 360.0f;
        if (scanningView.animationRotation == animatedFraction) {
            return;
        }
        scanningView.animationRotation = animatedFraction;
        scanningView.updateMatrix();
    }

    public final SweepGradient generateGradient() {
        int[] iArr;
        if (this.isScanningAnimationEnabled) {
            int i2 = this.borderColor;
            iArr = new int[]{i2, i2, this.highlightColor};
        } else {
            int i3 = this.borderColor;
            iArr = new int[]{i3, i3, i3};
        }
        return new SweepGradient(0.5f, 0.5f, iArr, new float[]{0.0f, 0.5f, 1.0f});
    }

    public final Path generatePath() {
        Path path = new Path();
        float strokeWidth = this.paint.getStrokeWidth();
        float f2 = strokeWidth / 2.0f;
        if (getMeasuredWidth() > strokeWidth && getMeasuredHeight() > strokeWidth) {
            float measuredWidth = getMeasuredWidth() - f2;
            float measuredHeight = getMeasuredHeight() - f2;
            float f3 = this.cornerRadius;
            path.addRoundRect(f2, f2, measuredWidth, measuredHeight, new float[]{f3, f3, f3, f3, f3, f3, f3, f3}, Path.Direction.CW);
        }
        return path;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.animator.cancel();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawPath(this.path, this.paint);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.path = generatePath();
        invalidate();
        updateMatrix();
    }

    public final void setBorderColor(int i2) {
        if (this.borderColor == i2) {
            return;
        }
        this.borderColor = i2;
        updateGradient();
    }

    public final void setCornerRadius(float f2) {
        if (this.cornerRadius == f2) {
            return;
        }
        this.cornerRadius = f2;
        this.path = generatePath();
        invalidate();
    }

    public final void setHighlightColor(int i2) {
        if (this.highlightColor == i2) {
            return;
        }
        this.highlightColor = i2;
        updateGradient();
    }

    public final void setScanningAnimationEnabled(boolean z2) {
        if (this.isScanningAnimationEnabled == z2) {
            return;
        }
        this.isScanningAnimationEnabled = z2;
        updateGradient();
    }

    public final void setStrokeWidth(float f2) {
        Paint paint = this.paint;
        if (paint.getStrokeWidth() == f2) {
            return;
        }
        paint.setStrokeWidth(f2);
        invalidate();
    }

    public final void updateGradient() {
        SweepGradient sweepGradientGenerateGradient = generateGradient();
        this.gradient = sweepGradientGenerateGradient;
        this.paint.setShader(sweepGradientGenerateGradient);
        updateMatrix();
        invalidate();
    }

    public final void updateMatrix() {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int iMax = Integer.max(measuredWidth, measuredHeight);
        float f2 = this.animationRotation;
        Matrix matrix = this.gradientMatrix;
        matrix.setRotate(f2, 0.5f, 0.5f);
        float f3 = iMax;
        matrix.postScale(f3, f3);
        matrix.postTranslate((measuredWidth - iMax) / 2.0f, (measuredHeight - iMax) / 2.0f);
        this.gradient.setLocalMatrix(matrix);
        invalidate();
    }
}
