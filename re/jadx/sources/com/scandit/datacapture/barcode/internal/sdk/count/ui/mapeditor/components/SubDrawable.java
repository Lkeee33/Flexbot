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
public final class SubDrawable extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f5660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f5661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Drawable f5662e;

    public SubDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f5658a = PixelExtensionsKt.pxFromDp(12.0f, context);
        this.f5659b = PixelExtensionsKt.pxFromDp(10.0f, context);
        this.f5660c = new Path();
        Paint paint = new Paint();
        paint.setColor(BinsView.DEFAULT_SUB_BACKGROUND_COLOR);
        paint.setStyle(Paint.Style.FILL);
        this.f5661d = paint;
        Drawable drawable = context.getDrawable(R$drawable.sc_map_editor_grab);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            int color = paint.getColor();
            MapEditorUtils.INSTANCE.getClass();
            drawable.setTint(MapEditorUtils.uiElementColorOnBackground(color));
        } else {
            drawable = null;
        }
        this.f5662e = drawable;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        canvas.drawPath(this.f5660c, this.f5661d);
        Drawable drawable = this.f5662e;
        if (drawable != null) {
            Rect bounds2 = drawable.getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds2, "getBounds(...)");
            float fWidth = bounds.width() - bounds2.width();
            float f2 = this.f5659b;
            canvas.save();
            canvas.translate(fWidth - f2, f2);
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
        outline.setRoundRect(0, 0, getBounds().width(), getBounds().height(), this.f5658a);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        float fWidth = bounds.width();
        float fHeight = bounds.height();
        Path path = this.f5660c;
        path.rewind();
        float f2 = this.f5658a;
        path.addRoundRect(0.0f, 0.0f, fWidth, fHeight, new float[]{f2, f2, f2, f2, f2, f2, f2, f2}, Path.Direction.CW);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
