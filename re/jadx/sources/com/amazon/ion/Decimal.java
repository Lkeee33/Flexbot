package com.amazon.ion;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;

/* JADX INFO: loaded from: classes24.dex */
public class Decimal extends BigDecimal {
    private static final long serialVersionUID = 1;
    public static final Decimal ZERO = new Decimal(0);
    public static final Decimal NEGATIVE_ZERO = new NegativeZero(0);

    public static final class NegativeZero extends Decimal {
        private static final long serialVersionUID = 1;

        private NegativeZero(int i2) {
            super(BigInteger.ZERO, i2);
        }

        private NegativeZero(int i2, MathContext mathContext) {
            super(BigInteger.ZERO, i2, mathContext);
        }

        @Override // java.math.BigDecimal
        public BigDecimal abs() {
            return new BigDecimal(unscaledValue(), scale());
        }

        @Override // java.math.BigDecimal
        public BigDecimal abs(MathContext mathContext) {
            return new BigDecimal(unscaledValue(), scale(), mathContext);
        }

        @Override // java.math.BigDecimal, java.lang.Number
        public double doubleValue() {
            double dDoubleValue = super.doubleValue();
            return Double.compare(0.0d, dDoubleValue) <= 0 ? dDoubleValue * (-1.0d) : dDoubleValue;
        }

        @Override // java.math.BigDecimal, java.lang.Number
        public float floatValue() {
            float fFloatValue = super.floatValue();
            return Float.compare(0.0f, fFloatValue) <= 0 ? fFloatValue * (-1.0f) : fFloatValue;
        }

        @Override // java.math.BigDecimal
        public String toEngineeringString() {
            return "-" + super.toEngineeringString();
        }

        @Override // java.math.BigDecimal
        public String toPlainString() {
            return "-" + super.toPlainString();
        }

        @Override // java.math.BigDecimal
        public String toString() {
            return "-" + super.toString();
        }
    }

    private Decimal(double d2) {
        super(d2);
    }

    private Decimal(double d2, MathContext mathContext) {
        super(d2, mathContext);
    }

    private Decimal(int i2) {
        super(i2);
    }

    private Decimal(int i2, MathContext mathContext) {
        super(i2, mathContext);
    }

    private Decimal(long j2) {
        super(j2);
    }

    private Decimal(long j2, MathContext mathContext) {
        super(j2, mathContext);
    }

    private Decimal(String str) {
        super(str);
    }

    private Decimal(String str, MathContext mathContext) {
        super(str, mathContext);
    }

    private Decimal(BigInteger bigInteger) {
        super(bigInteger);
    }

    private Decimal(BigInteger bigInteger, int i2) {
        super(bigInteger, i2);
    }

    private Decimal(BigInteger bigInteger, int i2, MathContext mathContext) {
        super(bigInteger, i2, mathContext);
    }

    private Decimal(BigInteger bigInteger, MathContext mathContext) {
        super(bigInteger, mathContext);
    }

    private Decimal(char[] cArr) {
        super(cArr);
    }

    private Decimal(char[] cArr, int i2, int i3) {
        super(cArr, i2, i3);
    }

    private Decimal(char[] cArr, int i2, int i3, MathContext mathContext) {
        super(cArr, i2, i3, mathContext);
    }

    private Decimal(char[] cArr, MathContext mathContext) {
        super(cArr, mathContext);
    }

    public static BigDecimal bigDecimalValue(BigDecimal bigDecimal) {
        return (bigDecimal == null || bigDecimal.getClass() == BigDecimal.class) ? bigDecimal : new BigDecimal(bigDecimal.unscaledValue(), bigDecimal.scale());
    }

    public static boolean equals(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        return isNegativeZero(bigDecimal) == isNegativeZero(bigDecimal2) && bigDecimal.equals(bigDecimal2);
    }

    public static boolean isNegativeZero(BigDecimal bigDecimal) {
        return bigDecimal.getClass() == NegativeZero.class;
    }

    public static Decimal negativeZero(int i2) {
        return new NegativeZero(i2);
    }

    public static Decimal negativeZero(int i2, MathContext mathContext) {
        return new NegativeZero(i2, mathContext);
    }

    public static Decimal valueOf(double d2) {
        return Double.compare(d2, -0.0d) == 0 ? new NegativeZero(1) : new Decimal(Double.toString(d2));
    }

    public static Decimal valueOf(double d2, MathContext mathContext) {
        return Double.compare(d2, -0.0d) == 0 ? new NegativeZero(1, mathContext) : new Decimal(Double.toString(d2), mathContext);
    }

    public static Decimal valueOf(int i2) {
        return new Decimal(i2);
    }

    public static Decimal valueOf(int i2, MathContext mathContext) {
        return new Decimal(i2, mathContext);
    }

    public static Decimal valueOf(long j2) {
        return new Decimal(j2);
    }

    public static Decimal valueOf(long j2, MathContext mathContext) {
        return new Decimal(j2, mathContext);
    }

    public static Decimal valueOf(String str) {
        boolean zStartsWith = str.startsWith("-");
        Decimal decimal = new Decimal(str);
        return (zStartsWith && decimal.signum() == 0) ? new NegativeZero(decimal.scale()) : decimal;
    }

    public static Decimal valueOf(String str, MathContext mathContext) {
        boolean zStartsWith = str.startsWith("-");
        Decimal decimal = new Decimal(str, mathContext);
        return (zStartsWith && decimal.signum() == 0) ? new NegativeZero(decimal.scale(), mathContext) : decimal;
    }

    public static Decimal valueOf(BigDecimal bigDecimal) {
        return (bigDecimal == null || (bigDecimal instanceof Decimal)) ? (Decimal) bigDecimal : new Decimal(bigDecimal.unscaledValue(), bigDecimal.scale());
    }

    public static Decimal valueOf(BigDecimal bigDecimal, MathContext mathContext) {
        return new Decimal(bigDecimal.unscaledValue(), bigDecimal.scale(), mathContext);
    }

    public static Decimal valueOf(BigInteger bigInteger) {
        return new Decimal(bigInteger);
    }

    public static Decimal valueOf(BigInteger bigInteger, int i2) {
        return new Decimal(bigInteger, i2);
    }

    public static Decimal valueOf(BigInteger bigInteger, int i2, MathContext mathContext) {
        return new Decimal(bigInteger, i2, mathContext);
    }

    public static Decimal valueOf(BigInteger bigInteger, MathContext mathContext) {
        return new Decimal(bigInteger, mathContext);
    }

    public final BigDecimal bigDecimalValue() {
        return new BigDecimal(unscaledValue(), scale());
    }

    public final boolean isNegativeZero() {
        return getClass() == NegativeZero.class;
    }
}
