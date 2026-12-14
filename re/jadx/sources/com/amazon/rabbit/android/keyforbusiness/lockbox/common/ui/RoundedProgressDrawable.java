package com.amazon.rabbit.android.keyforbusiness.lockbox.common.ui;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.FloatRange;
import androidx.compose.runtime.internal.StabilityInferred;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoundedProgressDrawable.kt */
/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u001c\u001a\u00020\u001d2\b\b\u0001\u0010\b\u001a\u00020\u0003J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u0013H\u0016J\u0012\u0010#\u001a\u00020\u001d2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010&\u001a\u00020\u0013H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0005R$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/ui/RoundedProgressDrawable;", "Landroid/graphics/drawable/Drawable;", ViewProps.BORDER_WIDTH, "", "<init>", "(F)V", "rect", "Landroid/graphics/RectF;", "progress", "cachedSize", "cachedHalfStroke", "backgroundPaint", "Landroid/graphics/Paint;", "progressPaint", "value", "strokeWidth", "getStrokeWidth", "()F", "setStrokeWidth", "", ViewProps.BACKGROUND_COLOR, "getBackgroundColor", "()I", "setBackgroundColor", "(I)V", "progressColor", "getProgressColor", "setProgressColor", "setProgress", "", "draw", "canvas", "Landroid/graphics/Canvas;", "setAlpha", "alpha", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getOpacity", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RoundedProgressDrawable extends Drawable {
    public static final int $stable = 8;
    private int backgroundColor;
    private final Paint backgroundPaint;
    private float cachedHalfStroke;
    private float cachedSize;
    private float progress;
    private int progressColor;
    private final Paint progressPaint;
    private final RectF rect = new RectF();
    private float strokeWidth;

    public RoundedProgressDrawable(float f2) {
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        this.backgroundPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        this.progressPaint = paint2;
        this.strokeWidth = f2;
        this.cachedHalfStroke = f2 / 2;
        paint.setStrokeWidth(f2);
        paint2.setStrokeWidth(this.strokeWidth);
        paint.setColor(this.backgroundColor);
        paint2.setColor(this.progressColor);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        float fMin = Math.min(bounds.width(), bounds.height());
        this.cachedSize = fMin;
        RectF rectF = this.rect;
        int i2 = bounds.left;
        float f2 = this.cachedHalfStroke;
        int i3 = bounds.top;
        rectF.set(i2 + f2, i3 + f2, (i2 + fMin) - f2, (i3 + fMin) - f2);
        canvas.drawArc(this.rect, 0.0f, 360.0f, false, this.backgroundPaint);
        float f3 = this.progress;
        if (f3 > 0.0f) {
            canvas.drawArc(this.rect, -90.0f, f3 * 360.0f, false, this.progressPaint);
        }
    }

    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public final int getProgressColor() {
        return this.progressColor;
    }

    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.backgroundPaint.setAlpha(alpha);
        this.progressPaint.setAlpha(alpha);
        invalidateSelf();
    }

    public final void setBackgroundColor(int i2) {
        this.backgroundColor = i2;
        this.backgroundPaint.setColor(i2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.backgroundPaint.setColorFilter(colorFilter);
        this.progressPaint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public final void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float progress) {
        this.progress = progress;
        invalidateSelf();
    }

    public final void setProgressColor(int i2) {
        this.progressColor = i2;
        this.progressPaint.setColor(i2);
        invalidateSelf();
    }

    public final void setStrokeWidth(float f2) {
        this.strokeWidth = f2;
        this.cachedHalfStroke = f2 / 2;
        this.backgroundPaint.setStrokeWidth(f2);
        this.progressPaint.setStrokeWidth(f2);
        invalidateSelf();
    }
}
