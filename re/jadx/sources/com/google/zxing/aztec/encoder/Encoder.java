package com.google.zxing.aztec.encoder;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonEncoder;

/* JADX INFO: loaded from: classes15.dex */
public final class Encoder {
    public static final int DEFAULT_AZTEC_LAYERS = 0;
    public static final int DEFAULT_EC_PERCENT = 33;
    private static final int MAX_NB_BITS = 32;
    private static final int MAX_NB_BITS_COMPACT = 4;
    private static final int[] WORD_SIZE = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    private Encoder() {
    }

    private static int[] bitsToWords(BitArray bitArray, int i2, int i3) {
        int[] iArr = new int[i3];
        int i4 = bitArray.size / i2;
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = 0;
            for (int i7 = 0; i7 < i2; i7++) {
                i6 |= bitArray.get((i5 * i2) + i7) ? 1 << ((i2 - i7) - 1) : 0;
            }
            iArr[i5] = i6;
        }
        return iArr;
    }

    private static void drawBullsEye(BitMatrix bitMatrix, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4 += 2) {
            int i5 = i2 - i4;
            int i6 = i5;
            while (true) {
                int i7 = i2 + i4;
                if (i6 <= i7) {
                    bitMatrix.set(i6, i5);
                    bitMatrix.set(i6, i7);
                    bitMatrix.set(i5, i6);
                    bitMatrix.set(i7, i6);
                    i6++;
                }
            }
        }
        int i8 = i2 - i3;
        bitMatrix.set(i8, i8);
        int i9 = i8 + 1;
        bitMatrix.set(i9, i8);
        bitMatrix.set(i8, i9);
        int i10 = i2 + i3;
        bitMatrix.set(i10, i8);
        bitMatrix.set(i10, i9);
        bitMatrix.set(i10, i10 - 1);
    }

    private static void drawModeMessage(BitMatrix bitMatrix, boolean z2, int i2, BitArray bitArray) {
        int i3 = i2 / 2;
        int i4 = 0;
        if (z2) {
            while (i4 < 7) {
                int i5 = (i3 - 3) + i4;
                if (bitArray.get(i4)) {
                    bitMatrix.set(i5, i3 - 5);
                }
                if (bitArray.get(i4 + 7)) {
                    bitMatrix.set(i3 + 5, i5);
                }
                if (bitArray.get(20 - i4)) {
                    bitMatrix.set(i5, i3 + 5);
                }
                if (bitArray.get(27 - i4)) {
                    bitMatrix.set(i3 - 5, i5);
                }
                i4++;
            }
            return;
        }
        while (i4 < 10) {
            int i6 = (i4 / 5) + (i3 - 5) + i4;
            if (bitArray.get(i4)) {
                bitMatrix.set(i6, i3 - 7);
            }
            if (bitArray.get(i4 + 10)) {
                bitMatrix.set(i3 + 7, i6);
            }
            if (bitArray.get(29 - i4)) {
                bitMatrix.set(i6, i3 + 7);
            }
            if (bitArray.get(39 - i4)) {
                bitMatrix.set(i3 - 7, i6);
            }
            i4++;
        }
    }

    public static AztecCode encode(byte[] bArr) {
        return encode(bArr, 33, 0);
    }

    public static AztecCode encode(byte[] bArr, int i2, int i3) {
        char c2;
        BitArray bitArrayStuffBits;
        boolean z2;
        int iAbs;
        int i4;
        int i5;
        int i6;
        BitArray bitArrayEncode = new HighLevelEncoder(bArr).encode();
        int i7 = bitArrayEncode.size;
        char c3 = 11;
        int iM = Exif$$ExternalSyntheticOutline0.m(i7, i2, 100, 11);
        int i8 = i7 + iM;
        int i9 = 4;
        if (i3 != 0) {
            z2 = i3 < 0;
            iAbs = Math.abs(i3);
            if (iAbs > (z2 ? 4 : 32)) {
                throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i3, "Illegal value ", " for layers"));
            }
            i4 = totalBitsInLayer(iAbs, z2);
            i5 = WORD_SIZE[iAbs];
            int i10 = i4 - (i4 % i5);
            bitArrayStuffBits = stuffBits(bitArrayEncode, i5);
            int i11 = bitArrayStuffBits.size;
            if (iM + i11 > i10) {
                throw new IllegalArgumentException("Data to large for user specified layer");
            }
            if (z2 && i11 > i5 * 64) {
                throw new IllegalArgumentException("Data to large for user specified layer");
            }
        } else {
            BitArray bitArrayStuffBits2 = null;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                if (i12 > 32) {
                    throw new IllegalArgumentException("Data too large for an Aztec code");
                }
                boolean z3 = i12 <= 3;
                int i14 = z3 ? i12 + 1 : i12;
                int i15 = totalBitsInLayer(i14, z3);
                if (i8 > i15) {
                    c2 = c3;
                } else {
                    int i16 = WORD_SIZE[i14];
                    if (i13 != i16) {
                        bitArrayStuffBits2 = stuffBits(bitArrayEncode, i16);
                    } else {
                        i16 = i13;
                    }
                    int i17 = i15 - (i15 % i16);
                    if (z3) {
                        c2 = c3;
                        if (bitArrayStuffBits2.size <= i16 * 64) {
                        }
                        i13 = i16;
                    } else {
                        c2 = c3;
                    }
                    if (bitArrayStuffBits2.size + iM <= i17) {
                        bitArrayStuffBits = bitArrayStuffBits2;
                        z2 = z3;
                        iAbs = i14;
                        i4 = i15;
                        i5 = i16;
                        break;
                    }
                    i13 = i16;
                }
                i12++;
                c3 = c2;
                i9 = 4;
            }
        }
        BitArray bitArrayGenerateCheckWords = generateCheckWords(bitArrayStuffBits, i4, i5);
        BitArray bitArrayGenerateModeMessage = generateModeMessage(z2, iAbs, bitArrayStuffBits.size / i5);
        int i18 = iAbs * 4;
        int i19 = z2 ? i18 + 11 : i18 + 14;
        int[] iArr = new int[i19];
        int i20 = 2;
        if (z2) {
            for (int i21 = 0; i21 < i19; i21++) {
                iArr[i21] = i21;
            }
            i6 = i19;
        } else {
            int i22 = i19 / 2;
            i6 = (((i22 - 1) / 15) * 2) + i19 + 1;
            int i23 = i6 / 2;
            for (int i24 = 0; i24 < i22; i24++) {
                int i25 = (i24 / 15) + i24;
                iArr[(i22 - i24) - 1] = (i23 - i25) - 1;
                iArr[i22 + i24] = i25 + i23 + 1;
            }
        }
        BitMatrix bitMatrix = new BitMatrix(i6, i6);
        int i26 = 0;
        int i27 = 0;
        while (i26 < iAbs) {
            int iM2 = Util$$ExternalSyntheticOutline0.m(iAbs, i26, i9, z2 ? 9 : 12);
            for (int i28 = 0; i28 < iM2; i28++) {
                int i29 = i28 * 2;
                int i30 = 0;
                while (i30 < i20) {
                    int i31 = i20;
                    if (bitArrayGenerateCheckWords.get(i27 + i29 + i30)) {
                        int i32 = i26 * 2;
                        bitMatrix.set(iArr[i32 + i30], iArr[i32 + i28]);
                    }
                    if (bitArrayGenerateCheckWords.get((iM2 * 2) + i27 + i29 + i30)) {
                        int i33 = i26 * 2;
                        bitMatrix.set(iArr[i33 + i28], iArr[((i19 - 1) - i33) - i30]);
                    }
                    if (bitArrayGenerateCheckWords.get((iM2 * 4) + i27 + i29 + i30)) {
                        int i34 = (i19 - 1) - (i26 * 2);
                        bitMatrix.set(iArr[i34 - i30], iArr[i34 - i28]);
                    }
                    if (bitArrayGenerateCheckWords.get((iM2 * 6) + i27 + i29 + i30)) {
                        int i35 = i26 * 2;
                        bitMatrix.set(iArr[((i19 - 1) - i35) - i28], iArr[i35 + i30]);
                    }
                    i30++;
                    i20 = i31;
                }
            }
            i27 += iM2 * 8;
            i26++;
            i9 = 4;
        }
        drawModeMessage(bitMatrix, z2, i6, bitArrayGenerateModeMessage);
        if (z2) {
            drawBullsEye(bitMatrix, i6 / 2, 5);
        } else {
            int i36 = i6 / 2;
            drawBullsEye(bitMatrix, i36, 7);
            int i37 = 0;
            int i38 = 0;
            while (i37 < (i19 / 2) - 1) {
                for (int i39 = i36 & 1; i39 < i6; i39 += 2) {
                    int i40 = i36 - i38;
                    bitMatrix.set(i40, i39);
                    int i41 = i36 + i38;
                    bitMatrix.set(i41, i39);
                    bitMatrix.set(i39, i40);
                    bitMatrix.set(i39, i41);
                }
                i37 += 15;
                i38 += 16;
            }
        }
        AztecCode aztecCode = new AztecCode();
        aztecCode.matrix = bitMatrix;
        return aztecCode;
    }

    private static BitArray generateCheckWords(BitArray bitArray, int i2, int i3) {
        int i4 = bitArray.size / i3;
        ReedSolomonEncoder reedSolomonEncoder = new ReedSolomonEncoder(getGF(i3));
        int i5 = i2 / i3;
        int[] iArrBitsToWords = bitsToWords(bitArray, i3, i5);
        reedSolomonEncoder.encode(iArrBitsToWords, i5 - i4);
        BitArray bitArray2 = new BitArray();
        bitArray2.appendBits(0, i2 % i3);
        for (int i6 : iArrBitsToWords) {
            bitArray2.appendBits(i6, i3);
        }
        return bitArray2;
    }

    public static BitArray generateModeMessage(boolean z2, int i2, int i3) {
        BitArray bitArray = new BitArray();
        if (z2) {
            bitArray.appendBits(i2 - 1, 2);
            bitArray.appendBits(i3 - 1, 6);
            return generateCheckWords(bitArray, 28, 4);
        }
        bitArray.appendBits(i2 - 1, 5);
        bitArray.appendBits(i3 - 1, 11);
        return generateCheckWords(bitArray, 40, 4);
    }

    private static GenericGF getGF(int i2) {
        if (i2 == 4) {
            return GenericGF.AZTEC_PARAM;
        }
        if (i2 == 6) {
            return GenericGF.AZTEC_DATA_6;
        }
        if (i2 == 8) {
            return GenericGF.AZTEC_DATA_8;
        }
        if (i2 == 10) {
            return GenericGF.AZTEC_DATA_10;
        }
        if (i2 != 12) {
            return null;
        }
        return GenericGF.AZTEC_DATA_12;
    }

    public static BitArray stuffBits(BitArray bitArray, int i2) {
        BitArray bitArray2 = new BitArray();
        int i3 = bitArray.size;
        int i4 = (1 << i2) - 2;
        int i5 = 0;
        while (i5 < i3) {
            int i6 = 0;
            for (int i7 = 0; i7 < i2; i7++) {
                int i8 = i5 + i7;
                if (i8 >= i3 || bitArray.get(i8)) {
                    i6 |= 1 << ((i2 - 1) - i7);
                }
            }
            int i9 = i6 & i4;
            if (i9 == i4) {
                bitArray2.appendBits(i9, i2);
            } else {
                if (i9 == 0) {
                    bitArray2.appendBits(i6 | 1, i2);
                } else {
                    bitArray2.appendBits(i6, i2);
                }
                i5 += i2;
            }
            i5--;
            i5 += i2;
        }
        return bitArray2;
    }

    private static int totalBitsInLayer(int i2, boolean z2) {
        return ExifInterface$$ExternalSyntheticOutline0.m(i2, 16, z2 ? 88 : 112, i2);
    }
}
