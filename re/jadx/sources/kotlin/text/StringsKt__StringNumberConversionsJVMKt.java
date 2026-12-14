package kotlin.text;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.eva.core.config.secsv2.model.Keys;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.locationtech.jts.io.OrdinateFormat;

/* JADX INFO: compiled from: StringNumberConversionsJVM.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0002\u0010\n\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\f\n\u0002\b\u000e\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\u0088\u0004\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\u0088\u0004\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\u0088\u0004\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\u0088\u0004\u001a\u0010\u0010\u0007\u001a\u00020\b*\u0004\u0018\u00010\u0001H\u0087\u0088\u0004\u001a\u000e\u0010\t\u001a\u00020\u0002*\u00020\u0001H\u0087\u0088\u0004\u001a\u0016\u0010\t\u001a\u00020\u0002*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\u0088\u0004\u001a\u000e\u0010\n\u001a\u00020\u0005*\u00020\u0001H\u0087\u0088\u0004\u001a\u0016\u0010\n\u001a\u00020\u0005*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\u0088\u0004\u001a\u000e\u0010\u000b\u001a\u00020\u0004*\u00020\u0001H\u0087\u0088\u0004\u001a\u0016\u0010\u000b\u001a\u00020\u0004*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\u0088\u0004\u001a\u000e\u0010\f\u001a\u00020\u0006*\u00020\u0001H\u0087\u0088\u0004\u001a\u0016\u0010\f\u001a\u00020\u0006*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\u0088\u0004\u001a\u000e\u0010\r\u001a\u00020\u000e*\u00020\u0001H\u0087\u0088\u0004\u001a\u000e\u0010\u000f\u001a\u00020\u0010*\u00020\u0001H\u0087\u0088\u0004\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u000e*\u00020\u0001H\u0087\u0080\u0004¢\u0006\u0002\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0010*\u00020\u0001H\u0087\u0080\u0004¢\u0006\u0002\u0010\u0014\u001a\u000e\u0010\u0015\u001a\u00020\u0016*\u00020\u0001H\u0087\u0088\u0004\u001a\u0016\u0010\u0015\u001a\u00020\u0016*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\u0088\u0004\u001a\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u00020\u0001H\u0087\u0080\u0004\u001a\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\u0080\u0004\u001a\u000e\u0010\u0018\u001a\u00020\u0019*\u00020\u0001H\u0087\u0088\u0004\u001a\u0016\u0010\u0018\u001a\u00020\u0019*\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001bH\u0087\u0088\u0004\u001a\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0019*\u00020\u0001H\u0087\u0080\u0004\u001a\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u0019*\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001bH\u0087\u0080\u0004\u001a5\u0010\u001d\u001a\u0004\u0018\u0001H\u001e\"\u0004\b\u0000\u0010\u001e2\u0006\u0010\u001f\u001a\u00020\u00012\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u0002H\u001e0!H\u0082\u0088\u0004¢\u0006\u0004\b\"\u0010#\u001a5\u0010$\u001a\u0004\u0018\u0001H\u001e\"\u0004\b\u0000\u0010\u001e2\u0006\u0010\u001f\u001a\u00020\u00012\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u0002H\u001e0!H\u0082\u0088\u0004¢\u0006\u0004\b%\u0010#\u001a\u0017\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u0001H\u0082\u0080\u0004¢\u0006\u0002\b(\u001a\u0017\u0010)\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u0001H\u0082\u0080\u0004¢\u0006\u0002\b*\u001a!\u0010+\u001a\u0004\u0018\u00010\u00012\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u0004H\u0083\u0088\u0004¢\u0006\u0002\b.\u001a\u0013\u0010/\u001a\u00020\b*\u000200H\u0083\u0088\u0004¢\u0006\u0002\b1\u001a\u0013\u00102\u001a\u00020\b*\u000200H\u0083\u0088\u0004¢\u0006\u0002\b3\u001a\u0013\u00104\u001a\u00020\u0004*\u000200H\u0083\u0088\u0004¢\u0006\u0002\b5\u001a7\u00106\u001a\u00020\u0004*\u00020\u00012\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u00042\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\b0!H\u0083\u0088\u0004¢\u0006\u0002\b8\u001a7\u00109\u001a\u00020\u0004*\u00020\u00012\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u00042\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\b0!H\u0083\u0088\u0004¢\u0006\u0002\b:\u001a?\u0010;\u001a\u00020\u0004*\u00020\u00012\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\b2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\b0!H\u0083\u0088\u0004¢\u0006\u0002\b=¨\u0006>"}, d2 = {"toString", "", "", "radix", "", "", "", "toBoolean", "", "toByte", "toShort", "toInt", "toLong", "toFloat", "", "toDouble", "", "toFloatOrNull", "(Ljava/lang/String;)Ljava/lang/Float;", "toDoubleOrNull", "(Ljava/lang/String;)Ljava/lang/Double;", "toBigInteger", "Ljava/math/BigInteger;", "toBigIntegerOrNull", "toBigDecimal", "Ljava/math/BigDecimal;", "mathContext", "Ljava/math/MathContext;", "toBigDecimalOrNull", "screenFloatValue", ExifInterface.GPS_DIRECTION_TRUE, Keys.STR, "parse", "Lkotlin/Function1;", "screenFloatValue$StringsKt__StringNumberConversionsJVMKt", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "screenBigDecimalValue", "screenBigDecimalValue$StringsKt__StringNumberConversionsJVMKt", "isValidFloat", "s", "isValidFloat$StringsKt__StringNumberConversionsJVMKt", "isValidBigDecimal", "isValidBigDecimal$StringsKt__StringNumberConversionsJVMKt", "guessNamedFloatConstant", "start", "endInclusive", "guessNamedFloatConstant$StringsKt__StringNumberConversionsJVMKt", "isAsciiDigit", "", "isAsciiDigit$StringsKt__StringNumberConversionsJVMKt", "isHexLetter", "isHexLetter$StringsKt__StringNumberConversionsJVMKt", "asciiLetterToLowerCaseCode", "asciiLetterToLowerCaseCode$StringsKt__StringNumberConversionsJVMKt", "advanceWhile", "predicate", "advanceWhile$StringsKt__StringNumberConversionsJVMKt", "backtrackWhile", "backtrackWhile$StringsKt__StringNumberConversionsJVMKt", "advanceAndValidateMantissa", "hexFormat", "advanceAndValidateMantissa$StringsKt__StringNumberConversionsJVMKt", "kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/text/StringsKt")
public class StringsKt__StringNumberConversionsJVMKt extends StringsKt__StringBuilderKt {
    private static final int advanceAndValidateMantissa$StringsKt__StringNumberConversionsJVMKt(String str, int i2, int i3, boolean z2, Function1<? super Character, Boolean> function1) {
        boolean z3;
        String str2;
        int i4 = i2;
        while (i4 <= i3 && function1.invoke(Character.valueOf(str.charAt(i4))).booleanValue()) {
            i4++;
        }
        boolean z4 = i2 != i4;
        if (i4 > i3) {
            if (z2) {
                return -1;
            }
            return i4;
        }
        if (str.charAt(i4) == '.') {
            int i5 = i4 + 1;
            int i6 = i5;
            while (i6 <= i3 && function1.invoke(Character.valueOf(str.charAt(i6))).booleanValue()) {
                i6++;
            }
            z3 = i5 != i6;
            i4 = i6;
        } else {
            z3 = false;
        }
        if (z4 || z3) {
            return i4;
        }
        if (z2) {
            return -1;
        }
        if (i3 == i4 + 2) {
            str2 = OrdinateFormat.REP_NAN;
        } else {
            str2 = i3 == i4 + 7 ? "Infinity" : null;
        }
        if (str2 != null && StringsKt__StringsKt.indexOf((CharSequence) str, str2, i4, false) == i4) {
            return i3 + 1;
        }
        return -1;
    }

    private static final int advanceWhile$StringsKt__StringNumberConversionsJVMKt(String str, int i2, int i3, Function1<? super Character, Boolean> function1) {
        while (i2 <= i3 && function1.invoke(Character.valueOf(str.charAt(i2))).booleanValue()) {
            i2++;
        }
        return i2;
    }

    private static final int asciiLetterToLowerCaseCode$StringsKt__StringNumberConversionsJVMKt(char c2) {
        return c2 | ' ';
    }

    private static final int backtrackWhile$StringsKt__StringNumberConversionsJVMKt(String str, int i2, int i3, Function1<? super Character, Boolean> function1) {
        while (i3 > i2 && function1.invoke(Character.valueOf(str.charAt(i3))).booleanValue()) {
            i3--;
        }
        return i3;
    }

    private static final String guessNamedFloatConstant$StringsKt__StringNumberConversionsJVMKt(int i2, int i3) {
        if (i3 == i2 + 2) {
            return OrdinateFormat.REP_NAN;
        }
        if (i3 == i2 + 7) {
            return "Infinity";
        }
        return null;
    }

    private static final boolean isAsciiDigit$StringsKt__StringNumberConversionsJVMKt(char c2) {
        return ((c2 + 65488) & 65535) < 10;
    }

    private static final boolean isHexLetter$StringsKt__StringNumberConversionsJVMKt(char c2) {
        return (((c2 | ' ') + (-97)) & 65535) < 6;
    }

    private static final boolean isValidBigDecimal$StringsKt__StringNumberConversionsJVMKt(String str) {
        int i2;
        if (str.length() == 0) {
            return false;
        }
        int i3 = (str.charAt(0) == '-' || str.charAt(0) == '+') ? 1 : 0;
        int i4 = i3;
        while (i4 < str.length() && Character.isDigit(str.charAt(i4))) {
            i4++;
        }
        if (i4 == str.length()) {
            return i4 - i3 > 0;
        }
        if (str.charAt(i4) == '.') {
            i4++;
            if (i4 == str.length()) {
                return i4 - i3 > 1;
            }
            while (i4 < str.length() && Character.isDigit(str.charAt(i4))) {
                i4++;
            }
        }
        if (i4 == str.length()) {
            return true;
        }
        if ((str.charAt(i4) != 'e' && str.charAt(i4) != 'E') || (i2 = i4 + 1) == str.length()) {
            return false;
        }
        if (str.charAt(i2) == '+' || str.charAt(i2) == '-') {
            i2 = i4 + 2;
        }
        if (i2 == str.length()) {
            return false;
        }
        while (i2 < str.length() && Character.isDigit(str.charAt(i2))) {
            i2++;
        }
        return i2 == str.length();
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0121  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c5  */
    private static final boolean isValidFloat$StringsKt__StringNumberConversionsJVMKt(String str) {
        char c2;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        String str2;
        boolean z5;
        boolean z6 = true;
        int length = str.length() - 1;
        int i3 = 0;
        while (true) {
            c2 = ' ';
            if (i3 > length || str.charAt(i3) > ' ') {
                break;
            }
            i3++;
        }
        if (i3 > length) {
            return false;
        }
        while (length > i3 && str.charAt(length) <= ' ') {
            length--;
        }
        if (str.charAt(i3) == '+' || str.charAt(i3) == '-') {
            i3++;
        }
        if (i3 > length) {
            return false;
        }
        if (str.charAt(i3) != '0') {
            z2 = true;
            z3 = false;
        } else {
            int i4 = i3 + 1;
            if (i4 > length) {
                return true;
            }
            if ((str.charAt(i4) | ' ') == 120) {
                int i5 = i3 + 2;
                int i6 = i5;
                while (true) {
                    if (i6 > length) {
                        z2 = z6;
                        break;
                    }
                    char cCharAt = str.charAt(i6);
                    z2 = z6;
                    if (((cCharAt - '0') & 65535) >= 10 && (((cCharAt | ' ') - 97) & 65535) >= 6) {
                        break;
                    }
                    i6++;
                    z6 = z2;
                }
                boolean z7 = i5 != i6 ? z2 : false;
                if (i6 <= length) {
                    if (str.charAt(i6) == '.') {
                        int i7 = i6 + 1;
                        int i8 = i7;
                        while (i8 <= length) {
                            char cCharAt2 = str.charAt(i8);
                            char c3 = c2;
                            if (((cCharAt2 - '0') & 65535) >= 10 && (((cCharAt2 | ' ') - 97) & 65535) >= 6) {
                                break;
                            }
                            i8++;
                            c2 = c3;
                        }
                        z5 = i7 != i8 ? z2 : false;
                        i6 = i8;
                    } else {
                        z5 = false;
                    }
                    if (z7 || z5) {
                        i3 = i6;
                    }
                    if (i3 != -1 || i3 > length) {
                        return false;
                    }
                    z3 = z2;
                }
                i3 = -1;
                if (i3 != -1) {
                }
                return false;
            }
            z2 = true;
            z3 = false;
        }
        if (!z3) {
            int i9 = i3;
            while (i9 <= length && ((str.charAt(i9) - '0') & 65535) < 10) {
                i9++;
            }
            boolean z8 = i3 != i9 ? z2 : false;
            if (i9 > length) {
                i3 = i9;
            } else {
                if (str.charAt(i9) == '.') {
                    int i10 = i9 + 1;
                    i2 = i10;
                    while (i2 <= length && ((str.charAt(i2) - '0') & 65535) < 10) {
                        i2++;
                    }
                    if (i10 != i2) {
                        z4 = z2;
                    }
                    if (!z8 || z4) {
                        i3 = i2;
                    } else {
                        if (length == i2 + 2) {
                            str2 = OrdinateFormat.REP_NAN;
                        } else {
                            str2 = length == i2 + 7 ? "Infinity" : null;
                        }
                        i3 = (str2 != null && StringsKt__StringsKt.indexOf((CharSequence) str, str2, i2, false) == i2) ? length + 1 : -1;
                    }
                } else {
                    i2 = i9;
                }
                z4 = false;
                if (z8) {
                    i3 = i2;
                } else {
                    i3 = i2;
                }
            }
            if (i3 == -1) {
                return false;
            }
            if (i3 > length) {
                return z2;
            }
        }
        int i11 = i3 + 1;
        int iCharAt = str.charAt(i3) | ' ';
        if (iCharAt != (z3 ? 112 : 101)) {
            if (z3 || (!(iCharAt == 102 || iCharAt == 100) || i11 <= length)) {
                return false;
            }
            return z2;
        }
        if (i11 > length) {
            return false;
        }
        if ((str.charAt(i11) == '+' || str.charAt(i11) == '-') && (i11 = i3 + 2) > length) {
            return false;
        }
        while (i11 <= length && ((str.charAt(i11) - '0') & 65535) < 10) {
            i11++;
        }
        if (i11 > length) {
            return z2;
        }
        if (i11 != length) {
            return false;
        }
        int iCharAt2 = str.charAt(i11) | ' ';
        if (iCharAt2 == 102 || iCharAt2 == 100) {
            return z2;
        }
        return false;
    }

    private static final <T> T screenBigDecimalValue$StringsKt__StringNumberConversionsJVMKt(String str, Function1<? super String, ? extends T> function1) {
        try {
            if (isValidBigDecimal$StringsKt__StringNumberConversionsJVMKt(str)) {
                return function1.invoke(str);
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    private static final <T> T screenFloatValue$StringsKt__StringNumberConversionsJVMKt(String str, Function1<? super String, ? extends T> function1) {
        try {
            if (isValidFloat$StringsKt__StringNumberConversionsJVMKt(str)) {
                return function1.invoke(str);
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    private static final BigDecimal toBigDecimal(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new BigDecimal(str);
    }

    private static final BigDecimal toBigDecimal(String str, MathContext mathContext) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(mathContext, "mathContext");
        return new BigDecimal(str, mathContext);
    }

    public static BigDecimal toBigDecimalOrNull(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            if (isValidBigDecimal$StringsKt__StringNumberConversionsJVMKt(str)) {
                return new BigDecimal(str);
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    public static final BigDecimal toBigDecimalOrNull(String str, MathContext mathContext) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(mathContext, "mathContext");
        try {
            if (isValidBigDecimal$StringsKt__StringNumberConversionsJVMKt(str)) {
                return new BigDecimal(str, mathContext);
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    private static final BigInteger toBigInteger(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new BigInteger(str);
    }

    private static final BigInteger toBigInteger(String str, int i2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new BigInteger(str, CharsKt__CharJVMKt.checkRadix(i2));
    }

    public static final BigInteger toBigIntegerOrNull(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return toBigIntegerOrNull(str, 10);
    }

    public static final BigInteger toBigIntegerOrNull(String str, int i2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        CharsKt__CharJVMKt.checkRadix(i2);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        if (length != 1) {
            for (int i3 = str.charAt(0) == '-' ? 1 : 0; i3 < length; i3++) {
                if (CharsKt__CharJVMKt.digitOf(str.charAt(i3), i2) < 0) {
                    return null;
                }
            }
        } else if (CharsKt__CharJVMKt.digitOf(str.charAt(0), i2) < 0) {
            return null;
        }
        return new BigInteger(str, CharsKt__CharJVMKt.checkRadix(i2));
    }

    private static final boolean toBoolean(String str) {
        return Boolean.parseBoolean(str);
    }

    private static final byte toByte(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Byte.parseByte(str);
    }

    private static final byte toByte(String str, int i2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Byte.parseByte(str, CharsKt__CharJVMKt.checkRadix(i2));
    }

    private static final double toDouble(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Double.parseDouble(str);
    }

    public static Double toDoubleOrNull(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            if (isValidFloat$StringsKt__StringNumberConversionsJVMKt(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    private static final float toFloat(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Float.parseFloat(str);
    }

    public static Float toFloatOrNull(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            if (isValidFloat$StringsKt__StringNumberConversionsJVMKt(str)) {
                return Float.valueOf(Float.parseFloat(str));
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    private static final int toInt(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Integer.parseInt(str);
    }

    private static final int toInt(String str, int i2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Integer.parseInt(str, CharsKt__CharJVMKt.checkRadix(i2));
    }

    private static final long toLong(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Long.parseLong(str);
    }

    private static final long toLong(String str, int i2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Long.parseLong(str, CharsKt__CharJVMKt.checkRadix(i2));
    }

    private static final short toShort(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Short.parseShort(str);
    }

    private static final short toShort(String str, int i2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Short.parseShort(str, CharsKt__CharJVMKt.checkRadix(i2));
    }

    private static final String toString(byte b2, int i2) {
        String string = Integer.toString(b2, CharsKt__CharJVMKt.checkRadix(i2));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private static final String toString(int i2, int i3) {
        String string = Integer.toString(i2, CharsKt__CharJVMKt.checkRadix(i3));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private static final String toString(long j2, int i2) {
        String string = Long.toString(j2, CharsKt__CharJVMKt.checkRadix(i2));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private static final String toString(short s2, int i2) {
        String string = Integer.toString(s2, CharsKt__CharJVMKt.checkRadix(i2));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
