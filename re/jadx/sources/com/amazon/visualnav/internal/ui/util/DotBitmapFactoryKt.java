package com.amazon.visualnav.internal.ui.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.annotation.ColorInt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: DotBitmapFactory.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a4\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0000\u001a\u0014\u0010\n\u001a\u00020\b*\u00020\u00032\u0006\u0010\u000b\u001a\u00020\bH\u0002¨\u0006\f"}, d2 = {"makeRingedDotBitmap", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "fillColor", "", "ringColor", "fillDiameterDp", "", "ringWidthDp", "dp", "value", "GranTorino_ProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DotBitmapFactoryKt {
    private static final float dp(Context context, float f2) {
        return TypedValue.applyDimension(1, f2, context.getResources().getDisplayMetrics());
    }

    public static final Bitmap makeRingedDotBitmap(Context context, @ColorInt int i2, @ColorInt int i3, float f2, float f3) {
        Intrinsics.checkNotNullParameter(context, "context");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        float fDp = dp(context, f3);
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((int) dp(context, (f3 * 2) + f2), 1);
        float f4 = iCoerceAtLeast / 2.0f;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCoerceAtLeast, iCoerceAtLeast, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setDensity(displayMetrics.densityDpi);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setColor(i3);
        canvas.drawCircle(f4, f4, f4, paint);
        paint.setColor(i2);
        canvas.drawCircle(f4, f4, f4 - fDp, paint);
        return bitmapCreateBitmap;
    }
}
