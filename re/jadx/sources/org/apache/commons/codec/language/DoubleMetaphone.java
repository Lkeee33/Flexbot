package org.apache.commons.codec.language;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.accessinformation.citibox.CitiboxBleTimeline;
import com.amazon.rabbit.android.onroad.core.groupstops.IndiaGroupStopsGateImpl;
import io.ktor.util.date.GMTDateParser;
import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;
import org.bouncycastle.asn1.eac.EACTags;
import org.bouncycastle.pqc.legacy.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes20.dex */
public class DoubleMetaphone implements StringEncoder {
    private static final String VOWELS = "AEIOUY";
    private int maxCodeLen = 4;
    private static final String[] SILENT_START = {"GN", "KN", "PN", "WR", "PS"};
    private static final String[] L_R_N_M_B_H_F_V_W_SPACE = {"L", "R", "N", "M", "B", "H", "F", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "W", " "};
    private static final String[] ES_EP_EB_EL_EY_IB_IL_IN_IE_EI_ER = {"ES", "EP", "EB", "EL", "EY", "IB", "IL", IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE, "IE", "EI", "ER"};
    private static final String[] L_T_K_S_N_M_B_Z = {"L", ExifInterface.GPS_DIRECTION_TRUE, "K", "S", "N", "M", "B", "Z"};

    public class DoubleMetaphoneResult {
        private final StringBuffer alternate;
        private final int maxLength;
        private final StringBuffer primary;

        public DoubleMetaphoneResult(int i2) {
            this.primary = new StringBuffer(DoubleMetaphone.this.getMaxCodeLen());
            this.alternate = new StringBuffer(DoubleMetaphone.this.getMaxCodeLen());
            this.maxLength = i2;
        }

        public void append(char c2) {
            appendPrimary(c2);
            appendAlternate(c2);
        }

        public void append(char c2, char c3) {
            appendPrimary(c2);
            appendAlternate(c3);
        }

        public void append(String str) {
            appendPrimary(str);
            appendAlternate(str);
        }

        public void append(String str, String str2) {
            appendPrimary(str);
            appendAlternate(str2);
        }

        public void appendAlternate(char c2) {
            if (this.alternate.length() < this.maxLength) {
                this.alternate.append(c2);
            }
        }

        public void appendAlternate(String str) {
            int length = this.maxLength - this.alternate.length();
            if (str.length() <= length) {
                this.alternate.append(str);
            } else {
                this.alternate.append(str.substring(0, length));
            }
        }

        public void appendPrimary(char c2) {
            if (this.primary.length() < this.maxLength) {
                this.primary.append(c2);
            }
        }

        public void appendPrimary(String str) {
            int length = this.maxLength - this.primary.length();
            if (str.length() <= length) {
                this.primary.append(str);
            } else {
                this.primary.append(str.substring(0, length));
            }
        }

        public String getAlternate() {
            return this.alternate.toString();
        }

        public String getPrimary() {
            return this.primary.toString();
        }

        public boolean isComplete() {
            return this.primary.length() >= this.maxLength && this.alternate.length() >= this.maxLength;
        }
    }

