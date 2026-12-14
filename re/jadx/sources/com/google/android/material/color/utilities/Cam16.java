package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import androidx.core.graphics.CanvasKt$$ExternalSyntheticOutline0;
import com.amazon.geostudiogam.model.AttributeSummary$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class Cam16 {
    public final double astar;
    public final double bstar;
    public final double chroma;
    public final double hue;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final double f3214j;
    public final double jstar;
    public final double[] tempArray = {0.0d, 0.0d, 0.0d};
    static final double[][] XYZ_TO_CAM16RGB = {new double[]{0.401288d, 0.650173d, -0.051461d}, new double[]{-0.250268d, 1.204414d, 0.045854d}, new double[]{-0.002079d, 0.048952d, 0.953127d}};
    static final double[][] CAM16RGB_TO_XYZ = {new double[]{1.8620678d, -1.0112547d, 0.14918678d}, new double[]{0.38752654d, 0.62144744d, -0.00897398d}, new double[]{-0.0158415d, -0.03412294d, 1.0499644d}};

    public Cam16(double d2, double d3, double d4, double d5, double d6, double d7) {
        this.hue = d2;
        this.chroma = d3;
        this.f3214j = d4;
        this.jstar = d5;
        this.astar = d6;
        this.bstar = d7;
    }

    public static Cam16 fromInt(int i2) {
        return fromIntInViewingConditions(i2, ViewingConditions.DEFAULT);
    }

    public static Cam16 fromIntInViewingConditions(int i2, ViewingConditions viewingConditions) {
        double dLinearized = ColorUtils.linearized((16711680 & i2) >> 16);
        double dLinearized2 = ColorUtils.linearized((65280 & i2) >> 8);
        double dLinearized3 = ColorUtils.linearized(i2 & 255);
        return fromXyzInViewingConditions((0.18051042d * dLinearized3) + (0.35762064d * dLinearized2) + (0.41233895d * dLinearized), (0.0722d * dLinearized3) + (0.7152d * dLinearized2) + (0.2126d * dLinearized), (dLinearized3 * 0.95034478d) + (dLinearized2 * 0.11916382d) + (dLinearized * 0.01932141d), viewingConditions);
    }

    public static Cam16 fromJch(double d2, double d3, double d4) {
        return fromJchInViewingConditions(d2, d3, d4, ViewingConditions.DEFAULT);
    }

    private static Cam16 fromJchInViewingConditions(double d2, double d3, double d4, ViewingConditions viewingConditions) {
        double d5 = viewingConditions.f3215c;
        double d6 = d2 / 100.0d;
        Math.sqrt(d6);
        double d7 = viewingConditions.aw + 4.0d;
        double d8 = viewingConditions.flRoot * d3;
        Math.sqrt(((d3 / Math.sqrt(d6)) * viewingConditions.f3215c) / d7);
        double radians = Math.toRadians(d4);
        double d9 = (1.7000000000000002d * d2) / ((0.007d * d2) + 1.0d);
        double dLog1p = Math.log1p(d8 * 0.0228d) * 43.859649122807014d;
        return new Cam16(d4, d3, d2, d9, Math.cos(radians) * dLog1p, Math.sin(radians) * dLog1p);
    }

    public static Cam16 fromUcs(double d2, double d3, double d4) {
        return fromUcsInViewingConditions(d2, d3, d4, ViewingConditions.DEFAULT);
    }

    public static Cam16 fromUcsInViewingConditions(double d2, double d3, double d4, ViewingConditions viewingConditions) {
        double dExpm1 = (Math.expm1(Math.hypot(d3, d4) * 0.0228d) / 0.0228d) / viewingConditions.flRoot;
        double dAtan2 = Math.atan2(d4, d3) * 57.29577951308232d;
        if (dAtan2 < 0.0d) {
            dAtan2 += 360.0d;
        }
        return fromJchInViewingConditions(d2 / (1.0d - ((d2 - 100.0d) * 0.007d)), dExpm1, dAtan2, viewingConditions);
    }

    public static Cam16 fromXyzInViewingConditions(double d2, double d3, double d4, ViewingConditions viewingConditions) {
        double[][] dArr = XYZ_TO_CAM16RGB;
        double[] dArr2 = dArr[0];
        double d5 = (dArr2[2] * d4) + (dArr2[1] * d3) + (dArr2[0] * d2);
        double[] dArr3 = dArr[1];
        double d6 = (dArr3[2] * d4) + (dArr3[1] * d3) + (dArr3[0] * d2);
        double[] dArr4 = dArr[2];
        double d7 = (dArr4[2] * d4) + (dArr4[1] * d3) + (dArr4[0] * d2);
        double[] dArr5 = viewingConditions.rgbD;
        double d8 = viewingConditions.flRoot;
        double d9 = viewingConditions.f3215c;
        double d10 = viewingConditions.aw;
        double d11 = dArr5[0] * d5;
        double d12 = dArr5[1] * d6;
        double d13 = dArr5[2] * d7;
        double d14 = viewingConditions.fl;
        double dPow = Math.pow((Math.abs(d11) * d14) / 100.0d, 0.42d);
        double dPow2 = Math.pow((Math.abs(d12) * d14) / 100.0d, 0.42d);
        double dPow3 = Math.pow((Math.abs(d13) * d14) / 100.0d, 0.42d);
        double dSignum = ((Math.signum(d11) * 400.0d) * dPow) / (dPow + 27.13d);
        double dSignum2 = ((Math.signum(d12) * 400.0d) * dPow2) / (dPow2 + 27.13d);
        double dSignum3 = ((Math.signum(d13) * 400.0d) * dPow3) / (dPow3 + 27.13d);
        double d15 = ((((-12.0d) * dSignum2) + (dSignum * 11.0d)) + dSignum3) / 11.0d;
        double dM = CanvasKt$$ExternalSyntheticOutline0.m(dSignum3, 2.0d, dSignum + dSignum2, 9.0d);
        double d16 = dSignum2 * 20.0d;
        double dM2 = AttributeSummary$$ExternalSyntheticOutline0.m(dSignum3, 21.0d, (dSignum * 20.0d) + d16, 20.0d);
        double d17 = (((dSignum * 40.0d) + d16) + dSignum3) / 20.0d;
        double degrees = Math.toDegrees(Math.atan2(dM, d15));
        if (degrees < 0.0d) {
            degrees += 360.0d;
        } else if (degrees >= 360.0d) {
            degrees -= 360.0d;
        }
        double d18 = degrees;
        double radians = Math.toRadians(d18);
        double dPow4 = Math.pow((d17 * viewingConditions.nbb) / d10, viewingConditions.f3217z * d9) * 100.0d;
        double d19 = dPow4 / 100.0d;
        Math.sqrt(d19);
        double d20 = d10 + 4.0d;
        double dPow5 = Math.pow((Math.hypot(d15, dM) * (viewingConditions.ncb * (viewingConditions.nc * (((Math.cos(Math.toRadians(d18 < 20.14d ? d18 + 360.0d : d18) + 2.0d) + 3.8d) * 0.25d) * 3846.153846153846d)))) / (dM2 + 0.305d), 0.9d) * Math.pow(1.64d - Math.pow(0.29d, viewingConditions.f3216n), 0.73d);
        double dSqrt = Math.sqrt(d19) * dPow5;
        Math.sqrt((dPow5 * d9) / d20);
        double d21 = (1.7000000000000002d * dPow4) / ((0.007d * dPow4) + 1.0d);
        double dLog1p = Math.log1p(d8 * dSqrt * 0.0228d) * 43.859649122807014d;
        return new Cam16(d18, dSqrt, dPow4, d21, Math.cos(radians) * dLog1p, Math.sin(radians) * dLog1p);
    }
}
