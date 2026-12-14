package org.apache.commons.math3.util;

import java.util.Arrays;
import org.apache.commons.math3.exception.MathArithmeticException;
import org.apache.commons.math3.exception.NotFiniteNumberException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.exception.util.Localizable;
import org.apache.commons.math3.exception.util.LocalizedFormats;

/* JADX INFO: loaded from: classes20.dex */
public final class MathUtils {
    public static final double PI_SQUARED = 9.869604401089358d;
    public static final double TWO_PI = 6.283185307179586d;

    private MathUtils() {
    }

    public static void checkFinite(double d2) throws NotFiniteNumberException {
        if (Double.isInfinite(d2) || Double.isNaN(d2)) {
            throw new NotFiniteNumberException(LocalizedFormats.NOT_FINITE_NUMBER, Double.valueOf(d2), new Object[0]);
        }
    }

    public static void checkFinite(double[] dArr) throws NotFiniteNumberException {
        for (int i2 = 0; i2 < dArr.length; i2++) {
            double d2 = dArr[i2];
            if (Double.isInfinite(d2) || Double.isNaN(d2)) {
                throw new NotFiniteNumberException(LocalizedFormats.ARRAY_ELEMENT, Double.valueOf(d2), Integer.valueOf(i2));
            }
        }
    }

    public static void checkNotNull(Object obj) throws NullArgumentException {
        if (obj == null) {
            throw new NullArgumentException();
        }
    }

    public static void checkNotNull(Object obj, Localizable localizable, Object... objArr) throws NullArgumentException {
        if (obj == null) {
            throw new NullArgumentException(localizable, objArr);
        }
    }

    public static byte copySign(byte b2, byte b3) throws MathArithmeticException {
        if ((b2 >= 0 && b3 >= 0) || (b2 < 0 && b3 < 0)) {
            return b2;
        }
        if (b3 < 0 || b2 != -128) {
            return (byte) (-b2);
        }
        throw new MathArithmeticException(LocalizedFormats.OVERFLOW, new Object[0]);
    }

    public static int copySign(int i2, int i3) throws MathArithmeticException {
        if ((i2 >= 0 && i3 >= 0) || (i2 < 0 && i3 < 0)) {
            return i2;
        }
        if (i3 < 0 || i2 != Integer.MIN_VALUE) {
            return -i2;
        }
        throw new MathArithmeticException(LocalizedFormats.OVERFLOW, new Object[0]);
    }

    public static long copySign(long j2, long j3) throws MathArithmeticException {
        if ((j2 >= 0 && j3 >= 0) || (j2 < 0 && j3 < 0)) {
            return j2;
        }
        if (j3 < 0 || j2 != Long.MIN_VALUE) {
            return -j2;
        }
        throw new MathArithmeticException(LocalizedFormats.OVERFLOW, new Object[0]);
    }

    public static short copySign(short s2, short s3) throws MathArithmeticException {
        if ((s2 >= 0 && s3 >= 0) || (s2 < 0 && s3 < 0)) {
            return s2;
        }
        if (s3 < 0 || s2 != Short.MIN_VALUE) {
            return (short) (-s2);
        }
        throw new MathArithmeticException(LocalizedFormats.OVERFLOW, new Object[0]);
    }

    public static boolean equals(double d2, double d3) {
        return new Double(d2).equals(new Double(d3));
    }

    public static int hash(double d2) {
        return new Double(d2).hashCode();
    }

    public static int hash(double[] dArr) {
        return Arrays.hashCode(dArr);
    }

    public static double normalizeAngle(double d2, double d3) {
        return d2 - (FastMath.floor(((3.141592653589793d + d2) - d3) / 6.283185307179586d) * 6.283185307179586d);
    }

    public static double reduce(double d2, double d3, double d4) {
        double dAbs = FastMath.abs(d3);
        return (d2 - (FastMath.floor((d2 - d4) / dAbs) * dAbs)) - d4;
    }
}
