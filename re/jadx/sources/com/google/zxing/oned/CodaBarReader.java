package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes15.dex */
public final class CodaBarReader extends OneDReader {
    private static final float MAX_ACCEPTABLE = 2.0f;
    private static final int MIN_CHARACTER_LENGTH = 3;
    private static final float PADDING = 1.5f;
    private static final String ALPHABET_STRING = "0123456789-$:/.+ABCD";
    static final char[] ALPHABET = ALPHABET_STRING.toCharArray();
    static final int[] CHARACTER_ENCODINGS = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};
    private static final char[] STARTEND_ENCODING = {'A', 'B', 'C', 'D'};
    public final StringBuilder decodeRowResult = new StringBuilder(20);
    public int[] counters = new int[80];
    public int counterLength = 0;

    public static boolean arrayContains(char[] cArr, char c2) {
        if (cArr != null) {
            for (char c3 : cArr) {
                if (c3 == c2) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.zxing.oned.OneDReader
    public final Result decodeRow(int i2, BitArray bitArray, Map<DecodeHintType, ?> map) throws NotFoundException {
        int i3;
        Arrays.fill(this.counters, 0);
        this.counterLength = 0;
        int nextUnset = bitArray.getNextUnset(0);
        int i4 = bitArray.size;
        if (nextUnset >= i4) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i5 = 1;
        int i6 = 0;
        boolean z2 = true;
        while (nextUnset < i4) {
            if (bitArray.get(nextUnset) ^ z2) {
                i6++;
            } else {
                int[] iArr = this.counters;
                int i7 = this.counterLength;
                iArr[i7] = i6;
                int i8 = i7 + 1;
                this.counterLength = i8;
                if (i8 >= iArr.length) {
                    int[] iArr2 = new int[i8 * 2];
                    System.arraycopy(iArr, 0, iArr2, 0, i8);
                    this.counters = iArr2;
                }
                z2 = !z2;
                i6 = 1;
            }
            nextUnset++;
        }
        int[] iArr3 = this.counters;
        int i9 = this.counterLength;
        iArr3[i9] = i6;
        int i10 = i9 + 1;
        this.counterLength = i10;
        if (i10 >= iArr3.length) {
            int[] iArr4 = new int[i10 * 2];
            System.arraycopy(iArr3, 0, iArr4, 0, i10);
            this.counters = iArr4;
        }
        int i11 = 1;
        while (i11 < this.counterLength) {
            int narrowWidePattern = toNarrowWidePattern(i11);
            if (narrowWidePattern != -1 && arrayContains(STARTEND_ENCODING, ALPHABET[narrowWidePattern])) {
                int i12 = 0;
                for (int i13 = i11; i13 < i11 + 7; i13++) {
                    i12 += this.counters[i13];
                }
                if (i11 == i5 || this.counters[i11 - 1] >= i12 / 2) {
                    StringBuilder sb = this.decodeRowResult;
                    sb.setLength(0);
                    int i14 = i11;
                    while (true) {
                        int narrowWidePattern2 = toNarrowWidePattern(i14);
                        if (narrowWidePattern2 == -1) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                        sb.append((char) narrowWidePattern2);
                        i3 = i14 + 8;
                        if ((sb.length() > i5 && arrayContains(STARTEND_ENCODING, ALPHABET[narrowWidePattern2])) || i3 >= this.counterLength) {
                            break;
                        }
                        i14 = i3;
                    }
                    int i15 = i14 + 7;
                    int i16 = this.counters[i15];
                    int i17 = 0;
                    for (int i18 = -8; i18 < -1; i18++) {
                        i17 += this.counters[i3 + i18];
                    }
                    int i19 = 2;
                    if (i3 < this.counterLength && i16 < i17 / 2) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    int[] iArr5 = new int[4];
                    iArr5[0] = 0;
                    iArr5[i5] = 0;
                    iArr5[2] = 0;
                    char c2 = 3;
                    iArr5[3] = 0;
                    int[] iArr6 = new int[4];
                    iArr6[0] = 0;
                    iArr6[i5] = 0;
                    iArr6[2] = 0;
                    iArr6[3] = 0;
                    int length = sb.length() - 1;
                    int i20 = i11;
                    int i21 = 0;
                    while (true) {
                        int i22 = CHARACTER_ENCODINGS[sb.charAt(i21)];
                        int i23 = 6;
                        while (i23 >= 0) {
                            int i24 = ((i22 & 1) * 2) + (i23 & 1);
                            iArr5[i24] = iArr5[i24] + this.counters[i20 + i23];
                            iArr6[i24] = iArr6[i24] + 1;
                            i22 >>= 1;
                            i23--;
                            i5 = i5;
                        }
                        int i25 = i5;
                        if (i21 >= length) {
                            break;
                        }
                        i20 += 8;
                        i21++;
                        c2 = c2;
                        i5 = i25;
                        i19 = i19;
                    }
                    float[] fArr = new float[4];
                    float[] fArr2 = new float[4];
                    int i26 = 0;
                    while (i26 < i19) {
                        fArr2[i26] = 0.0f;
                        int i27 = i26 + 2;
                        int i28 = i19;
                        float f2 = iArr5[i26] / iArr6[i26];
                        float f3 = iArr5[i27];
                        float f4 = iArr6[i27];
                        float f5 = ((f3 / f4) + f2) / 2.0f;
                        fArr2[i27] = f5;
                        fArr[i26] = f5;
                        fArr[i27] = ((f3 * 2.0f) + 1.5f) / f4;
                        i26++;
                        i19 = i28;
                    }
                    int i29 = i11;
                    int i30 = 0;
                    loop8: while (true) {
                        int i31 = CHARACTER_ENCODINGS[sb.charAt(i30)];
                        for (int i32 = 6; i32 >= 0; i32--) {
                            int i33 = ((i31 & 1) * 2) + (i32 & 1);
                            float f6 = this.counters[i29 + i32];
                            if (f6 < fArr2[i33] || f6 > fArr[i33]) {
                                break loop8;
                            }
                            i31 >>= 1;
                        }
                        if (i30 >= length) {
                            for (int i34 = 0; i34 < sb.length(); i34++) {
                                sb.setCharAt(i34, ALPHABET[sb.charAt(i34)]);
                            }
                            char cCharAt = sb.charAt(0);
                            char[] cArr = STARTEND_ENCODING;
                            if (!arrayContains(cArr, cCharAt)) {
                                throw NotFoundException.getNotFoundInstance();
                            }
                            if (!arrayContains(cArr, sb.charAt(sb.length() - 1))) {
                                throw NotFoundException.getNotFoundInstance();
                            }
                            if (sb.length() <= 3) {
                                throw NotFoundException.getNotFoundInstance();
                            }
                            if (map == null || !map.containsKey(DecodeHintType.RETURN_CODABAR_START_END)) {
                                sb.deleteCharAt(sb.length() - 1);
                                sb.deleteCharAt(0);
                            }
                            int i35 = 0;
                            for (int i36 = 0; i36 < i11; i36++) {
                                i35 += this.counters[i36];
                            }
                            float f7 = i35;
                            while (i11 < i15) {
                                i35 += this.counters[i11];
                                i11++;
                            }
                            float f8 = i2;
                            return new Result(sb.toString(), null, new ResultPoint[]{new ResultPoint(f7, f8), new ResultPoint(i35, f8)}, BarcodeFormat.CODABAR);
                        }
                        i29 += 8;
                        i30++;
                    }
                    throw NotFoundException.getNotFoundInstance();
                }
            }
            i11 += 2;
            i5 = i5;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final int toNarrowWidePattern(int i2) {
        int i3 = i2 + 7;
        if (i3 >= this.counterLength) {
            return -1;
        }
        int[] iArr = this.counters;
        int i4 = Integer.MAX_VALUE;
        int i5 = 0;
        int i6 = Integer.MAX_VALUE;
        int i7 = 0;
        for (int i8 = i2; i8 < i3; i8 += 2) {
            int i9 = iArr[i8];
            if (i9 < i6) {
                i6 = i9;
            }
            if (i9 > i7) {
                i7 = i9;
            }
        }
        int i10 = (i6 + i7) / 2;
        int i11 = 0;
        for (int i12 = i2 + 1; i12 < i3; i12 += 2) {
            int i13 = iArr[i12];
            if (i13 < i4) {
                i4 = i13;
            }
            if (i13 > i11) {
                i11 = i13;
            }
        }
        int i14 = (i4 + i11) / 2;
        int i15 = 128;
        int i16 = 0;
        for (int i17 = 0; i17 < 7; i17++) {
            i15 >>= 1;
            if (iArr[i2 + i17] > ((i17 & 1) == 0 ? i10 : i14)) {
                i16 |= i15;
            }
        }
        while (true) {
            int[] iArr2 = CHARACTER_ENCODINGS;
            if (i5 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i5] == i16) {
                return i5;
            }
            i5++;
        }
    }
}
