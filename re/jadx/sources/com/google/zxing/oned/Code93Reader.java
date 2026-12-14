package com.google.zxing.oned;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.rabbit.android.error.ErrorCode;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import java.util.Arrays;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes15.dex */
public final class Code93Reader extends OneDReader {
    private static final int ASTERISK_ENCODING;
    private static final int[] CHARACTER_ENCODINGS;
    private static final String ALPHABET_STRING = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*";
    private static final char[] ALPHABET = ALPHABET_STRING.toCharArray();
    public final StringBuilder decodeRowResult = new StringBuilder(20);
    public final int[] counters = new int[6];

    static {
        int[] iArr = {276, 328, 324, 322, 296, ErrorCode.TE_TCS_DEACTIVATE_CHAT, ErrorCode.TE_TCS_INITIATE_CHAT, 336, 274, ErrorCode.TE_GET_TRANSPORTER_DETAILS_5XX, TypedValues.CycleType.TYPE_WAVE_OFFSET, 420, 418, 404, 402, 394, 360, 356, 354, 308, 282, 344, 332, 326, 300, ErrorCode.TE_REJECT_INSTANTOFFER_GENERICERROR, 436, 434, 428, 422, 406, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, ErrorCode.TE_TCS_INITIATE_CHAT_INVALID_NUMBER, 474, 470, 306, 350};
        CHARACTER_ENCODINGS = iArr;
        ASTERISK_ENCODING = iArr[47];
    }

    private static void checkChecksums(CharSequence charSequence) throws ChecksumException {
        int length = charSequence.length();
        checkOneChecksum(charSequence, length - 2, 20);
        checkOneChecksum(charSequence, length - 1, 15);
    }

    private static void checkOneChecksum(CharSequence charSequence, int i2, int i3) throws ChecksumException {
        int iIndexOf = 0;
        int i4 = 1;
        for (int i5 = i2 - 1; i5 >= 0; i5--) {
            iIndexOf += ALPHABET_STRING.indexOf(charSequence.charAt(i5)) * i4;
            i4++;
            if (i4 > i3) {
                i4 = 1;
            }
        }
        if (charSequence.charAt(i2) != ALPHABET[iIndexOf % 47]) {
            throw ChecksumException.getChecksumInstance();
        }
    }

    private static String decodeExtended(CharSequence charSequence) throws FormatException {
        int i2;
        char c2;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i3 = 0;
        while (i3 < length) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt >= 'a' && cCharAt <= 'd') {
                if (i3 >= length - 1) {
                    throw FormatException.getFormatInstance();
                }
                i3++;
                char cCharAt2 = charSequence.charAt(i3);
                switch (cCharAt) {
                    case 'a':
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            throw FormatException.getFormatInstance();
                        }
                        i2 = cCharAt2 - '@';
                        c2 = (char) i2;
                        sb.append(c2);
                        break;
                    case 'b':
                        if (cCharAt2 >= 'A' && cCharAt2 <= 'E') {
                            i2 = cCharAt2 - '&';
                        } else {
                            if (cCharAt2 < 'F' || cCharAt2 > 'W') {
                                throw FormatException.getFormatInstance();
                            }
                            i2 = cCharAt2 - 11;
                        }
                        c2 = (char) i2;
                        sb.append(c2);
                        break;
                    case 'c':
                        if (cCharAt2 >= 'A' && cCharAt2 <= 'O') {
                            i2 = cCharAt2 - ' ';
                            c2 = (char) i2;
                        } else {
                            if (cCharAt2 != 'Z') {
                                throw FormatException.getFormatInstance();
                            }
                            c2 = AbstractJsonLexerKt.COLON;
                        }
                        sb.append(c2);
                        break;
                    case 'd':
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            throw FormatException.getFormatInstance();
                        }
                        i2 = cCharAt2 + ' ';
                        c2 = (char) i2;
                        sb.append(c2);
                        break;
                    default:
                        c2 = 0;
                        sb.append(c2);
                        break;
                }
            } else {
                sb.append(cCharAt);
            }
            i3++;
        }
        return sb.toString();
    }

    private static char patternToChar(int i2) throws NotFoundException {
        int i3 = 0;
        while (true) {
            int[] iArr = CHARACTER_ENCODINGS;
            if (i3 >= iArr.length) {
                throw NotFoundException.getNotFoundInstance();
            }
            if (iArr[i3] == i2) {
                return ALPHABET[i3];
            }
            i3++;
        }
    }

    private static int toPattern(int[] iArr) {
        int length = iArr.length;
        int i2 = 0;
        for (int i3 : iArr) {
            i2 += i3;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            int iRound = Math.round((iArr[i5] * 9.0f) / i2);
            if (iRound < 1 || iRound > 4) {
                return -1;
            }
            if ((i5 & 1) == 0) {
                for (int i6 = 0; i6 < iRound; i6++) {
                    i4 = (i4 << 1) | 1;
                }
            } else {
                i4 <<= iRound;
            }
        }
        return i4;
    }

    @Override // com.google.zxing.oned.OneDReader
    public final Result decodeRow(int i2, BitArray bitArray, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int i3 = bitArray.size;
        int nextSet = bitArray.getNextSet(0);
        int[] iArr = this.counters;
        Arrays.fill(iArr, 0);
        int length = iArr.length;
        boolean z2 = false;
        int i4 = 0;
        int i5 = nextSet;
        while (nextSet < i3) {
            if (bitArray.get(nextSet) ^ z2) {
                iArr[i4] = iArr[i4] + 1;
            } else {
                int i6 = length - 1;
                if (i4 != i6) {
                    i4++;
                } else if (toPattern(iArr) == ASTERISK_ENCODING) {
                    int[] iArr2 = {i5, nextSet};
                    int nextSet2 = bitArray.getNextSet(iArr2[1]);
                    int i7 = bitArray.size;
                    Arrays.fill(iArr, 0);
                    StringBuilder sb = this.decodeRowResult;
                    sb.setLength(0);
                    while (true) {
                        OneDReader.recordPattern(bitArray, nextSet2, iArr);
                        int pattern = toPattern(iArr);
                        if (pattern < 0) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                        char cPatternToChar = patternToChar(pattern);
                        sb.append(cPatternToChar);
                        int i8 = nextSet2;
                        for (int i9 : iArr) {
                            i8 += i9;
                        }
                        int nextSet3 = bitArray.getNextSet(i8);
                        if (cPatternToChar == '*') {
                            sb.deleteCharAt(sb.length() - 1);
                            int i10 = 0;
                            for (int i11 : iArr) {
                                i10 += i11;
                            }
                            if (nextSet3 == i7 || !bitArray.get(nextSet3)) {
                                throw NotFoundException.getNotFoundInstance();
                            }
                            if (sb.length() < 2) {
                                throw NotFoundException.getNotFoundInstance();
                            }
                            checkChecksums(sb);
                            sb.setLength(sb.length() - 2);
                            float f2 = i2;
                            return new Result(decodeExtended(sb), null, new ResultPoint[]{new ResultPoint((iArr2[1] + iArr2[0]) / 2.0f, f2), new ResultPoint((i10 / 2.0f) + nextSet2, f2)}, BarcodeFormat.CODE_93);
                        }
                        nextSet2 = nextSet3;
                    }
                } else {
                    i5 += iArr[0] + iArr[1];
                    int i12 = length - 2;
                    System.arraycopy(iArr, 2, iArr, 0, i12);
                    iArr[i12] = 0;
                    iArr[i6] = 0;
                    i4--;
                }
                iArr[i4] = 1;
                z2 = !z2;
            }
            nextSet++;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
