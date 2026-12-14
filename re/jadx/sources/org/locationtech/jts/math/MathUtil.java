package org.locationtech.jts.math;

/* JADX INFO: loaded from: classes21.dex */
public class MathUtil {
    private static final double LOG_10 = Math.log(10.0d);
    public static final double PHI_INV = (Math.sqrt(5.0d) - 1.0d) / 2.0d;

    public static double average(double d2, double d3) {
        return (d2 + d3) / 2.0d;
    }

    public static int ceil(int i2, int i3) {
        int i4 = i2 / i3;
        return i3 * i4 >= i2 ? i4 : i4 + 1;
    }

    public static double clamp(double d2, double d3, double d4) {
        if (d2 < d3) {
            return d3;
        }
        return d2 > d4 ? d4 : d2;
    }

    public static int clamp(int i2, int i3, int i4) {
        if (i2 < i3) {
            return i3;
        }
        return i2 > i4 ? i4 : i2;
    }

    public static int clampMax(int i2, int i3) {
        return i2 > i3 ? i3 : i2;
    }

    public static double log10(double d2) {
        double dLog = Math.log(d2);
        return (Double.isInfinite(dLog) || Double.isNaN(dLog)) ? dLog : dLog / LOG_10;
    }

    public static double max(double d2, double d3, double d4) {
        if (d3 > d2) {
            d2 = d3;
        }
        return d4 > d2 ? d4 : d2;
    }

    public static double max(double d2, double d3, double d4, double d5) {
        if (d3 > d2) {
            d2 = d3;
        }
        if (d4 <= d2) {
            d4 = d2;
        }
        return d5 > d4 ? d5 : d4;
    }

    public static double min(double d2, double d3, double d4, double d5) {
        if (d3 < d2) {
            d2 = d3;
        }
        if (d4 >= d2) {
            d4 = d2;
        }
        return d5 < d4 ? d5 : d4;
    }

    public static double quasirandom(double d2) {
        return quasirandom(d2, PHI_INV);
    }

    public static double quasirandom(double d2, double d3) {
        double d4 = d2 + d3;
        return d4 < 1.0d ? d4 : d4 - Math.floor(d4);
    }

    public static int wrap(int i2, int i3) {
        return i2 < 0 ? i3 - ((-i2) % i3) : i2 % i3;
    }
}
