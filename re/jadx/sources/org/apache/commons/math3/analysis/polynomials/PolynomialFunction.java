package org.apache.commons.math3.analysis.polynomials;

import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.io.Serializable;
import java.util.Arrays;
import org.apache.commons.math3.exception.NoDataException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathUtils;
import org.webrtc.WebrtcBuildVersion;

/* JADX INFO: loaded from: classes20.dex */
public final class PolynomialFunction implements Serializable {
    private static final long serialVersionUID = -7726511984200295583L;
    public final double[] coefficients;

    public PolynomialFunction(double[] dArr) throws NullArgumentException, NoDataException {
        MathUtils.checkNotNull(dArr);
        int length = dArr.length;
        if (length == 0) {
            throw new NoDataException(LocalizedFormats.EMPTY_POLYNOMIALS_COEFFICIENTS_ARRAY);
        }
        while (length > 1 && dArr[length - 1] == 0.0d) {
            length--;
        }
        double[] dArr2 = new double[length];
        this.coefficients = dArr2;
        System.arraycopy(dArr, 0, dArr2, 0, length);
    }

    public static double[] differentiate(double[] dArr) throws NullArgumentException, NoDataException {
        MathUtils.checkNotNull(dArr);
        int length = dArr.length;
        if (length == 0) {
            throw new NoDataException(LocalizedFormats.EMPTY_POLYNOMIALS_COEFFICIENTS_ARRAY);
        }
        if (length == 1) {
            return new double[]{0.0d};
        }
        int i2 = length - 1;
        double[] dArr2 = new double[i2];
        while (i2 > 0) {
            dArr2[i2 - 1] = ((double) i2) * dArr[i2];
            i2--;
        }
        return dArr2;
    }

    public static double evaluate(double[] dArr, double d2) throws NullArgumentException, NoDataException {
        MathUtils.checkNotNull(dArr);
        int length = dArr.length;
        if (length == 0) {
            throw new NoDataException(LocalizedFormats.EMPTY_POLYNOMIALS_COEFFICIENTS_ARRAY);
        }
        double d3 = dArr[length - 1];
        for (int i2 = length - 2; i2 >= 0; i2--) {
            d3 = (d3 * d2) + dArr[i2];
        }
        return d3;
    }

    private static String toString(double d2) {
        String string = Double.toString(d2);
        return string.endsWith(".0") ? MetricSchema$$ExternalSyntheticOutline2.m(2, 0, string) : string;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PolynomialFunction) && Arrays.equals(this.coefficients, ((PolynomialFunction) obj).coefficients);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.coefficients) + 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        double[] dArr = this.coefficients;
        double d2 = dArr[0];
        if (d2 != 0.0d) {
            sb.append(toString(d2));
        } else if (dArr.length == 1) {
            return WebrtcBuildVersion.maint_version;
        }
        for (int i2 = 1; i2 < dArr.length; i2++) {
            if (dArr[i2] != 0.0d) {
                if (sb.length() > 0) {
                    if (dArr[i2] < 0.0d) {
                        sb.append(" - ");
                    } else {
                        sb.append(" + ");
                    }
                } else if (dArr[i2] < 0.0d) {
                    sb.append("-");
                }
                double dAbs = FastMath.abs(dArr[i2]);
                if (dAbs - 1.0d != 0.0d) {
                    sb.append(toString(dAbs));
                    sb.append(' ');
                }
                sb.append("x");
                if (i2 > 1) {
                    sb.append('^');
                    sb.append(Integer.toString(i2));
                }
            }
        }
        return sb.toString();
    }
}
