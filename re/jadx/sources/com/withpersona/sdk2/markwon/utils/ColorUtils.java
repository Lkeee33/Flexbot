package com.withpersona.sdk2.markwon.utils;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.collection.ScatterMapKt;

/* JADX INFO: loaded from: classes19.dex */
public abstract class ColorUtils {
    private ColorUtils() {
    }

    @ColorInt
    public static int applyAlpha(@ColorInt int i2, @IntRange(from = 0, to = ScatterMapKt.Sentinel) int i3) {
        return (i2 & 16777215) | (i3 << 24);
    }

    @ColorInt
    public static int blend(@ColorInt int i2, @ColorInt int i3, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        float f3 = 1.0f - f2;
        return Color.rgb((int) ((Color.red(i3) * f2) + (Color.red(i2) * f3)), (int) ((Color.green(i3) * f2) + (Color.green(i2) * f3)), (int) ((f2 * Color.blue(i3)) + (f3 * Color.blue(i2))));
    }
}
