package com.scandit.datacapture.barcode.internal.sdk.count.ui.mapeditor.components;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.scandit.datacapture.barcode.R$drawable;
import com.scandit.datacapture.core.internal.sdk.utils.PixelExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class ToteDrawable extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f5670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f5671g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f5672h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f5673i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Drawable f5674j;

    public ToteDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f5665a = PixelExtensionsKt.pxFromDp(16.0f, context);
        this.f5666b = PixelExtensionsKt.pxFromDp(4.0f, context);
        this.f5667c = PixelExtensionsKt.pxFromDp(80.0f, context);
        this.f5668d = PixelExtensionsKt.pxFromDp(20.0f, context);
        this.f5669e = PixelExtensionsKt.pxFromDp(10.0f, context);
        this.f5670f = new Path();
        this.f5671g = new Path();
        Paint paint = new Paint();
        paint.setColor(-1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f5672h = paint;
        Paint paint2 = new Paint();
        paint2.setColor(BinsView.DEFAULT_TOTE_BACKGROUND_COLOR);
        paint2.setStyle(style);
        this.f5673i = paint2;
        Drawable drawable = context.getDrawable(R$drawable.sc_map_editor_grab);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            int color = paint2.getColor();
            MapEditorUtils.INSTANCE.getClass();
            drawable.setTint(MapEditorUtils.uiElementColorOnBackground(color));
        } else {
            drawable = null;
        }
        this.f5674j = drawable;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        float fWidth = bounds.width() - (this.f5665a * 2.0f);
        float fHeight = bounds.height() / 2.0f;
        float f2 = this.f5665a;
        canvas.drawRect(f2, 0.0f, f2 + fWidth, fHeight, this.f5672h);
        canvas.drawPath(this.f5670f, this.f5673i);
        Drawable drawable = this.f5674j;
        if (drawable != null) {
            Rect bounds2 = drawable.getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds2, "getBounds(...)");
            float fWidth2 = bounds.width() - bounds2.width();
            float f3 = this.f5669e;
            canvas.save();
            canvas.translate(fWidth2 - f3, f3);
            drawable.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Intrinsics.checkNotNullParameter(outline, "outline");
        outline.setRoundRect(0, 0, getBounds().width(), getBounds().height(), this.f5665a);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        float fWidth = bounds.width();
        float fHeight = bounds.height();
        Path path = this.f5670f;
        path.rewind();
        float f2 = this.f5667c;
        float f3 = (fWidth - f2) / 2.0f;
        float f4 = this.f5666b;
        path.moveTo(f3 - f4, 0.0f);
        float f5 = this.f5668d;
        path.lineTo(f3, f5);
        path.lineTo(f3 + f2, f5);
        path.lineTo(f3 + f2 + f4, 0.0f);
        float f6 = this.f5665a;
        float f7 = f6 * 2;
        float f8 = fWidth - f7;
        path.arcTo(f8, 0.0f, fWidth, f7, 270.0f, 90.0f, false);
        float f9 = fHeight - f7;
        path.arcTo(f8, f9, fWidth, fHeight, 0.0f, 90.0f, false);
        path.arcTo(0.0f, f9, f7, fHeight, 90.0f, 90.0f, false);
        path.arcTo(0.0f, 0.0f, f7, f7, 180.0f, 80.0f, false);
        path.close();
        Path path2 = this.f5671g;
        path2.rewind();
        path2.addRoundRect(0.0f, 0.0f, fWidth, fHeight, new float[]{f6, f6, f6, f6, f6, f6, f6, f6}, Path.Direction.CW);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
