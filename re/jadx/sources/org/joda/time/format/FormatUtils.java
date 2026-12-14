package org.joda.time.format;

import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda3;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes21.dex */
public class FormatUtils {
    private static final double LOG_10 = Math.log(10.0d);

    private FormatUtils() {
    }

    public static void appendPaddedInteger(Appendable appendable, int i2, int i3) throws IOException {
        int iLog;
        if (i2 < 0) {
            appendable.append('-');
            if (i2 == Integer.MIN_VALUE) {
                while (i3 > 10) {
                    appendable.append('0');
                    i3--;
                }
                appendable.append("2147483648");
                return;
            }
            i2 = -i2;
        }
        if (i2 < 10) {
            while (i3 > 1) {
                appendable.append('0');
                i3--;
            }
            appendable.append((char) (i2 + 48));
            return;
        }
        if (i2 < 100) {
            while (i3 > 2) {
                appendable.append('0');
                i3--;
            }
            int i4 = ((i2 + 1) * 13421772) >> 27;
            appendable.append((char) (i4 + 48));
            appendable.append((char) (((i2 - (i4 << 3)) - (i4 << 1)) + 48));
            return;
        }
        if (i2 < 1000) {
            iLog = 3;
        } else {
            iLog = i2 < 10000 ? 4 : ((int) (Math.log(i2) / LOG_10)) + 1;
        }
        while (i3 > iLog) {
            appendable.append('0');
            i3--;
        }
        appendable.append(Integer.toString(i2));
    }

    public static void appendPaddedInteger(Appendable appendable, long j2, int i2) throws IOException {
        int i3 = (int) j2;
        if (i3 == j2) {
            appendPaddedInteger(appendable, i3, i2);
            return;
        }
        if (i2 <= 19) {
            appendable.append(Long.toString(j2));
            return;
        }
        if (j2 < 0) {
            appendable.append('-');
            if (j2 == Long.MIN_VALUE) {
                while (i2 > 19) {
                    appendable.append('0');
                    i2--;
                }
                appendable.append("9223372036854775808");
                return;
            }
            j2 = -j2;
        }
        int iLog = ((int) (Math.log(j2) / LOG_10)) + 1;
        while (i2 > iLog) {
            appendable.append('0');
            i2--;
        }
        appendable.append(Long.toString(j2));
    }

    public static void appendPaddedInteger(StringBuffer stringBuffer, int i2, int i3) {
        try {
            appendPaddedInteger((Appendable) stringBuffer, i2, i3);
        } catch (IOException unused) {
        }
    }

    public static void appendPaddedInteger(StringBuffer stringBuffer, long j2, int i2) {
        try {
            appendPaddedInteger((Appendable) stringBuffer, j2, i2);
        } catch (IOException unused) {
        }
    }

    public static void appendUnpaddedInteger(Appendable appendable, int i2) throws IOException {
        if (i2 < 0) {
            appendable.append('-');
            if (i2 == Integer.MIN_VALUE) {
                appendable.append("2147483648");
                return;
            }
            i2 = -i2;
        }
        if (i2 < 10) {
            appendable.append((char) (i2 + 48));
        } else {
            if (i2 >= 100) {
                appendable.append(Integer.toString(i2));
                return;
            }
            int i3 = ((i2 + 1) * 13421772) >> 27;
            appendable.append((char) (i3 + 48));
            appendable.append((char) (((i2 - (i3 << 3)) - (i3 << 1)) + 48));
        }
    }

    public static void appendUnpaddedInteger(Appendable appendable, long j2) throws IOException {
        int i2 = (int) j2;
        if (i2 == j2) {
            appendUnpaddedInteger(appendable, i2);
        } else {
            appendable.append(Long.toString(j2));
        }
    }

    public static void appendUnpaddedInteger(StringBuffer stringBuffer, int i2) {
        try {
            appendUnpaddedInteger((Appendable) stringBuffer, i2);
        } catch (IOException unused) {
        }
    }

    public static void appendUnpaddedInteger(StringBuffer stringBuffer, long j2) {
        try {
            appendUnpaddedInteger((Appendable) stringBuffer, j2);
        } catch (IOException unused) {
        }
    }

