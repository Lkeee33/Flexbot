package org.maplibre.android.annotations;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes21.dex */
@Deprecated
public final class Bubble extends Drawable {
    public float arrowHeight;
    public float arrowPosition;
    public float arrowWidth;
    public float cornersRadius;

    @NonNull
    public Paint paint;

    @NonNull
    public Path path;
    public RectF rect;
    public Paint strokePaint;
    public Path strokePath;
    public float strokeWidth;

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        if (this.strokeWidth > 0.0f) {
            canvas.drawPath(this.strokePath, this.strokePaint);
        }
        canvas.drawPath(this.path, this.paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.rect.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return (int) this.rect.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void initBottomSquarePath(@NonNull RectF rectF, @NonNull Path path, float f2) {
        path.moveTo(rectF.left + f2, rectF.top + f2);
        path.lineTo(rectF.right - f2, rectF.top + f2);
        float f3 = rectF.right - f2;
        float f4 = rectF.bottom;
        float f5 = this.arrowHeight;
        path.lineTo(f3, (f4 - f5) - f2);
        float f6 = rectF.left;
        float f7 = this.arrowWidth;
        float f8 = this.arrowPosition;
        float f9 = f2 / 2.0f;
        path.lineTo(((f6 + f7) + f8) - f9, (rectF.bottom - f5) - f2);
        path.lineTo((f7 / 2.0f) + rectF.left + f8, (rectF.bottom - f2) - f2);
        path.lineTo(rectF.left + f8 + f9, (rectF.bottom - f5) - f2);
        path.lineTo(rectF.left + f8 + f2, (rectF.bottom - f5) - f2);
        path.lineTo(rectF.left + f2, (rectF.bottom - f5) - f2);
        path.lineTo(rectF.left + f2, rectF.top + f2);
        path.close();
    }

    public final void initLeftSquarePath(@NonNull RectF rectF, @NonNull Path path, float f2) {
        float f3 = this.arrowWidth;
        path.moveTo(rectF.left + f3 + f2, rectF.top + f2);
        path.lineTo(rectF.width() - f2, rectF.top + f2);
        path.lineTo(rectF.right - f2, rectF.bottom - f2);
        path.lineTo(rectF.left + f3 + f2, rectF.bottom - f2);
        float f4 = rectF.left + f3 + f2;
        float f5 = this.arrowHeight;
        float f6 = this.arrowPosition;
        float f7 = f2 / 2.0f;
        path.lineTo(f4, (f5 + f6) - f7);
        path.lineTo(rectF.left + f2 + f2, (f5 / 2.0f) + f6);
        path.lineTo(rectF.left + f3 + f2, f6 + f7);
        path.lineTo(rectF.left + f3 + f2, rectF.top + f2);
        path.close();
    }

    public final void initPath(@NonNull ArrowDirection arrowDirection, @NonNull Path path, float f2) {
        float f3 = this.arrowPosition;
        float f4 = this.arrowWidth;
        float f5 = this.arrowHeight;
        float f6 = this.cornersRadius;
        RectF rectF = this.rect;
        int i2 = arrowDirection.value;
        if (i2 == 0) {
            if (f6 <= 0.0f) {
                initLeftSquarePath(rectF, path, f2);
                return;
            }
            if (f2 > 0.0f && f2 > f6) {
                initLeftSquarePath(rectF, path, f2);
                return;
            }
            path.moveTo(rectF.left + f4 + f6 + f2, rectF.top + f2);
            path.lineTo((rectF.width() - f6) - f2, rectF.top + f2);
            float f7 = rectF.right;
            float f8 = rectF.top;
            path.arcTo(new RectF(f7 - f6, f8 + f2, f7 - f2, f8 + f6), 270.0f, 90.0f);
            path.lineTo(rectF.right - f2, (rectF.bottom - f6) - f2);
            float f9 = rectF.right;
            float f10 = rectF.bottom;
            path.arcTo(new RectF(f9 - f6, f10 - f6, f9 - f2, f10 - f2), 0.0f, 90.0f);
            path.lineTo(rectF.left + f4 + f6 + f2, rectF.bottom - f2);
            float f11 = rectF.left;
            float f12 = rectF.bottom;
            path.arcTo(new RectF(f11 + f4 + f2, f12 - f6, f11 + f6 + f4, f12 - f2), 90.0f, 90.0f);
            float f13 = f2 / 2.0f;
            path.lineTo(rectF.left + f4 + f2, (f5 + f3) - f13);
            path.lineTo(rectF.left + f2 + f2, (f5 / 2.0f) + f3);
            path.lineTo(rectF.left + f4 + f2, f3 + f13);
            path.lineTo(rectF.left + f4 + f2, rectF.top + f6 + f2);
            float f14 = rectF.left;
            float f15 = rectF.top;
            path.arcTo(new RectF(f14 + f4 + f2, f2 + f15, f14 + f6 + f4, f6 + f15), 180.0f, 90.0f);
            path.close();
            return;
        }
        if (i2 == 1) {
            if (f6 <= 0.0f) {
                initRightSquarePath(rectF, path, f2);
                return;
            }
            if (f2 > 0.0f && f2 > f6) {
                initRightSquarePath(rectF, path, f2);
                return;
            }
            path.moveTo(rectF.left + f6 + f2, rectF.top + f2);
            path.lineTo(((rectF.width() - f6) - f4) - f2, rectF.top + f2);
            float f16 = rectF.right;
            float f17 = rectF.top;
            path.arcTo(new RectF((f16 - f6) - f4, f17 + f2, (f16 - f4) - f2, f17 + f6), 270.0f, 90.0f);
            float f18 = f2 / 2.0f;
            path.lineTo((rectF.right - f4) - f2, f3 + f18);
            path.lineTo((rectF.right - f2) - f2, (f5 / 2.0f) + f3);
            path.lineTo((rectF.right - f4) - f2, (f3 + f5) - f18);
            path.lineTo((rectF.right - f4) - f2, (rectF.bottom - f6) - f2);
            float f19 = rectF.right;
            float f20 = rectF.bottom;
            path.arcTo(new RectF((f19 - f6) - f4, f20 - f6, (f19 - f4) - f2, f20 - f2), 0.0f, 90.0f);
            path.lineTo(rectF.left + f4 + f2, rectF.bottom - f2);
            float f21 = rectF.left;
            float f22 = rectF.bottom;
            path.arcTo(new RectF(f21 + f2, f22 - f6, f21 + f6, f22 - f2), 90.0f, 90.0f);
            float f23 = rectF.left;
            float f24 = rectF.top;
            path.arcTo(new RectF(f23 + f2, f2 + f24, f23 + f6, f6 + f24), 180.0f, 90.0f);
            path.close();
            return;
        }
        if (i2 == 2) {
            if (f6 <= 0.0f) {
                initTopSquarePath(rectF, path, f2);
                return;
            }
            if (f2 > 0.0f && f2 > f6) {
                initTopSquarePath(rectF, path, f2);
                return;
            }
            path.moveTo(Math.min(f3, f6) + rectF.left + f2, rectF.top + f5 + f2);
            float f25 = f2 / 2.0f;
            path.lineTo(rectF.left + f3 + f25, rectF.top + f5 + f2);
            path.lineTo((f4 / 2.0f) + rectF.left + f3, rectF.top + f2 + f2);
            path.lineTo(((rectF.left + f4) + f3) - f25, rectF.top + f5 + f2);
            path.lineTo((rectF.right - f6) - f2, rectF.top + f5 + f2);
            float f26 = rectF.right;
            float f27 = rectF.top;
            path.arcTo(new RectF(f26 - f6, f27 + f5 + f2, f26 - f2, f27 + f6 + f5), 270.0f, 90.0f);
            path.lineTo(rectF.right - f2, (rectF.bottom - f6) - f2);
            float f28 = rectF.right;
            float f29 = rectF.bottom;
            path.arcTo(new RectF(f28 - f6, f29 - f6, f28 - f2, f29 - f2), 0.0f, 90.0f);
            path.lineTo(rectF.left + f6 + f2, rectF.bottom - f2);
            float f30 = rectF.left;
            float f31 = rectF.bottom;
            path.arcTo(new RectF(f30 + f2, f31 - f6, f30 + f6, f31 - f2), 90.0f, 90.0f);
            path.lineTo(rectF.left + f2, rectF.top + f5 + f6 + f2);
            float f32 = rectF.left;
            float f33 = rectF.top;
            path.arcTo(new RectF(f32 + f2, f33 + f5 + f2, f32 + f6, f6 + f33 + f5), 180.0f, 90.0f);
            path.close();
            return;
        }
        if (i2 != 3) {
            return;
        }
        if (f6 <= 0.0f) {
            initBottomSquarePath(rectF, path, f2);
            return;
        }
        if (f2 > 0.0f && f2 > f6) {
            initBottomSquarePath(rectF, path, f2);
            return;
        }
        path.moveTo(rectF.left + f6 + f2, rectF.top + f2);
        path.lineTo((rectF.width() - f6) - f2, rectF.top + f2);
        float f34 = rectF.right;
        float f35 = rectF.top;
        path.arcTo(new RectF(f34 - f6, f35 + f2, f34 - f2, f35 + f6), 270.0f, 90.0f);
        path.lineTo(rectF.right - f2, ((rectF.bottom - f5) - f6) - f2);
        float f36 = rectF.right;
        float f37 = rectF.bottom;
        path.arcTo(new RectF(f36 - f6, (f37 - f6) - f5, f36 - f2, (f37 - f5) - f2), 0.0f, 90.0f);
        float f38 = f2 / 2.0f;
        path.lineTo(((rectF.left + f4) + f3) - f38, (rectF.bottom - f5) - f2);
        path.lineTo((f4 / 2.0f) + rectF.left + f3, (rectF.bottom - f2) - f2);
        path.lineTo(rectF.left + f3 + f38, (rectF.bottom - f5) - f2);
        path.lineTo(Math.min(f6, f3) + rectF.left + f2, (rectF.bottom - f5) - f2);
        float f39 = rectF.left;
        float f40 = rectF.bottom;
        path.arcTo(new RectF(f39 + f2, (f40 - f6) - f5, f39 + f6, (f40 - f5) - f2), 90.0f, 90.0f);
        path.lineTo(rectF.left + f2, rectF.top + f6 + f2);
        float f41 = rectF.left;
        float f42 = rectF.top;
        path.arcTo(new RectF(f41 + f2, f2 + f42, f41 + f6, f6 + f42), 180.0f, 90.0f);
        path.close();
    }

    public final void initRightSquarePath(@NonNull RectF rectF, @NonNull Path path, float f2) {
        path.moveTo(rectF.left + f2, rectF.top + f2);
        float fWidth = rectF.width();
        float f3 = this.arrowWidth;
        path.lineTo((fWidth - f3) - f2, rectF.top + f2);
        float f4 = (rectF.right - f3) - f2;
        float f5 = this.arrowPosition;
        float f6 = f2 / 2.0f;
        path.lineTo(f4, f5 + f6);
        float f7 = (rectF.right - f2) - f2;
        float f8 = this.arrowHeight;
        path.lineTo(f7, (f8 / 2.0f) + f5);
        path.lineTo((rectF.right - f3) - f2, (f5 + f8) - f6);
        path.lineTo((rectF.right - f3) - f2, rectF.bottom - f2);
        path.lineTo(rectF.left + f2, rectF.bottom - f2);
        path.lineTo(rectF.left + f2, rectF.top + f2);
        path.close();
    }

    public final void initTopSquarePath(@NonNull RectF rectF, @NonNull Path path, float f2) {
        float f3 = rectF.left;
        float f4 = this.arrowPosition;
        float f5 = rectF.top;
        float f6 = this.arrowHeight;
        path.moveTo(f3 + f4 + f2, f5 + f6 + f2);
        float f7 = f2 / 2.0f;
        path.lineTo(rectF.left + f4 + f7, rectF.top + f6 + f2);
        float f8 = rectF.left;
        float f9 = this.arrowWidth;
        path.lineTo((f9 / 2.0f) + f8 + f4, rectF.top + f2 + f2);
        path.lineTo(((rectF.left + f9) + f4) - f7, rectF.top + f6 + f2);
        path.lineTo(rectF.right - f2, rectF.top + f6 + f2);
        path.lineTo(rectF.right - f2, rectF.bottom - f2);
        path.lineTo(rectF.left + f2, rectF.bottom - f2);
        path.lineTo(rectF.left + f2, rectF.top + f6 + f2);
        path.lineTo(rectF.left + f4 + f2, rectF.top + f6 + f2);
        path.close();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.paint.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
    }
}
