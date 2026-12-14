package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class ViewingConditions {
    public static final ViewingConditions DEFAULT = defaultWithBackgroundLstar(50.0d);
    public final double aw;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f3215c;
    public final double fl;
    public final double flRoot;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final double f3216n;
    public final double nbb;
    public final double nc;
    public final double ncb;
    public final double[] rgbD;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final double f3217z;

    public ViewingConditions(double d2, double d3, double d4, double d5, double d6, double d7, double[] dArr, double d8, double d9, double d10) {
        this.f3216n = d2;
        this.aw = d3;
        this.nbb = d4;
        this.ncb = d5;
        this.f3215c = d6;
        this.nc = d7;
        this.rgbD = dArr;
        this.fl = d8;
        this.flRoot = d9;
        this.f3217z = d10;
    }

    public static ViewingConditions defaultWithBackgroundLstar(double d2) {
        return make(ColorUtils.whitePointD65(), (ColorUtils.yFromLstar(50.0d) * 63.66197723675813d) / 100.0d, d2, 2.0d, false);
    }

    public static ViewingConditions make(double[] dArr, double d2, double d3, double d4, boolean z2) {
        double dMax = Math.max(0.1d, d3);
        double[][] dArr2 = Cam16.XYZ_TO_CAM16RGB;
        double d5 = dArr[0];
        double[] dArr3 = dArr2[0];
        double d6 = dArr3[0] * d5;
        double d7 = dArr[1];
        double d8 = (dArr3[1] * d7) + d6;
        double d9 = dArr[2];
        double d10 = (dArr3[2] * d9) + d8;
        double[] dArr4 = dArr2[1];
        double d11 = (dArr4[2] * d9) + (dArr4[1] * d7) + (dArr4[0] * d5);
        double[] dArr5 = dArr2[2];
        double d12 = (d9 * dArr5[2]) + (d7 * dArr5[1]) + (d5 * dArr5[0]);
        double d13 = (d4 / 10.0d) + 0.8d;
        double dLerp = d13 >= 0.9d ? MathUtils.lerp(0.59d, 0.69d, (d13 - 0.9d) * 10.0d) : MathUtils.lerp(0.525d, 0.59d, (d13 - 0.8d) * 10.0d);
        double dClampDouble = MathUtils.clampDouble(0.0d, 1.0d, z2 ? 1.0d : (1.0d - (Math.exp(((-d2) - 42.0d) / 92.0d) * 0.2777777777777778d)) * d13);
        double[] dArr6 = {(((100.0d / d10) * dClampDouble) + 1.0d) - dClampDouble, (((100.0d / d11) * dClampDouble) + 1.0d) - dClampDouble, (((100.0d / d12) * dClampDouble) + 1.0d) - dClampDouble};
        double d14 = 5.0d * d2;
        double d15 = 1.0d / (d14 + 1.0d);
        double d16 = d15 * d15 * d15 * d15;
        double d17 = 1.0d - d16;
        double dCbrt = (Math.cbrt(d14) * 0.1d * d17 * d17) + (d16 * d2);
        double dYFromLstar = ColorUtils.yFromLstar(dMax) / dArr[1];
        double dSqrt = Math.sqrt(dYFromLstar) + 1.48d;
        double dPow = 0.725d / Math.pow(dYFromLstar, 0.2d);
        double[] dArr7 = {Math.pow(((dArr6[0] * dCbrt) * d10) / 100.0d, 0.42d), Math.pow(((dArr6[1] * dCbrt) * d11) / 100.0d, 0.42d), Math.pow(((dArr6[2] * dCbrt) * d12) / 100.0d, 0.42d)};
        double d18 = dArr7[0];
        double d19 = (d18 * 400.0d) / (d18 + 27.13d);
        double d20 = dArr7[1];
        double d21 = (d20 * 400.0d) / (d20 + 27.13d);
        double d22 = dArr7[2];
        double[] dArr8 = {d19, d21, (400.0d * d22) / (d22 + 27.13d)};
        return new ViewingConditions(dYFromLstar, ((dArr8[2] * 0.05d) + (dArr8[0] * 2.0d) + dArr8[1]) * dPow, dPow, dPow, dLerp, d13, dArr6, dCbrt, Math.pow(dCbrt, 0.25d), dSqrt);
    }
}
