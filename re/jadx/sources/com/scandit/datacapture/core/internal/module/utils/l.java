package com.scandit.datacapture.core.internal.module.utils;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class l extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f6943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f6945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bitmap f6946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f6947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f6948f;

    public l(Bitmap bitmap, float f2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.f6943a = bitmap;
        this.f6944b = f2;
        this.f6945c = new RectF(f2, f2, bitmap.getWidth(), bitmap.getHeight());
        int i2 = (int) (2 * f2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth() + i2, bitmap.getHeight() + i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setColor(1073741824);
        paint.setMaskFilter(new BlurMaskFilter(f2, BlurMaskFilter.Blur.OUTER));
        Bitmap bitmapExtractAlpha = bitmap.extractAlpha();
        Intrinsics.checkNotNullExpressionValue(bitmapExtractAlpha, "extractAlpha(...)");
        canvas.drawBitmap(bitmapExtractAlpha, f2, f2, paint);
        bitmapExtractAlpha.recycle();
        this.f6946d = bitmapCreateBitmap;
        this.f6947e = new RectF(0.0f, 0.0f, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
        this.f6948f = new Paint(3);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmap = this.f6946d;
        RectF rectF = this.f6947e;
        Paint paint = this.f6948f;
        canvas.drawBitmap(bitmap, (Rect) null, rectF, paint);
        canvas.drawBitmap(this.f6943a, (Rect) null, this.f6945c, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f6946d.getHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f6946d.getWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        Bitmap bitmap = this.f6946d;
        float width = bitmap.getWidth() / bounds.width();
        float height = bitmap.getHeight() / bounds.height();
        this.f6947e.set(bounds);
        RectF rectF = this.f6945c;
        rectF.set(bounds);
        float f2 = this.f6944b;
        rectF.inset(width * f2, f2 * height);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        Paint paint = this.f6948f;
        if (paint.getAlpha() != i2) {
            paint.setAlpha(i2);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f6948f.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
