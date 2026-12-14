package org.apache.commons.codec.language;

import io.ktor.util.date.GMTDateParser;
import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: loaded from: classes20.dex */
public class Metaphone implements StringEncoder {
    private static final String FRONTV = "EIY";
    private static final String VARSON = "CSPTG";
    private static final String VOWELS = "AEIOU";
    private int maxCodeLen = 4;

    private boolean isLastChar(int i2, int i3) {
        return i3 + 1 == i2;
    }

    private boolean isNextChar(StringBuffer stringBuffer, int i2, char c2) {
        return i2 >= 0 && i2 < stringBuffer.length() - 1 && stringBuffer.charAt(i2 + 1) == c2;
    }

    private boolean isPreviousChar(StringBuffer stringBuffer, int i2, char c2) {
        return i2 > 0 && i2 < stringBuffer.length() && stringBuffer.charAt(i2 - 1) == c2;
    }

    private boolean isVowel(StringBuffer stringBuffer, int i2) {
        return VOWELS.indexOf(stringBuffer.charAt(i2)) >= 0;
    }

    private boolean regionMatch(StringBuffer stringBuffer, int i2, String str) {
        if (i2 < 0 || (str.length() + i2) - 1 >= stringBuffer.length()) {
            return false;
        }
        return stringBuffer.substring(i2, str.length() + i2).equals(str);
    }

