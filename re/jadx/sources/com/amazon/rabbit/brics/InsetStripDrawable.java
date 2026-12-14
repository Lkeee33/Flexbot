package com.amazon.rabbit.brics;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.core.graphics.Insets;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InsetStripDrawable.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0003H\u0016J\u0012\u0010\u0014\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/brics/InsetStripDrawable;", "Landroid/graphics/drawable/Drawable;", "stripColor", "", "<init>", "(I)V", "getStripColor", "()I", "paint", "Landroid/graphics/Paint;", "insets", "Landroidx/core/graphics/Insets;", "updateInsets", "", "next", "draw", "canvas", "Landroid/graphics/Canvas;", "setAlpha", "alpha", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getOpacity", "RabbitAndroidBrics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InsetStripDrawable extends Drawable {
    private Insets insets;
    private final Paint paint;
    private final int stripColor;

    public InsetStripDrawable(@ColorInt int i2) {
        this.stripColor = i2;
        Paint paint = new Paint();
        paint.setColor(i2);
        this.paint = paint;
        Insets NONE = Insets.NONE;
        Intrinsics.checkNotNullExpressionValue(NONE, "NONE");
        this.insets = NONE;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        Insets insets = this.insets;
        int i2 = insets.left;
        int i3 = insets.top;
        int i4 = insets.right;
        int i5 = insets.bottom;
        if (i3 > 0) {
            float f2 = bounds.left;
            int i6 = bounds.top;
            canvas.drawRect(f2, i6, bounds.right, i6 + i3, this.paint);
        }
        if (i5 > 0) {
            float f3 = bounds.left;
            int i7 = bounds.bottom;
            canvas.drawRect(f3, i7 - i5, bounds.right, i7, this.paint);
        }
        if (i2 > 0) {
            int i8 = bounds.left;
            canvas.drawRect(i8, bounds.top + i3, i8 + i2, bounds.bottom - i5, this.paint);
        }
        if (i4 > 0) {
            int i9 = bounds.right;
            canvas.drawRect(i9 - i4, bounds.top + i3, i9, bounds.bottom - i5, this.paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated
    public int getOpacity() {
        return -3;
    }

    public final int getStripColor() {
        return this.stripColor;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.paint.setAlpha(alpha);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public final void updateInsets(Insets next) {
        Intrinsics.checkNotNullParameter(next, "next");
        if (Intrinsics.areEqual(next, this.insets)) {
            return;
        }
        this.insets = next;
        invalidateSelf();
    }
}
