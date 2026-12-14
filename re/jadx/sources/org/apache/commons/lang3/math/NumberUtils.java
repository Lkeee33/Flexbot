package org.apache.commons.lang3.math;

import androidx.collection.SieveCacheKt;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;
import org.webrtc.WebrtcBuildVersion;

/* JADX INFO: loaded from: classes20.dex */
public class NumberUtils {
    public static final Long LONG_ZERO = 0L;
    public static final Long LONG_ONE = 1L;
    public static final Long LONG_MINUS_ONE = -1L;
    public static final Integer INTEGER_ZERO = 0;
    public static final Integer INTEGER_ONE = 1;
    public static final Integer INTEGER_TWO = 2;
    public static final Integer INTEGER_MINUS_ONE = -1;
    public static final Short SHORT_ZERO = 0;
    public static final Short SHORT_ONE = 1;
    public static final Short SHORT_MINUS_ONE = -1;
    public static final Byte BYTE_ZERO = (byte) 0;
    public static final Byte BYTE_ONE = (byte) 1;
    public static final Byte BYTE_MINUS_ONE = (byte) -1;
    public static final Double DOUBLE_ZERO = Double.valueOf(0.0d);
    public static final Double DOUBLE_ONE = Double.valueOf(1.0d);
    public static final Double DOUBLE_MINUS_ONE = Double.valueOf(-1.0d);
    public static final Float FLOAT_ZERO = Float.valueOf(0.0f);
    public static final Float FLOAT_ONE = Float.valueOf(1.0f);
    public static final Float FLOAT_MINUS_ONE = Float.valueOf(-1.0f);
    public static final Long LONG_INT_MAX_VALUE = Long.valueOf(SieveCacheKt.NodeLinkMask);
    public static final Long LONG_INT_MIN_VALUE = Long.valueOf(SieveCacheKt.NodeMetaAndPreviousMask);

    public static int compare(byte b2, byte b3) {
        return b2 - b3;
    }

    public static int compare(int i2, int i3) {
        if (i2 == i3) {
            return 0;
        }
        return i2 < i3 ? -1 : 1;
    }

    public static int compare(long j2, long j3) {
        if (j2 == j3) {
            return 0;
        }
        return j2 < j3 ? -1 : 1;
    }

    public static int compare(short s2, short s3) {
        if (s2 == s3) {
            return 0;
        }
        return s2 < s3 ? -1 : 1;
    }