    private String cleanInput(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return null;
        }
        return strTrim.toUpperCase(Locale.ENGLISH);
    }

    private boolean conditionC0(String str, int i2) {
        if (contains(str, i2, 4, "CHIA")) {
            return true;
        }
        if (i2 <= 1) {
            return false;
        }
        int i3 = i2 - 2;
        if (isVowel(charAt(str, i3)) || !contains(str, i2 - 1, 3, "ACH")) {
            return false;
        }
        char cCharAt = charAt(str, i2 + 2);
        return !(cCharAt == 'I' || cCharAt == 'E') || contains(str, i3, 6, "BACHER", "MACHER");
    }

    private boolean conditionCH0(String str, int i2) {
        String str2;
        if (i2 != 0) {
            return false;
        }
        int i3 = i2 + 1;
        if (contains(str, i3, 5, "HARAC", "HARIS")) {
            str2 = str;
        } else {
            str2 = str;
            if (!contains(str2, i3, 3, "HOR", "HYM", "HIA", "HEM")) {
                return false;
            }
        }
        return !contains(str2, 0, 5, "CHORE");
    }

    private boolean conditionCH1(String str, int i2) {
        if (!contains(str, 0, 4, "VAN ", "VON ") && !contains(str, 0, 3, "SCH") && !contains(str, i2 - 2, 6, "ORCHES", "ARCHIT", "ORCHID")) {
            int i3 = i2 + 2;
            if (!contains(str, i3, 1, ExifInterface.GPS_DIRECTION_TRUE, "S") && ((!contains(str, i2 - 1, 1, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "O", "U", "E") && i2 != 0) || (!contains(str, i3, 1, L_R_N_M_B_H_F_V_W_SPACE) && i2 + 1 != str.length() - 1))) {
                return false;
            }
        }
        return true;
    }

    private boolean conditionL0(String str, int i2) {
        String str2;
        if (i2 == str.length() - 3) {
            str2 = str;
            if (contains(str2, i2 - 1, 4, "ILLO", "ILLA", "ALLE")) {
                return true;
            }
        } else {
            str2 = str;
        }
        return (contains(str2, str2.length() - 2, 2, "AS", "OS") || contains(str2, str2.length() - 1, 1, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "O")) && contains(str2, i2 - 1, 4, "ALLE");
    }

    private boolean conditionM0(String str, int i2) {
        int i3 = i2 + 1;
        if (charAt(str, i3) == 'M') {
            return true;
        }
        if (contains(str, i2 - 1, 3, "UMB")) {
            return i3 == str.length() - 1 || contains(str, i2 + 2, 2, "ER");
        }
        return false;
    }

    private static boolean contains(String str, int i2, int i3, String str2) {
        return contains(str, i2, i3, new String[]{str2});
    }

    private static boolean contains(String str, int i2, int i3, String str2, String str3) {
        return contains(str, i2, i3, new String[]{str2, str3});
    }

    private static boolean contains(String str, int i2, int i3, String str2, String str3, String str4) {
        return contains(str, i2, i3, new String[]{str2, str3, str4});
    }

    private static boolean contains(String str, int i2, int i3, String str2, String str3, String str4, String str5) {
        return contains(str, i2, i3, new String[]{str2, str3, str4, str5});
    }

    private static boolean contains(String str, int i2, int i3, String str2, String str3, String str4, String str5, String str6) {
        return contains(str, i2, i3, new String[]{str2, str3, str4, str5, str6});
    }

    private static boolean contains(String str, int i2, int i3, String str2, String str3, String str4, String str5, String str6, String str7) {
        return contains(str, i2, i3, new String[]{str2, str3, str4, str5, str6, str7});
    }

    public static boolean contains(String str, int i2, int i3, String[] strArr) {
        int i4;
        if (i2 >= 0 && (i4 = i3 + i2) <= str.length()) {
            String strSubstring = str.substring(i2, i4);
            for (String str2 : strArr) {
                if (strSubstring.equals(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    private int handleAEIOUY(DoubleMetaphoneResult doubleMetaphoneResult, int i2) {
        if (i2 == 0) {
            doubleMetaphoneResult.append('A');
        }
        return i2 + 1;
    }

    private int handleC(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i2) {
        if (conditionC0(str, i2)) {
            doubleMetaphoneResult.append('K');
            return i2 + 2;
        }
        if (i2 == 0 && contains(str, i2, 6, "CAESAR")) {
            doubleMetaphoneResult.append('S');
            return i2 + 2;
        }
        if (contains(str, i2, 2, "CH")) {
            return handleCH(str, doubleMetaphoneResult, i2);
        }
        if (contains(str, i2, 2, "CZ") && !contains(str, i2 - 2, 4, "WICZ")) {
            doubleMetaphoneResult.append('S', 'X');
            return i2 + 2;
        }
        int i3 = i2 + 1;
        if (contains(str, i3, 3, "CIA")) {
            doubleMetaphoneResult.append('X');
            return i2 + 3;
        }
        if (contains(str, i2, 2, "CC") && (i2 != 1 || charAt(str, 0) != 'M')) {
            return handleCC(str, doubleMetaphoneResult, i2);
        }
        if (contains(str, i2, 2, "CK", CitiboxBleTimeline.CONNECTING, "CQ")) {
            doubleMetaphoneResult.append('K');
            return i2 + 2;
        }
        if (contains(str, i2, 2, "CI", "CE", "CY")) {
            if (contains(str, i2, 3, "CIO", "CIE", "CIA")) {
                doubleMetaphoneResult.append('S', 'X');
            } else {
                doubleMetaphoneResult.append('S');
            }
            return i2 + 2;
        }
        doubleMetaphoneResult.append('K');
        if (contains(str, i3, 2, " C", " Q", " G")) {
            return i2 + 3;
        }
        return (!contains(str, i3, 1, "C", "K", "Q") || contains(str, i3, 2, "CE", "CI")) ? i3 : i2 + 2;
    }

    private int handleCC(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i2) {
        int i3 = i2 + 2;
        if (!contains(str, i3, 1, "I", "E", "H") || contains(str, i3, 2, "HU")) {
            doubleMetaphoneResult.append('K');
            return i3;
        }
        if ((i2 == 1 && charAt(str, i2 - 1) == 'A') || contains(str, i2 - 1, 5, "UCCEE", "UCCES")) {
            doubleMetaphoneResult.append("KS");
        } else {
            doubleMetaphoneResult.append('X');
        }
        return i2 + 3;
    }

    private int handleCH(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i2) {
        if (i2 > 0 && contains(str, i2, 4, "CHAE")) {
            doubleMetaphoneResult.append('K', 'X');
        } else {
            if (!conditionCH0(str, i2) && !conditionCH1(str, i2)) {
                if (i2 <= 0) {
                    doubleMetaphoneResult.append('X');
                } else if (contains(str, 0, 2, "MC")) {
                    doubleMetaphoneResult.append('K');
                } else {
                    doubleMetaphoneResult.append('X', 'K');
                }
                return i2 + 2;
            }
            doubleMetaphoneResult.append('K');
        }
        return i2 + 2;
    }

    private int handleD(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i2) {
        if (!contains(str, i2, 2, "DG")) {
            if (contains(str, i2, 2, "DT", "DD")) {
                doubleMetaphoneResult.append('T');
                return i2 + 2;
            }
            doubleMetaphoneResult.append('T');
            return i2 + 1;
        }
        int i3 = i2 + 2;
        if (contains(str, i3, 1, "I", "E", "Y")) {
            doubleMetaphoneResult.append('J');
            return i2 + 3;
        }
        doubleMetaphoneResult.append("TK");
        return i3;
    }

    private int handleG(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i2, boolean z2) {
        int i3 = i2 + 1;
        if (charAt(str, i3) == 'H') {
            return handleGH(str, doubleMetaphoneResult, i2);
        }
        if (charAt(str, i3) == 'N') {
            if (i2 == 1 && isVowel(charAt(str, 0)) && !z2) {
                doubleMetaphoneResult.append("KN", "N");
            } else if (contains(str, i2 + 2, 2, "EY") || charAt(str, i3) == 'Y' || z2) {
                doubleMetaphoneResult.append("KN");
            } else {
                doubleMetaphoneResult.append("N", "KN");
            }
            return i2 + 2;
        }
        if (contains(str, i3, 2, "LI") && !z2) {
            doubleMetaphoneResult.append("KL", "L");
            return i2 + 2;
        }
        if (i2 == 0 && (charAt(str, i3) == 'Y' || contains(str, i3, 2, ES_EP_EB_EL_EY_IB_IL_IN_IE_EI_ER))) {
            doubleMetaphoneResult.append('K', 'J');
            return i2 + 2;
        }
        if ((contains(str, i3, 2, "ER") || charAt(str, i3) == 'Y') && !contains(str, 0, 6, "DANGER", "RANGER", "MANGER")) {
            int i4 = i2 - 1;
            if (!contains(str, i4, 1, "E", "I") && !contains(str, i4, 3, "RGY", "OGY")) {
                doubleMetaphoneResult.append('K', 'J');
                return i2 + 2;
            }
        }
        if (!contains(str, i3, 1, "E", "I", "Y") && !contains(str, i2 - 1, 4, "AGGI", "OGGI")) {
            if (charAt(str, i3) != 'G') {
                doubleMetaphoneResult.append('K');
                return i3;
            }
            int i5 = i2 + 2;
            doubleMetaphoneResult.append('K');
            return i5;
        }
        if (contains(str, 0, 4, "VAN ", "VON ") || contains(str, 0, 3, "SCH") || contains(str, i3, 2, "ET")) {
            doubleMetaphoneResult.append('K');
        } else if (contains(str, i3, 3, "IER")) {
            doubleMetaphoneResult.append('J');
        } else {
            doubleMetaphoneResult.append('J', 'K');
        }
        return i2 + 2;
    }

    private int handleGH(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i2) {
        String str2;
        if (i2 > 0 && !isVowel(charAt(str, i2 - 1))) {
            doubleMetaphoneResult.append('K');
            return i2 + 2;
        }
        if (i2 == 0) {
            int i3 = i2 + 2;
            if (charAt(str, i3) == 'I') {
                doubleMetaphoneResult.append('J');
            } else {
                doubleMetaphoneResult.append('K');
            }
            return i3;
        }
        if (i2 > 1) {
            str2 = str;
            if (!contains(str2, i2 - 2, 1, "B", "H", "D")) {
            }
            return i2 + 2;
        }
        str2 = str;
        if ((i2 <= 2 || !contains(str2, i2 - 3, 1, "B", "H", "D")) && (i2 <= 3 || !contains(str2, i2 - 4, 1, "B", "H"))) {
            if (i2 > 2 && charAt(str2, i2 - 1) == 'U' && contains(str2, i2 - 3, 1, "C", "G", "L", "R", ExifInterface.GPS_DIRECTION_TRUE)) {
                doubleMetaphoneResult.append('F');
            } else if (i2 > 0 && charAt(str2, i2 - 1) != 'I') {
                doubleMetaphoneResult.append('K');
            }
            return i2 + 2;
        }
        return i2 + 2;
    }

    private int handleH(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i2) {
        if ((i2 != 0 && !isVowel(charAt(str, i2 - 1))) || !isVowel(charAt(str, i2 + 1))) {
            return i2 + 1;
        }
        doubleMetaphoneResult.append('H');
        return i2 + 2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    private int handleJ(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i2, boolean z2) {
        if (contains(str, i2, 4, "JOSE") || contains(str, 0, 4, "SAN ")) {
            if ((i2 == 0 && charAt(str, i2 + 4) == ' ') || str.length() == 4 || contains(str, 0, 4, "SAN ")) {
                doubleMetaphoneResult.append('H');
            } else {
                doubleMetaphoneResult.append('J', 'H');
            }
            return i2 + 1;
        }
        if (i2 != 0 || contains(str, i2, 4, "JOSE")) {
            int i3 = i2 - 1;
            if (isVowel(charAt(str, i3)) && !z2) {
                int i4 = i2 + 1;
                if (charAt(str, i4) == 'A' || charAt(str, i4) == 'O') {
                    doubleMetaphoneResult.append('J', 'H');
                } else if (i2 == str.length() - 1) {
                    doubleMetaphoneResult.append('J', ' ');
                } else if (!contains(str, i2 + 1, 1, L_T_K_S_N_M_B_Z)) {
                    doubleMetaphoneResult.append('J');
                }
            } else if (i2 == str.length() - 1) {
                doubleMetaphoneResult.append('J', ' ');
            } else if (!contains(str, i2 + 1, 1, L_T_K_S_N_M_B_Z) && !contains(str, i3, 1, "S", "K", "L")) {
                doubleMetaphoneResult.append('J');
            }
        } else {
            doubleMetaphoneResult.append('J', 'A');
        }
        int i5 = i2 + 1;
        return charAt(str, i5) == 'J' ? i2 + 2 : i5;
    }

    private int handleL(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i2) {
        int i3 = i2 + 1;
        if (charAt(str, i3) != 'L') {
            doubleMetaphoneResult.append(Matrix.MATRIX_TYPE_RANDOM_LT);
            return i3;
        }
        if (conditionL0(str, i2)) {
            doubleMetaphoneResult.appendPrimary(Matrix.MATRIX_TYPE_RANDOM_LT);
        } else {
            doubleMetaphoneResult.append(Matrix.MATRIX_TYPE_RANDOM_LT);
        }
        return i2 + 2;
    }

    private int handleP(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i2) {
        int i3 = i2 + 1;
        if (charAt(str, i3) == 'H') {
            doubleMetaphoneResult.append('F');
            return i2 + 2;
        }
        doubleMetaphoneResult.append('P');
        return contains(str, i3, 1, "P", "B") ? i2 + 2 : i3;
    }

    private int handleR(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i2, boolean z2) {
        if (i2 != str.length() - 1 || z2 || !contains(str, i2 - 2, 2, "IE") || contains(str, i2 - 4, 2, "ME", "MA")) {
            doubleMetaphoneResult.append(Matrix.MATRIX_TYPE_RANDOM_REGULAR);
        } else {
            doubleMetaphoneResult.appendAlternate(Matrix.MATRIX_TYPE_RANDOM_REGULAR);
        }
        int i3 = i2 + 1;
        return charAt(str, i3) == 'R' ? i2 + 2 : i3;
    }

    private int handleS(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i2, boolean z2) {
        if (contains(str, i2 - 1, 3, "ISL", "YSL")) {
            return i2 + 1;
        }
        if (i2 == 0 && contains(str, i2, 5, "SUGAR")) {
            doubleMetaphoneResult.append('X', 'S');
            return i2 + 1;
        }
        if (contains(str, i2, 2, "SH")) {
            if (contains(str, i2 + 1, 4, "HEIM", "HOEK", "HOLM", "HOLZ")) {
                doubleMetaphoneResult.append('S');
            } else {
                doubleMetaphoneResult.append('X');
            }
            return i2 + 2;
        }
        if (contains(str, i2, 3, "SIO", "SIA") || contains(str, i2, 4, "SIAN")) {
            if (z2) {
                doubleMetaphoneResult.append('S');
            } else {
                doubleMetaphoneResult.append('S', 'X');
            }
            return i2 + 3;
        }
        if (i2 != 0 || !contains(str, i2 + 1, 1, "M", "N", "L", "W")) {
            int i3 = i2 + 1;
            if (!contains(str, i3, 1, "Z")) {
                if (contains(str, i2, 2, CitiboxBleTimeline.SCAN_STARTED)) {
                    return handleSC(str, doubleMetaphoneResult, i2);
                }
                if (i2 == str.length() - 1 && contains(str, i2 - 2, 2, "AI", "OI")) {
                    doubleMetaphoneResult.appendAlternate('S');
                } else {
                    doubleMetaphoneResult.append('S');
                }
                return contains(str, i3, 1, "S", "Z") ? i2 + 2 : i3;
            }
        }
        doubleMetaphoneResult.append('S', 'X');
        int i4 = i2 + 1;
        return contains(str, i4, 1, "Z") ? i2 + 2 : i4;
    }

    private int handleSC(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i2) {
        int i3 = i2 + 2;
        if (charAt(str, i3) == 'H') {
            int i4 = i2 + 3;
            if (contains(str, i4, 2, "OO", "ER", "EN", "UY", "ED", "EM")) {
                if (contains(str, i4, 2, "ER", "EN")) {
                    doubleMetaphoneResult.append("X", "SK");
                } else {
                    doubleMetaphoneResult.append("SK");
                }
            } else if (i2 != 0 || isVowel(charAt(str, 3)) || charAt(str, 3) == 'W') {
                doubleMetaphoneResult.append('X');
            } else {
                doubleMetaphoneResult.append('X', 'S');
            }
        } else if (contains(str, i3, 1, "I", "E", "Y")) {
            doubleMetaphoneResult.append('S');
        } else {
            doubleMetaphoneResult.append("SK");
        }
        return i2 + 3;
    }

    private int handleT(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i2) {
        if (contains(str, i2, 4, "TION") || contains(str, i2, 3, "TIA", "TCH")) {
            doubleMetaphoneResult.append('X');
            return i2 + 3;
        }
        if (!contains(str, i2, 2, "TH") && !contains(str, i2, 3, "TTH")) {
            doubleMetaphoneResult.append('T');
            int i3 = i2 + 1;
            return contains(str, i3, 1, ExifInterface.GPS_DIRECTION_TRUE, "D") ? i2 + 2 : i3;
        }
        int i4 = i2 + 2;
        if (contains(str, i4, 2, "OM", "AM") || contains(str, 0, 4, "VAN ", "VON ") || contains(str, 0, 3, "SCH")) {
            doubleMetaphoneResult.append('T');
        } else {
            doubleMetaphoneResult.append('0', 'T');
        }
        return i4;
    }

    private int handleW(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i2) {
        if (contains(str, i2, 2, "WR")) {
            doubleMetaphoneResult.append(Matrix.MATRIX_TYPE_RANDOM_REGULAR);
            return i2 + 2;
        }
        if (i2 == 0) {
            int i3 = i2 + 1;
            if (isVowel(charAt(str, i3)) || contains(str, i2, 2, "WH")) {
                if (isVowel(charAt(str, i3))) {
                    doubleMetaphoneResult.append('A', 'F');
                } else {
                    doubleMetaphoneResult.append('A');
                }
                return i3;
            }
        }
        if ((i2 == str.length() - 1 && isVowel(charAt(str, i2 - 1))) || contains(str, i2 - 1, 5, "EWSKI", "EWSKY", "OWSKI", "OWSKY") || contains(str, 0, 3, "SCH")) {
            doubleMetaphoneResult.appendAlternate('F');
            return i2 + 1;
        }
        if (!contains(str, i2, 4, "WICZ", "WITZ")) {
            return i2 + 1;
        }
        doubleMetaphoneResult.append("TS", "FX");
        return i2 + 4;
    }

    private int handleX(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i2) {
        if (i2 == 0) {
            doubleMetaphoneResult.append('S');
            return i2 + 1;
        }
        if (i2 != str.length() - 1 || (!contains(str, i2 - 3, 3, "IAU", "EAU") && !contains(str, i2 - 2, 2, "AU", "OU"))) {
            doubleMetaphoneResult.append("KS");
        }
        int i3 = i2 + 1;
        return contains(str, i3, 1, "C", "X") ? i2 + 2 : i3;
    }

    private int handleZ(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i2, boolean z2) {
        int i3 = i2 + 1;
        if (charAt(str, i3) == 'H') {
            doubleMetaphoneResult.append('J');
            return i2 + 2;
        }
        if (contains(str, i3, 2, "ZO", "ZI", "ZA") || (z2 && i2 > 0 && charAt(str, i2 - 1) != 'T')) {
            doubleMetaphoneResult.append("S", "TS");
        } else {
            doubleMetaphoneResult.append('S');
        }
        return charAt(str, i3) == 'Z' ? i2 + 2 : i3;
    }

    private boolean isSilentStart(String str) {
        for (String str2 : SILENT_START) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    private boolean isSlavoGermanic(String str) {
        return str.indexOf(87) > -1 || str.indexOf(75) > -1 || str.indexOf("CZ") > -1 || str.indexOf("WITZ") > -1;
    }

    private boolean isVowel(char c2) {
        return VOWELS.indexOf(c2) != -1;
    }

    public char charAt(String str, int i2) {
        if (i2 < 0 || i2 >= str.length()) {
            return (char) 0;
        }
        return str.charAt(i2);
    }

    public String doubleMetaphone(String str) {
        return doubleMetaphone(str, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15, types: [int] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    /* JADX WARN: Type inference failed for: r7v0, types: [org.apache.commons.codec.language.DoubleMetaphone] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.String] */
    public String doubleMetaphone(String str, boolean z2) {
        int i2;
        ?? CleanInput = cleanInput(str);
        if (CleanInput == 0) {
            return null;
        }
        boolean zIsSlavoGermanic = isSlavoGermanic(CleanInput);
        ?? IsSilentStart = isSilentStart(CleanInput);
        DoubleMetaphoneResult doubleMetaphoneResult = new DoubleMetaphoneResult(getMaxCodeLen());
        while (!doubleMetaphoneResult.isComplete() && IsSilentStart <= CleanInput.length() - 1) {
            char cCharAt = CleanInput.charAt(IsSilentStart);
            if (cCharAt == 199) {
                doubleMetaphoneResult.append('S');
            } else if (cCharAt != 209) {
                switch (cCharAt) {
                    case 'A':
                    case 'E':
                    case 'I':
                    case 'O':
                    case 'U':
                    case 'Y':
                        IsSilentStart = handleAEIOUY(doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'B':
                        doubleMetaphoneResult.append('P');
                        i2 = IsSilentStart + 1;
                        IsSilentStart = charAt(CleanInput, i2) != 'B' ? i2 : IsSilentStart + 2;
                        break;
                    case 'C':
                        IsSilentStart = handleC(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'D':
                        IsSilentStart = handleD(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'F':
                        doubleMetaphoneResult.append('F');
                        i2 = IsSilentStart + 1;
                        if (charAt(CleanInput, i2) != 'F') {
                        }
                        break;
                    case 'G':
                        IsSilentStart = handleG(CleanInput, doubleMetaphoneResult, IsSilentStart, zIsSlavoGermanic);
                        break;
                    case 'H':
                        IsSilentStart = handleH(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'J':
                        IsSilentStart = handleJ(CleanInput, doubleMetaphoneResult, IsSilentStart, zIsSlavoGermanic);
                        break;
                    case 'K':
                        doubleMetaphoneResult.append('K');
                        i2 = IsSilentStart + 1;
                        if (charAt(CleanInput, i2) != 'K') {
                        }
                        break;
                    case 'L':
                        IsSilentStart = handleL(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
                        doubleMetaphoneResult.append(GMTDateParser.MONTH);
                        if (!conditionM0(CleanInput, IsSilentStart)) {
                        }
                        break;
                    case 'N':
                        doubleMetaphoneResult.append('N');
                        i2 = IsSilentStart + 1;
                        if (charAt(CleanInput, i2) != 'N') {
                        }
                        break;
                    case 'P':
                        IsSilentStart = handleP(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'Q':
                        doubleMetaphoneResult.append('K');
                        i2 = IsSilentStart + 1;
                        if (charAt(CleanInput, i2) != 'Q') {
                        }
                        break;
                    case 'R':
                        IsSilentStart = handleR(CleanInput, doubleMetaphoneResult, IsSilentStart, zIsSlavoGermanic);
                        break;
                    case 'S':
                        IsSilentStart = handleS(CleanInput, doubleMetaphoneResult, IsSilentStart, zIsSlavoGermanic);
                        break;
                    case 'T':
                        IsSilentStart = handleT(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'V':
                        doubleMetaphoneResult.append('F');
                        i2 = IsSilentStart + 1;
                        if (charAt(CleanInput, i2) != 'V') {
                        }
                        break;
                    case 'W':
                        IsSilentStart = handleW(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'X':
                        IsSilentStart = handleX(CleanInput, doubleMetaphoneResult, IsSilentStart);
                        break;
                    case 'Z':
                        IsSilentStart = handleZ(CleanInput, doubleMetaphoneResult, IsSilentStart, zIsSlavoGermanic);
                        break;
                    default:
                        break;
                }
            } else {
                doubleMetaphoneResult.append('N');
            }
            IsSilentStart++;
        }
        return z2 ? doubleMetaphoneResult.getAlternate() : doubleMetaphoneResult.getPrimary();
    }

    @Override // org.apache.commons.codec.Encoder
    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return doubleMetaphone((String) obj);
        }
        throw new EncoderException("DoubleMetaphone encode parameter is not of type String");
    }

    @Override // org.apache.commons.codec.StringEncoder
    public String encode(String str) {
        return doubleMetaphone(str);
    }

    public int getMaxCodeLen() {
        return this.maxCodeLen;
    }

    public boolean isDoubleMetaphoneEqual(String str, String str2) {
        return isDoubleMetaphoneEqual(str, str2, false);
    }

    public boolean isDoubleMetaphoneEqual(String str, String str2, boolean z2) {
        return doubleMetaphone(str, z2).equals(doubleMetaphone(str2, z2));
    }

    public void setMaxCodeLen(int i2) {
        this.maxCodeLen = i2;
    }
}
