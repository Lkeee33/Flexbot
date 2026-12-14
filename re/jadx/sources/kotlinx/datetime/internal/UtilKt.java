package kotlinx.datetime.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class UtilKt {
    public static final int asciiDigitToInt(char c2) {
        return c2 - '0';
    }

    public static final boolean isAsciiDigit(char c2) {
        return '0' <= c2 && c2 < ':';
    }

    private static final String removeLeadingZerosFromLongYearForm(String str, int i2) {
        if (str.length() >= i2 + 12) {
            int i3 = 0;
            if (StringsKt__StringsKt.contains$default((CharSequence) "+-", str.charAt(0), false, 2, (Object) null)) {
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, '-', 1, false, 4, (Object) null);
                if (iIndexOf$default < 12) {
                    return str;
                }
                while (true) {
                    int i4 = i3 + 1;
                    if (str.charAt(i4) != '0') {
                        break;
                    }
                    i3 = i4;
                }
                return iIndexOf$default - i3 >= 12 ? str : StringsKt__StringsKt.removeRange((CharSequence) str, 1, iIndexOf$default - 10).toString();
            }
        }
        return str;
    }

    public static final String removeLeadingZerosFromLongYearFormLocalDate(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return removeLeadingZerosFromLongYearForm(input.toString(), 6);
    }

    public static final String removeLeadingZerosFromLongYearFormLocalDateTime(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return removeLeadingZerosFromLongYearForm(input.toString(), 12);
    }
}