    public static BigDecimal createBigDecimal(String str) {
        if (str == null) {
            return null;
        }
        if (StringUtils.isBlank(str)) {
            throw new NumberFormatException("A blank string is not a valid number");
        }
        return new BigDecimal(str);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    public static BigInteger createBigInteger(String str) {
        int i2;
        if (str == null) {
            return null;
        }
        boolean zStartsWith = str.startsWith("-");
        int i3 = 16;
        if (str.startsWith("0x", zStartsWith ? 1 : 0) || str.startsWith("0X", zStartsWith ? 1 : 0)) {
            i2 = (zStartsWith ? 1 : 0) + 2;
        } else if (str.startsWith("#", zStartsWith ? 1 : 0)) {
            i2 = (zStartsWith ? 1 : 0) + 1;
        } else if (str.startsWith(WebrtcBuildVersion.maint_version, zStartsWith ? 1 : 0)) {
            int length = str.length();
            int i4 = (zStartsWith ? 1 : 0) + 1;
            if (length > i4) {
                i3 = 8;
                i2 = i4;
            } else {
                i3 = 10;
                i2 = zStartsWith ? 1 : 0;
            }
        } else {
            i3 = 10;
            i2 = zStartsWith ? 1 : 0;
        }
        BigInteger bigInteger = new BigInteger(str.substring(i2), i3);
        return zStartsWith ? bigInteger.negate() : bigInteger;
    }

    public static Double createDouble(String str) {
        if (str == null) {
            return null;
        }
        return Double.valueOf(str);
    }

    public static Float createFloat(String str) {
        if (str == null) {
            return null;
        }
        return Float.valueOf(str);
    }

    public static Integer createInteger(String str) {
        if (str == null) {
            return null;
        }
        return Integer.decode(str);
    }

    public static Long createLong(String str) {
        if (str == null) {
            return null;
        }
        return Long.decode(str);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0163 A[Catch: NumberFormatException -> 0x016e, TRY_LEAVE, TryCatch #4 {NumberFormatException -> 0x016e, blocks: (B:104:0x0159, B:106:0x0163), top: B:165:0x0159 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0144 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x010c, code lost:
    
        if (r5 == 'l') goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Number createNumber(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.NumberUtils.createNumber(java.lang.String):java.lang.Number");
    }

    private static String getMantissa(String str) {
        return getMantissa(str, str.length());
    }

    private static String getMantissa(String str, int i2) {
        char cCharAt = str.charAt(0);
        return (cCharAt == '-' || cCharAt == '+') ? str.substring(1, i2) : str.substring(0, i2);
    }

    private static boolean isAllZeros(String str) {
        if (str == null) {
            return true;
        }
        for (int length = str.length() - 1; length >= 0; length--) {
            if (str.charAt(length) != '0') {
                return false;
            }
        }
        return !str.isEmpty();
    }

    public static boolean isCreatable(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        char c2 = charArray[0];
        boolean z2 = true;
        int i2 = (c2 == '-' || c2 == '+') ? 1 : 0;
        int i3 = i2 + 1;
        char c3 = 'F';
        if (length > i3 && charArray[i2] == '0' && !StringUtils.contains(str, 46)) {
            char c4 = charArray[i3];
            if (c4 == 'x' || c4 == 'X') {
                int i4 = i2 + 2;
                if (i4 == length) {
                    return false;
                }
                while (i4 < charArray.length) {
                    char c5 = charArray[i4];
                    if ((c5 < '0' || c5 > '9') && ((c5 < 'a' || c5 > 'f') && (c5 < 'A' || c5 > 'F'))) {
                        return false;
                    }
                    i4++;
                }
                return true;
            }
            if (Character.isDigit(c4)) {
                while (i3 < charArray.length) {
                    char c6 = charArray[i3];
                    if (c6 < '0' || c6 > '7') {
                        return false;
                    }
                    i3++;
                }
                return true;
            }
        }
        int i5 = length - 1;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        while (true) {
            boolean z7 = z2;
            if (i2 >= i5 && (i2 >= length || !z3 || z4)) {
                if (i2 >= charArray.length) {
                    if (z3 || !z4) {
                        return false;
                    }
                    return z7;
                }
                char c7 = charArray[i2];
                if (c7 >= '0' && c7 <= '9') {
                    return z7;
                }
                if (c7 != 'e' && c7 != 'E') {
                    if (c7 == '.') {
                        if (z6 || z5) {
                            return false;
                        }
                    } else if (z3 || (c7 != 'd' && c7 != 'D' && c7 != 'f' && c7 != c3)) {
                        if ((c7 == 'l' || c7 == 'L') && z4 && !z5 && !z6) {
                            return z7;
                        }
                    }
                    return z4;
                }
                return false;
            }
            char c8 = charArray[i2];
            if (c8 >= '0' && c8 <= '9') {
                z3 = false;
                z4 = z7;
            } else if (c8 == '.') {
                if (z6 || z5) {
                    break;
                }
                z6 = z7;
            } else if (c8 == 'e' || c8 == 'E') {
                if (z5 || !z4) {
                    return false;
                }
                z3 = z7;
                z5 = z3;
            } else {
                if ((c8 != '+' && c8 != '-') || !z3) {
                    return false;
                }
                z3 = false;
                z4 = false;
            }
            i2++;
            z2 = z7;
            c3 = 'F';
        }
        return false;
    }

    public static boolean isDigits(String str) {
        return StringUtils.isNumeric(str);
    }

    @Deprecated
    public static boolean isNumber(String str) {
        return isCreatable(str);
    }

    public static boolean isParsable(String str) {
        if (StringUtils.isEmpty(str) || MetricSchema$$ExternalSyntheticOutline1.m(1, str) == '.') {
            return false;
        }
        if (str.charAt(0) != '-') {
            return withDecimalsParsing(str, 0);
        }
        if (str.length() == 1) {
            return false;
        }
        return withDecimalsParsing(str, 1);
    }

    public static byte max(byte b2, byte b3, byte b4) {
        if (b3 > b2) {
            b2 = b3;
        }
        return b4 > b2 ? b4 : b2;
    }

    public static byte max(byte... bArr) {
        validateArray(bArr);
        byte b2 = bArr[0];
        for (int i2 = 1; i2 < bArr.length; i2++) {
            byte b3 = bArr[i2];
            if (b3 > b2) {
                b2 = b3;
            }
        }
        return b2;
    }

    public static double max(double d2, double d3, double d4) {
        return Math.max(Math.max(d2, d3), d4);
    }

    public static double max(double... dArr) {
        validateArray(dArr);
        double d2 = dArr[0];
        for (int i2 = 1; i2 < dArr.length; i2++) {
            if (Double.isNaN(dArr[i2])) {
                return Double.NaN;
            }
            double d3 = dArr[i2];
            if (d3 > d2) {
                d2 = d3;
            }
        }
        return d2;
    }

    public static float max(float f2, float f3, float f4) {
        return Math.max(Math.max(f2, f3), f4);
    }

    public static float max(float... fArr) {
        validateArray(fArr);
        float f2 = fArr[0];
        for (int i2 = 1; i2 < fArr.length; i2++) {
            if (Float.isNaN(fArr[i2])) {
                return Float.NaN;
            }
            float f3 = fArr[i2];
            if (f3 > f2) {
                f2 = f3;
            }
        }
        return f2;
    }

    public static int max(int i2, int i3, int i4) {
        if (i3 > i2) {
            i2 = i3;
        }
        return i4 > i2 ? i4 : i2;
    }

    public static int max(int... iArr) {
        validateArray(iArr);
        int i2 = iArr[0];
        for (int i3 = 1; i3 < iArr.length; i3++) {
            int i4 = iArr[i3];
            if (i4 > i2) {
                i2 = i4;
            }
        }
        return i2;
    }

    public static long max(long j2, long j3, long j4) {
        if (j3 > j2) {
            j2 = j3;
        }
        return j4 > j2 ? j4 : j2;
    }

    public static long max(long... jArr) {
        validateArray(jArr);
        long j2 = jArr[0];
        for (int i2 = 1; i2 < jArr.length; i2++) {
            long j3 = jArr[i2];
            if (j3 > j2) {
                j2 = j3;
            }
        }
        return j2;
    }

    public static short max(short s2, short s3, short s4) {
        if (s3 > s2) {
            s2 = s3;
        }
        return s4 > s2 ? s4 : s2;
    }

    public static short max(short... sArr) {
        validateArray(sArr);
        short s2 = sArr[0];
        for (int i2 = 1; i2 < sArr.length; i2++) {
            short s3 = sArr[i2];
            if (s3 > s2) {
                s2 = s3;
            }
        }
        return s2;
    }

    public static byte min(byte b2, byte b3, byte b4) {
        if (b3 < b2) {
            b2 = b3;
        }
        return b4 < b2 ? b4 : b2;
    }

    public static byte min(byte... bArr) {
        validateArray(bArr);
        byte b2 = bArr[0];
        for (int i2 = 1; i2 < bArr.length; i2++) {
            byte b3 = bArr[i2];
            if (b3 < b2) {
                b2 = b3;
            }
        }
        return b2;
    }

    public static double min(double d2, double d3, double d4) {
        return Math.min(Math.min(d2, d3), d4);
    }

    public static double min(double... dArr) {
        validateArray(dArr);
        double d2 = dArr[0];
        for (int i2 = 1; i2 < dArr.length; i2++) {
            if (Double.isNaN(dArr[i2])) {
                return Double.NaN;
            }
            double d3 = dArr[i2];
            if (d3 < d2) {
                d2 = d3;
            }
        }
        return d2;
    }

    public static float min(float f2, float f3, float f4) {
        return Math.min(Math.min(f2, f3), f4);
    }

    public static float min(float... fArr) {
        validateArray(fArr);
        float f2 = fArr[0];
        for (int i2 = 1; i2 < fArr.length; i2++) {
            if (Float.isNaN(fArr[i2])) {
                return Float.NaN;
            }
            float f3 = fArr[i2];
            if (f3 < f2) {
                f2 = f3;
            }
        }
        return f2;
    }

    public static int min(int i2, int i3, int i4) {
        if (i3 < i2) {
            i2 = i3;
        }
        return i4 < i2 ? i4 : i2;
    }

    public static int min(int... iArr) {
        validateArray(iArr);
        int i2 = iArr[0];
        for (int i3 = 1; i3 < iArr.length; i3++) {
            int i4 = iArr[i3];
            if (i4 < i2) {
                i2 = i4;
            }
        }
        return i2;
    }

    public static long min(long j2, long j3, long j4) {
        if (j3 < j2) {
            j2 = j3;
        }
        return j4 < j2 ? j4 : j2;
    }

    public static long min(long... jArr) {
        validateArray(jArr);
        long j2 = jArr[0];
        for (int i2 = 1; i2 < jArr.length; i2++) {
            long j3 = jArr[i2];
            if (j3 < j2) {
                j2 = j3;
            }
        }
        return j2;
    }

    public static short min(short s2, short s3, short s4) {
        if (s3 < s2) {
            s2 = s3;
        }
        return s4 < s2 ? s4 : s2;
    }

    public static short min(short... sArr) {
        validateArray(sArr);
        short s2 = sArr[0];
        for (int i2 = 1; i2 < sArr.length; i2++) {
            short s3 = sArr[i2];
            if (s3 < s2) {
                s2 = s3;
            }
        }
        return s2;
    }

    public static byte toByte(String str) {
        return toByte(str, (byte) 0);
    }

    public static byte toByte(String str, byte b2) {
        if (str == null) {
            return b2;
        }
        try {
            return Byte.parseByte(str);
        } catch (NumberFormatException unused) {
            return b2;
        }
    }

    public static double toDouble(String str) {
        return toDouble(str, 0.0d);
    }

    public static double toDouble(String str, double d2) {
        if (str == null) {
            return d2;
        }
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException unused) {
            return d2;
        }
    }

    public static double toDouble(BigDecimal bigDecimal) {
        return toDouble(bigDecimal, 0.0d);
    }

    public static double toDouble(BigDecimal bigDecimal, double d2) {
        return bigDecimal == null ? d2 : bigDecimal.doubleValue();
    }

    public static float toFloat(String str) {
        return toFloat(str, 0.0f);
    }

    public static float toFloat(String str, float f2) {
        if (str == null) {
            return f2;
        }
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException unused) {
            return f2;
        }
    }

    public static int toInt(String str) {
        return toInt(str, 0);
    }

    public static int toInt(String str, int i2) {
        if (str == null) {
            return i2;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i2;
        }
    }

    public static long toLong(String str) {
        return toLong(str, 0L);
    }

    public static long toLong(String str, long j2) {
        if (str == null) {
            return j2;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j2;
        }
    }

    public static BigDecimal toScaledBigDecimal(Double d2) {
        return toScaledBigDecimal(d2, INTEGER_TWO.intValue(), RoundingMode.HALF_EVEN);
    }

    public static BigDecimal toScaledBigDecimal(Double d2, int i2, RoundingMode roundingMode) {
        return d2 == null ? BigDecimal.ZERO : toScaledBigDecimal(BigDecimal.valueOf(d2.doubleValue()), i2, roundingMode);
    }

    public static BigDecimal toScaledBigDecimal(Float f2) {
        return toScaledBigDecimal(f2, INTEGER_TWO.intValue(), RoundingMode.HALF_EVEN);
    }

    public static BigDecimal toScaledBigDecimal(Float f2, int i2, RoundingMode roundingMode) {
        return f2 == null ? BigDecimal.ZERO : toScaledBigDecimal(BigDecimal.valueOf(f2.floatValue()), i2, roundingMode);
    }

    public static BigDecimal toScaledBigDecimal(String str) {
        return toScaledBigDecimal(str, INTEGER_TWO.intValue(), RoundingMode.HALF_EVEN);
    }

    public static BigDecimal toScaledBigDecimal(String str, int i2, RoundingMode roundingMode) {
        return str == null ? BigDecimal.ZERO : toScaledBigDecimal(createBigDecimal(str), i2, roundingMode);
    }

    public static BigDecimal toScaledBigDecimal(BigDecimal bigDecimal) {
        return toScaledBigDecimal(bigDecimal, INTEGER_TWO.intValue(), RoundingMode.HALF_EVEN);
    }

    public static BigDecimal toScaledBigDecimal(BigDecimal bigDecimal, int i2, RoundingMode roundingMode) {
        if (bigDecimal == null) {
            return BigDecimal.ZERO;
        }
        if (roundingMode == null) {
            roundingMode = RoundingMode.HALF_EVEN;
        }
        return bigDecimal.setScale(i2, roundingMode);
    }

    public static short toShort(String str) {
        return toShort(str, (short) 0);
    }

    public static short toShort(String str, short s2) {
        if (str == null) {
            return s2;
        }
        try {
            return Short.parseShort(str);
        } catch (NumberFormatException unused) {
            return s2;
        }
    }

    private static void validateArray(Object obj) {
        Validate.notNull(obj, "array", new Object[0]);
        Validate.isTrue(Array.getLength(obj) != 0, "Array cannot be empty.", new Object[0]);
    }

    private static boolean withDecimalsParsing(String str, int i2) {
        int i3 = 0;
        while (i2 < str.length()) {
            boolean z2 = str.charAt(i2) == '.';
            if (z2) {
                i3++;
            }
            if (i3 > 1) {
                return false;
            }
            if (!z2 && !Character.isDigit(str.charAt(i2))) {
                return false;
            }
            i2++;
        }
        return true;
    }
}
