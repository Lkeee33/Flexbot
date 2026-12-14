package com.scandit.datacapture.barcode.internal.sdk.count.ui.mapeditor.components;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.scandit.datacapture.core.internal.sdk.utils.PixelExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BinDrawable extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f5618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f5619g;

    public BinDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        float fPxFromDp = PixelExtensionsKt.pxFromDp(1.0f, context);
        this.f5613a = fPxFromDp;
        this.f5614b = PixelExtensionsKt.pxFromDp(16.0f, context) - (fPxFromDp / 2.0f);
        this.f5615c = PixelExtensionsKt.pxFromDp(4.0f, context);
        this.f5616d = PixelExtensionsKt.pxFromDp(80.0f, context);
        this.f5617e = PixelExtensionsKt.pxFromDp(20.0f, context);
        this.f5618f = new Path();
        Paint paint = new Paint();
        paint.setColor(-16777216);
        paint.setStrokeWidth(fPxFromDp);
        paint.setStyle(Paint.Style.STROKE);
        float f2 = 2 * fPxFromDp;
        paint.setPathEffect(new DashPathEffect(new float[]{f2, f2}, 0.0f));
        this.f5619g = paint;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawPath(this.f5618f, this.f5619g);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        Path path = this.f5618f;
        path.rewind();
        float f2 = this.f5613a;
        float f3 = f2 / 2.0f;
        float f4 = iWidth;
        float f5 = this.f5614b;
        path.addRoundRect(f3, f3, f4 - f3, iHeight - f3, new float[]{f5, f5, f5, f5, f5, f5, f5, f5}, Path.Direction.CW);
        float f6 = this.f5616d;
        float f7 = (f4 - f6) / 2.0f;
        float f8 = this.f5615c;
        path.moveTo(f7 - f8, f2);
        float f9 = this.f5617e;
        path.lineTo(f7, f9);
        path.lineTo(f7 + f6, f9);
        path.lineTo(f7 + f6 + f8, f2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