    public static int calculateDigitCount(long j2) {
        int iLog;
        if (j2 < 0) {
            if (j2 == Long.MIN_VALUE) {
                return 20;
            }
            iLog = calculateDigitCount(-j2);
        } else {
            if (j2 < 10) {
                return 1;
            }
            if (j2 < 100) {
                return 2;
            }
            if (j2 < 1000) {
                return 3;
            }
            if (j2 < 10000) {
                return 4;
            }
            iLog = (int) (Math.log(j2) / LOG_10);
        }
        return iLog + 1;
    }

    public static String createErrorMessage(String str, int i2) {
        String strConcat = str.length() <= i2 + 35 ? str : str.substring(0, i2 + 32).concat("...");
        if (i2 <= 0) {
            return MinervaWrapper$$ExternalSyntheticLambda3.m("Invalid format: \"", strConcat, '\"');
        }
        if (i2 >= str.length()) {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Invalid format: \"", strConcat, "\" is too short");
        }
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("Invalid format: \"", strConcat, "\" is malformed at \"");
        sbM.append(strConcat.substring(i2));
        sbM.append('\"');
        return sbM.toString();
    }

    public static int parseTwoDigits(CharSequence charSequence, int i2) {
        int iCharAt = charSequence.charAt(i2) - '0';
        return (charSequence.charAt(i2 + 1) + ((iCharAt << 3) + (iCharAt << 1))) - 48;
    }

    public static void writePaddedInteger(Writer writer, int i2, int i3) throws IOException {
        int iLog;
        if (i2 < 0) {
            writer.write(45);
            if (i2 == Integer.MIN_VALUE) {
                while (i3 > 10) {
                    writer.write(48);
                    i3--;
                }
                writer.write("2147483648");
                return;
            }
            i2 = -i2;
        }
        if (i2 < 10) {
            while (i3 > 1) {
                writer.write(48);
                i3--;
            }
            writer.write(i2 + 48);
            return;
        }
        if (i2 < 100) {
            while (i3 > 2) {
                writer.write(48);
                i3--;
            }
            int i4 = ((i2 + 1) * 13421772) >> 27;
            writer.write(i4 + 48);
            writer.write(((i2 - (i4 << 3)) - (i4 << 1)) + 48);
            return;
        }
        if (i2 < 1000) {
            iLog = 3;
        } else {
            iLog = i2 < 10000 ? 4 : ((int) (Math.log(i2) / LOG_10)) + 1;
        }
        while (i3 > iLog) {
            writer.write(48);
            i3--;
        }
        writer.write(Integer.toString(i2));
    }

    public static void writePaddedInteger(Writer writer, long j2, int i2) throws IOException {
        int i3 = (int) j2;
        if (i3 == j2) {
            writePaddedInteger(writer, i3, i2);
            return;
        }
        if (i2 <= 19) {
            writer.write(Long.toString(j2));
            return;
        }
        if (j2 < 0) {
            writer.write(45);
            if (j2 == Long.MIN_VALUE) {
                while (i2 > 19) {
                    writer.write(48);
                    i2--;
                }
                writer.write("9223372036854775808");
                return;
            }
            j2 = -j2;
        }
        int iLog = ((int) (Math.log(j2) / LOG_10)) + 1;
        while (i2 > iLog) {
            writer.write(48);
            i2--;
        }
        writer.write(Long.toString(j2));
    }

    public static void writeUnpaddedInteger(Writer writer, int i2) throws IOException {
        if (i2 < 0) {
            writer.write(45);
            if (i2 == Integer.MIN_VALUE) {
                writer.write("2147483648");
                return;
            }
            i2 = -i2;
        }
        if (i2 < 10) {
            writer.write(i2 + 48);
        } else {
            if (i2 >= 100) {
                writer.write(Integer.toString(i2));
                return;
            }
            int i3 = ((i2 + 1) * 13421772) >> 27;
            writer.write(i3 + 48);
            writer.write(((i2 - (i3 << 3)) - (i3 << 1)) + 48);
        }
    }

    public static void writeUnpaddedInteger(Writer writer, long j2) throws IOException {
        int i2 = (int) j2;
        if (i2 == j2) {
            writeUnpaddedInteger(writer, i2);
        } else {
            writer.write(Long.toString(j2));
        }
    }
}
