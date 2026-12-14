package com.amazon.geo.mapsv2.util;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: GradientCircleDrawable.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0014J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0012\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/amazon/geo/mapsv2/util/GradientCircleDrawable;", "Landroid/graphics/drawable/Drawable;", "text", "", "<init>", "(Ljava/lang/String;)V", "fillPaint", "Landroid/graphics/Paint;", "strokePaint", "textPaint", "onBoundsChange", "", "bounds", "Landroid/graphics/Rect;", "draw", "canvas", "Landroid/graphics/Canvas;", "setAlpha", "alpha", "", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getOpacity", "Companion", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GradientCircleDrawable extends Drawable {
    public static final String GRADIENT_CIRCLE_COLOR = "#8169F8";
    public static final String GRADIENT_CIRCLE_OUTLINE_STROKE = "#745edf";
    private final Paint fillPaint;
    private final Paint strokePaint;
    private final String text;
    private final Paint textPaint;

    public GradientCircleDrawable(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        Paint paint = new Paint(1);
        this.fillPaint = paint;
        Paint paint2 = new Paint(1);
        this.strokePaint = paint2;
        Paint paint3 = new Paint(1);
        this.textPaint = paint3;
        paint.setShader(new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{Color.parseColor(GRADIENT_CIRCLE_COLOR), 0}, (float[]) null, Shader.TileMode.CLAMP));
        paint2.setColor(Color.parseColor(GRADIENT_CIRCLE_OUTLINE_STROKE));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(6.0f);
        paint2.setPathEffect(new DashPathEffect(new float[]{20.0f, 7.0f}, 0.0f));
        paint3.setColor(-1);
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        float fWidth = (bounds.width() - 8) / 2.0f;
        canvas.drawCircle(bounds.exactCenterX(), bounds.exactCenterY(), fWidth, this.fillPaint);
        canvas.drawCircle(bounds.exactCenterX(), bounds.exactCenterY(), fWidth, this.strokePaint);
        canvas.drawText(this.text, bounds.exactCenterX(), (bounds.exactCenterY() - ((this.textPaint.ascent() + this.textPaint.descent()) / 2)) + 4.0f, this.textPaint);
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.fillPaint.setShader(new RadialGradient(bounds.exactCenterX(), bounds.exactCenterY(), ((Number) RangesKt___RangesKt.coerceIn(Float.valueOf(bounds.width() / 2), Float.valueOf(1.0f), (Comparable) null)).floatValue(), new int[]{Color.parseColor(GRADIENT_CIRCLE_COLOR), 0}, (float[]) null, Shader.TileMode.CLAMP));
        this.textPaint.setTextSize(bounds.height() / 2.5f);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.fillPaint.setAlpha(alpha);
        this.strokePaint.setAlpha(alpha);
        this.textPaint.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.fillPaint.setColorFilter(colorFilter);
        this.strokePaint.setColorFilter(colorFilter);
        this.textPaint.setColorFilter(colorFilter);
    }
}