    @Override // org.apache.commons.codec.Encoder
    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return metaphone((String) obj);
        }
        throw new EncoderException("Parameter supplied to Metaphone encode is not of type java.lang.String");
    }

    @Override // org.apache.commons.codec.StringEncoder
    public String encode(String str) {
        return metaphone(str);
    }

    public int getMaxCodeLen() {
        return this.maxCodeLen;
    }

    public boolean isMetaphoneEqual(String str, String str2) {
        return metaphone(str).equals(metaphone(str2));
    }

    /* JADX WARN: Code duplicated, block: B:131:0x0213  */
    public String metaphone(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        boolean z2 = true;
        if (str.length() == 1) {
            return str.toUpperCase(Locale.ENGLISH);
        }
        char[] charArray = str.toUpperCase(Locale.ENGLISH).toCharArray();
        StringBuffer stringBuffer = new StringBuffer(40);
        StringBuffer stringBuffer2 = new StringBuffer(10);
        int i2 = 0;
        char c2 = charArray[0];
        if (c2 != 'A') {
            if (c2 == 'G' || c2 == 'K' || c2 == 'P') {
                if (charArray[1] == 'N') {
                    stringBuffer.append(charArray, 1, charArray.length - 1);
                } else {
                    stringBuffer.append(charArray);
                }
            } else if (c2 == 'W') {
                char c3 = charArray[1];
                if (c3 == 'R') {
                    stringBuffer.append(charArray, 1, charArray.length - 1);
                } else if (c3 == 'H') {
                    stringBuffer.append(charArray, 1, charArray.length - 1);
                    stringBuffer.setCharAt(0, 'W');
                } else {
                    stringBuffer.append(charArray);
                }
            } else if (c2 != 'X') {
                stringBuffer.append(charArray);
            } else {
                charArray[0] = 'S';
                stringBuffer.append(charArray);
            }
        } else if (charArray[1] == 'E') {
            stringBuffer.append(charArray, 1, charArray.length - 1);
        } else {
            stringBuffer.append(charArray);
        }
        int length = stringBuffer.length();
        while (stringBuffer2.length() < getMaxCodeLen() && i2 < length) {
            char cCharAt = stringBuffer.charAt(i2);
            if (cCharAt == 'C' || !isPreviousChar(stringBuffer, i2, cCharAt)) {
                switch (cCharAt) {
                    case 'A':
                    case 'E':
                    case 'I':
                    case 'O':
                    case 'U':
                        if (i2 == 0) {
                            stringBuffer2.append(cCharAt);
                        }
                        break;
                    case 'B':
                        if (!isPreviousChar(stringBuffer, i2, GMTDateParser.MONTH) || !isLastChar(length, i2)) {
                            stringBuffer2.append(cCharAt);
                        }
                        break;
                    case 'C':
                        if (!isPreviousChar(stringBuffer, i2, 'S') || isLastChar(length, i2) || FRONTV.indexOf(stringBuffer.charAt(i2 + 1)) < 0) {
                            if (regionMatch(stringBuffer, i2, "CIA")) {
                                stringBuffer2.append('X');
                            } else if (!isLastChar(length, i2) && FRONTV.indexOf(stringBuffer.charAt(i2 + 1)) >= 0) {
                                stringBuffer2.append('S');
                            } else if ((isPreviousChar(stringBuffer, i2, 'S') && isNextChar(stringBuffer, i2, 'H')) || !isNextChar(stringBuffer, i2, 'H')) {
                                stringBuffer2.append('K');
                            } else if (i2 == 0 && length >= 3 && isVowel(stringBuffer, 2)) {
                                stringBuffer2.append('K');
                            } else {
                                stringBuffer2.append('X');
                            }
                        }
                        break;
                    case 'D':
                        if (!isLastChar(length, i2 + 1) && isNextChar(stringBuffer, i2, 'G')) {
                            int i3 = i2 + 2;
                            if (FRONTV.indexOf(stringBuffer.charAt(i3)) < 0) {
                                stringBuffer2.append('T');
                            } else {
                                stringBuffer2.append('J');
                                i2 = i3;
                            }
                        } else {
                            stringBuffer2.append('T');
                        }
                        break;
                    case 'F':
                    case 'J':
                    case 'L':
                    case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
                    case 'N':
                    case 'R':
                        stringBuffer2.append(cCharAt);
                        break;
                    case 'G':
                        int i4 = i2 + 1;
                        if ((!isLastChar(length, i4) || !isNextChar(stringBuffer, i2, 'H')) && ((isLastChar(length, i4) || !isNextChar(stringBuffer, i2, 'H') || isVowel(stringBuffer, i2 + 2)) && (i2 <= 0 || (!regionMatch(stringBuffer, i2, "GN") && !regionMatch(stringBuffer, i2, "GNED"))))) {
                            boolean zIsPreviousChar = isPreviousChar(stringBuffer, i2, 'G');
                            if (isLastChar(length, i2) || FRONTV.indexOf(stringBuffer.charAt(i4)) < 0 || zIsPreviousChar) {
                                stringBuffer2.append('K');
                            } else {
                                stringBuffer2.append('J');
                            }
                        }
                        break;
                    case 'H':
                        if (!isLastChar(length, i2) && ((i2 <= 0 || VARSON.indexOf(stringBuffer.charAt(i2 - 1)) < 0) && isVowel(stringBuffer, i2 + 1))) {
                            stringBuffer2.append('H');
                        }
                        break;
                    case 'K':
                        if (i2 <= 0 || !isPreviousChar(stringBuffer, i2, 'C')) {
                            stringBuffer2.append(cCharAt);
                        }
                        break;
                    case 'P':
                        if (!isNextChar(stringBuffer, i2, 'H')) {
                            stringBuffer2.append(cCharAt);
                        } else {
                            stringBuffer2.append('F');
                        }
                        break;
                    case 'Q':
                        stringBuffer2.append('K');
                        break;
                    case 'S':
                        if (regionMatch(stringBuffer, i2, "SH") || regionMatch(stringBuffer, i2, "SIO") || regionMatch(stringBuffer, i2, "SIA")) {
                            stringBuffer2.append('X');
                        } else {
                            stringBuffer2.append('S');
                        }
                        break;
                    case 'T':
                        if (regionMatch(stringBuffer, i2, "TIA") || regionMatch(stringBuffer, i2, "TIO")) {
                            stringBuffer2.append('X');
                        } else if (!regionMatch(stringBuffer, i2, "TCH")) {
                            if (!regionMatch(stringBuffer, i2, "TH")) {
                                stringBuffer2.append('T');
                            } else {
                                stringBuffer2.append('0');
                            }
                        }
                        break;
                    case 'V':
                        stringBuffer2.append('F');
                        break;
                    case 'W':
                    case 'Y':
                        if (!isLastChar(length, i2) && isVowel(stringBuffer, i2 + 1)) {
                            stringBuffer2.append(cCharAt);
                        }
                        break;
                    case 'X':
                        stringBuffer2.append('K');
                        stringBuffer2.append('S');
                        break;
                    case 'Z':
                        stringBuffer2.append('S');
                        break;
                }
                i2++;
            } else {
                i2++;
            }
            if (stringBuffer2.length() > getMaxCodeLen()) {
                stringBuffer2.setLength(getMaxCodeLen());
            }
            z2 = z2;
        }
        return stringBuffer2.toString();
    }

    public void setMaxCodeLen(int i2) {
        this.maxCodeLen = i2;
    }
}
