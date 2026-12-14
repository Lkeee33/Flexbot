package org.apache.commons.lang3;

import org.apache.commons.lang3.math.NumberUtils;

/* JADX INFO: loaded from: classes20.dex */
public class BooleanUtils {
    public static final String FALSE = "false";
    public static final String NO = "no";
    public static final String OFF = "off";
    public static final String ON = "on";
    public static final String TRUE = "true";
    public static final String YES = "yes";

    public static Boolean and(Boolean... boolArr) {
        ObjectUtils.requireNonEmpty(boolArr, "array");
        try {
            return and(ArrayUtils.toPrimitive(boolArr)) ? Boolean.TRUE : Boolean.FALSE;
        } catch (NullPointerException unused) {
            throw new IllegalArgumentException("The array must not contain any null elements");
        }
    }

    public static boolean and(boolean... zArr) {
        ObjectUtils.requireNonEmpty(zArr, "array");
        for (boolean z2 : zArr) {
            if (!z2) {
                return false;
            }
        }
        return true;
    }

    public static Boolean[] booleanValues() {
        return new Boolean[]{Boolean.FALSE, Boolean.TRUE};
    }

    public static int compare(boolean z2, boolean z3) {
        if (z2 == z3) {
            return 0;
        }
        return z2 ? 1 : -1;
    }

    public static boolean isFalse(Boolean bool) {
        return Boolean.FALSE.equals(bool);
    }

    public static boolean isNotFalse(Boolean bool) {
        return !isFalse(bool);
    }

    public static boolean isNotTrue(Boolean bool) {
        return !isTrue(bool);
    }

    public static boolean isTrue(Boolean bool) {
        return Boolean.TRUE.equals(bool);
    }

    public static Boolean negate(Boolean bool) {
        if (bool == null) {
            return null;
        }
        return bool.booleanValue() ? Boolean.FALSE : Boolean.TRUE;
    }

    public static Boolean or(Boolean... boolArr) {
        ObjectUtils.requireNonEmpty(boolArr, "array");
        try {
            return or(ArrayUtils.toPrimitive(boolArr)) ? Boolean.TRUE : Boolean.FALSE;
        } catch (NullPointerException unused) {
            throw new IllegalArgumentException("The array must not contain any null elements");
        }
    }

