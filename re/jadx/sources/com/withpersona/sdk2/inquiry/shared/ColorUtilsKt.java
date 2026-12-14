package com.withpersona.sdk2.inquiry.shared;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.annotation.Size;

/* JADX INFO: compiled from: ColorUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ColorUtilsKt {
    @Size(3)
    private static final float[] colorToHSL(@ColorInt int i2, @Size(3) float[] fArr) {
        float fRed = Color.red(i2) / 255.0f;
        float fGreen = Color.green(i2) / 255.0f;
        float fBlue = Color.blue(i2) / 255.0f;
        float fMax = Math.max(fRed, Math.max(fGreen, fBlue));
        float fMin = Math.min(fRed, Math.min(fGreen, fBlue));
        float f2 = fMax + fMin;
        float f3 = 2;
        float f4 = f2 / f3;
        fArr[2] = f4;
        if (fMax == fMin) {
            fArr[1] = 0.0f;
            fArr[0] = 0.0f;
            return fArr;
        }
        float f5 = fMax - fMin;
        if (f4 > 0.5f) {
            f2 = (2.0f - fMax) - fMin;
        }
        fArr[1] = f5 / f2;
        if (fMax == fRed) {
            fArr[0] = ((fGreen - fBlue) / f5) + (fGreen < fBlue ? 6 : 0);
        } else if (fMax == fGreen) {
            fArr[0] = ((fBlue - fRed) / f5) + f3;
        } else if (fMax == fBlue) {
            fArr[0] = ((fRed - fGreen) / f5) + 4;
        }
        fArr[0] = fArr[0] / 6.0f;
        return fArr;
    }

    public static /* synthetic */ float[] colorToHSL$default(int i2, float[] fArr, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            fArr = new float[3];
        }
        return colorToHSL(i2, fArr);
    }

    @ColorInt
    private static final int hslToColor(@Size(3) float[] fArr) {
        float fHue2rgb;
        float fHue2rgb2;
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        if (f3 == 0.0f) {
            fHue2rgb2 = f4;
            fHue2rgb = fHue2rgb2;
        } else {
            float f5 = f4 < 0.5f ? (1 + f3) * f4 : (f4 + f3) - (f3 * f4);
            float f6 = (2 * f4) - f5;
            float fHue2rgb3 = hue2rgb(f6, f5, f2 + 0.33333334f);
            fHue2rgb = hue2rgb(f6, f5, f2);
            fHue2rgb2 = hue2rgb(f6, f5, f2 - 0.33333334f);
            f4 = fHue2rgb3;
        }
        float f7 = 255;
        return Color.rgb((int) (f4 * f7), (int) (fHue2rgb * f7), (int) (fHue2rgb2 * f7));
    }

    private static final float hue2rgb(float f2, float f3, float f4) {
        if (f4 < 0.0f) {
            f4 += 1.0f;
        }
        if (f4 > 1.0f) {
            f4 -= 1.0f;
        }
        if (f4 < 0.16666667f) {
            return ((f3 - f2) * 6.0f * f4) + f2;
        }
        if (f4 < 0.5f) {
            return f3;
        }
        if (f4 >= 0.6666667f) {
            return f2;
        }
        return ((0.6666667f - f4) * (f3 - f2) * 6.0f) + f2;
    }

    @ColorInt
    public static final int lightenColor(@ColorInt int i2, float f2) {
        float[] fArrColorToHSL$default = colorToHSL$default(i2, null, 2, null);
        float f3 = (f2 + 1.0f) * fArrColorToHSL$default[2];
        fArrColorToHSL$default[2] = f3;
        fArrColorToHSL$default[2] = Math.max(0.0f, Math.min(f3, 1.0f));
        return hslToColor(fArrColorToHSL$default);
    }
}