    public static boolean or(boolean... zArr) {
        ObjectUtils.requireNonEmpty(zArr, "array");
        for (boolean z2 : zArr) {
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public static boolean[] primitiveValues() {
        return new boolean[]{false, true};
    }

    public static boolean toBoolean(int i2) {
        return i2 != 0;
    }

    public static boolean toBoolean(int i2, int i3, int i4) {
        if (i2 == i3) {
            return true;
        }
        if (i2 == i4) {
            return false;
        }
        throw new IllegalArgumentException("The Integer did not match either specified value");
    }

    public static boolean toBoolean(Boolean bool) {
        return bool != null && bool.booleanValue();
    }

    public static boolean toBoolean(Integer num, Integer num2, Integer num3) {
        if (num == null) {
            if (num2 == null) {
                return true;
            }
            if (num3 == null) {
                return false;
            }
        } else {
            if (num.equals(num2)) {
                return true;
            }
            if (num.equals(num3)) {
                return false;
            }
        }
        throw new IllegalArgumentException("The Integer did not match either specified value");
    }

    public static boolean toBoolean(String str) {
        return toBooleanObject(str) == Boolean.TRUE;
    }

    public static boolean toBoolean(String str, String str2, String str3) {
        if (str == str2) {
            return true;
        }
        if (str == str3) {
            return false;
        }
        if (str != null) {
            if (str.equals(str2)) {
                return true;
            }
            if (str.equals(str3)) {
                return false;
            }
        }
        throw new IllegalArgumentException("The String did not match either specified value");
    }

    public static boolean toBooleanDefaultIfNull(Boolean bool, boolean z2) {
        return bool == null ? z2 : bool.booleanValue();
    }

    public static Boolean toBooleanObject(int i2) {
        return i2 == 0 ? Boolean.FALSE : Boolean.TRUE;
    }

    public static Boolean toBooleanObject(int i2, int i3, int i4, int i5) {
        if (i2 == i3) {
            return Boolean.TRUE;
        }
        if (i2 == i4) {
            return Boolean.FALSE;
        }
        if (i2 == i5) {
            return null;
        }
        throw new IllegalArgumentException("The Integer did not match any specified value");
    }

    public static Boolean toBooleanObject(Integer num) {
        if (num == null) {
            return null;
        }
        return num.intValue() == 0 ? Boolean.FALSE : Boolean.TRUE;
    }

    public static Boolean toBooleanObject(Integer num, Integer num2, Integer num3, Integer num4) {
        if (num == null) {
            if (num2 == null) {
                return Boolean.TRUE;
            }
            if (num3 == null) {
                return Boolean.FALSE;
            }
            if (num4 == null) {
                return null;
            }
        } else {
            if (num.equals(num2)) {
                return Boolean.TRUE;
            }
            if (num.equals(num3)) {
                return Boolean.FALSE;
            }
            if (num.equals(num4)) {
                return null;
            }
        }
        throw new IllegalArgumentException("The Integer did not match any specified value");
    }

    public static Boolean toBooleanObject(String str) {
        Boolean bool;
        if (str == "true") {
            return Boolean.TRUE;
        }
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length == 1) {
            bool = null;
            char cCharAt = str.charAt(0);
            if (cCharAt == 'y' || cCharAt == 'Y' || cCharAt == 't' || cCharAt == 'T' || cCharAt == '1') {
                return Boolean.TRUE;
            }
            if (cCharAt == 'n' || cCharAt == 'N' || cCharAt == 'f' || cCharAt == 'F' || cCharAt == '0') {
                return Boolean.FALSE;
            }
        } else if (length != 2) {
            bool = null;
            if (length == 3) {
                char cCharAt2 = str.charAt(0);
                char cCharAt3 = str.charAt(1);
                char cCharAt4 = str.charAt(2);
                if ((cCharAt2 == 'y' || cCharAt2 == 'Y') && ((cCharAt3 == 'e' || cCharAt3 == 'E') && (cCharAt4 == 's' || cCharAt4 == 'S'))) {
                    return Boolean.TRUE;
                }
                if ((cCharAt2 == 'o' || cCharAt2 == 'O') && ((cCharAt3 == 'f' || cCharAt3 == 'F') && (cCharAt4 == 'f' || cCharAt4 == 'F'))) {
                    return Boolean.FALSE;
                }
            } else if (length == 4) {
                char cCharAt5 = str.charAt(0);
                char cCharAt6 = str.charAt(1);
                char cCharAt7 = str.charAt(2);
                char cCharAt8 = str.charAt(3);
                if ((cCharAt5 == 't' || cCharAt5 == 'T') && ((cCharAt6 == 'r' || cCharAt6 == 'R') && ((cCharAt7 == 'u' || cCharAt7 == 'U') && (cCharAt8 == 'e' || cCharAt8 == 'E')))) {
                    return Boolean.TRUE;
                }
            } else if (length == 5) {
                char cCharAt9 = str.charAt(0);
                char cCharAt10 = str.charAt(1);
                char cCharAt11 = str.charAt(2);
                char cCharAt12 = str.charAt(3);
                char cCharAt13 = str.charAt(4);
                if ((cCharAt9 == 'f' || cCharAt9 == 'F') && ((cCharAt10 == 'a' || cCharAt10 == 'A') && ((cCharAt11 == 'l' || cCharAt11 == 'L') && ((cCharAt12 == 's' || cCharAt12 == 'S') && (cCharAt13 == 'e' || cCharAt13 == 'E'))))) {
                    return Boolean.FALSE;
                }
            }
        } else {
            bool = null;
            char cCharAt14 = str.charAt(0);
            char cCharAt15 = str.charAt(1);
            if ((cCharAt14 == 'o' || cCharAt14 == 'O') && (cCharAt15 == 'n' || cCharAt15 == 'N')) {
                return Boolean.TRUE;
            }
            if ((cCharAt14 == 'n' || cCharAt14 == 'N') && (cCharAt15 == 'o' || cCharAt15 == 'O')) {
                return Boolean.FALSE;
            }
        }
        return bool;
    }

    public static Boolean toBooleanObject(String str, String str2, String str3, String str4) {
        if (str == null) {
            if (str2 == null) {
                return Boolean.TRUE;
            }
            if (str3 == null) {
                return Boolean.FALSE;
            }
            if (str4 == null) {
                return null;
            }
        } else {
            if (str.equals(str2)) {
                return Boolean.TRUE;
            }
            if (str.equals(str3)) {
                return Boolean.FALSE;
            }
            if (str.equals(str4)) {
                return null;
            }
        }
        throw new IllegalArgumentException("The String did not match any specified value");
    }

    public static int toInteger(Boolean bool, int i2, int i3, int i4) {
        if (bool == null) {
            return i4;
        }
        return bool.booleanValue() ? i2 : i3;
    }

    public static int toInteger(boolean z2) {
        return z2 ? 1 : 0;
    }

    public static int toInteger(boolean z2, int i2, int i3) {
        return z2 ? i2 : i3;
    }

    public static Integer toIntegerObject(Boolean bool) {
        if (bool == null) {
            return null;
        }
        return bool.booleanValue() ? NumberUtils.INTEGER_ONE : NumberUtils.INTEGER_ZERO;
    }

    public static Integer toIntegerObject(Boolean bool, Integer num, Integer num2, Integer num3) {
        if (bool == null) {
            return num3;
        }
        return bool.booleanValue() ? num : num2;
    }

    public static Integer toIntegerObject(boolean z2) {
        return z2 ? NumberUtils.INTEGER_ONE : NumberUtils.INTEGER_ZERO;
    }

    public static Integer toIntegerObject(boolean z2, Integer num, Integer num2) {
        return z2 ? num : num2;
    }

    public static String toString(Boolean bool, String str, String str2, String str3) {
        if (bool == null) {
            return str3;
        }
        return bool.booleanValue() ? str : str2;
    }

    public static String toString(boolean z2, String str, String str2) {
        return z2 ? str : str2;
    }

    public static String toStringOnOff(Boolean bool) {
        return toString(bool, "on", "off", null);
    }

    public static String toStringOnOff(boolean z2) {
        return toString(z2, "on", "off");
    }

    public static String toStringTrueFalse(Boolean bool) {
        return toString(bool, "true", "false", null);
    }

    public static String toStringTrueFalse(boolean z2) {
        return toString(z2, "true", "false");
    }

    public static String toStringYesNo(Boolean bool) {
        return toString(bool, "yes", "no", null);
    }

    public static String toStringYesNo(boolean z2) {
        return toString(z2, "yes", "no");
    }

    public static Boolean xor(Boolean... boolArr) {
        ObjectUtils.requireNonEmpty(boolArr, "array");
        try {
            return xor(ArrayUtils.toPrimitive(boolArr)) ? Boolean.TRUE : Boolean.FALSE;
        } catch (NullPointerException unused) {
            throw new IllegalArgumentException("The array must not contain any null elements");
        }
    }

    public static boolean xor(boolean... zArr) {
        ObjectUtils.requireNonEmpty(zArr, "array");
        boolean z2 = false;
        for (boolean z3 : zArr) {
            z2 ^= z3;
        }
        return z2;
    }
}
