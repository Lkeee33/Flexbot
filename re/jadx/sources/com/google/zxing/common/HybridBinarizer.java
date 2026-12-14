package com.google.zxing.common;

import com.google.zxing.LuminanceSource;
import com.google.zxing.NotFoundException;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes15.dex */
public final class HybridBinarizer extends GlobalHistogramBinarizer {
    private static final int BLOCK_SIZE = 8;
    private static final int BLOCK_SIZE_MASK = 7;
    private static final int BLOCK_SIZE_POWER = 3;
    private static final int MINIMUM_DIMENSION = 40;
    private static final int MIN_DYNAMIC_RANGE = 24;
    public BitMatrix matrix;

    private static int[][] calculateBlackPoints(byte[] bArr, int i2, int i3, int i4, int i5) {
        char c2 = 2;
        boolean z2 = true;
        int i6 = 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i3, i2);
        int i7 = 0;
        while (i7 < i3) {
            int i8 = i7 << 3;
            int i9 = i5 - 8;
            if (i8 > i9) {
                i8 = i9;
            }
            int i10 = i6;
            while (i10 < i2) {
                int i11 = i10 << 3;
                int i12 = i4 - 8;
                if (i11 > i12) {
                    i11 = i12;
                }
                int i13 = (i8 * i4) + i11;
                char c3 = c2;
                int i14 = i6;
                int i15 = i14;
                int i16 = i15;
                int i17 = 255;
                while (i14 < 8) {
                    boolean z3 = z2;
                    for (int i18 = i6; i18 < 8; i18++) {
                        int i19 = bArr[i13 + i18] & 255;
                        i15 += i19;
                        if (i19 < i17) {
                            i17 = i19;
                        }
                        if (i19 > i16) {
                            i16 = i19;
                        }
                    }
                    if (i16 - i17 > 24) {
                        while (true) {
                            i14++;
                            i13 += i4;
                            if (i14 < 8) {
                                for (int i20 = 0; i20 < 8; i20++) {
                                    i15 += bArr[i13 + i20] & 255;
                                }
                            }
                        }
                    }
                    i14++;
                    i13 += i4;
                    z2 = z3;
                    i6 = 0;
                }
                boolean z4 = z2;
                int i21 = i15 >> 6;
                if (i16 - i17 <= 24) {
                    i21 = i17 / 2;
                    if (i7 > 0 && i10 > 0) {
                        int[] iArr2 = iArr[i7 - 1];
                        int i22 = i10 - 1;
                        int i23 = (((iArr[i7][i22] * 2) + iArr2[i10]) + iArr2[i22]) / 4;
                        if (i17 < i23) {
                            i21 = i23;
                        }
                    }
                }
                iArr[i7][i10] = i21;
                i10++;
                c2 = c3;
                z2 = z4;
                i6 = 0;
            }
            i7++;
            i6 = 0;
        }
        return iArr;
    }

    private static void calculateThresholdForBlock(byte[] bArr, int i2, int i3, int i4, int i5, int[][] iArr, BitMatrix bitMatrix) {
        for (int i6 = 0; i6 < i3; i6++) {
            int i7 = i6 << 3;
            int i8 = i5 - 8;
            int i9 = i7 > i8 ? i8 : i7;
            for (int i10 = 0; i10 < i2; i10++) {
                int i11 = i10 << 3;
                int i12 = i4 - 8;
                int i13 = i11 > i12 ? i12 : i11;
                int iCap = cap(i10, 2, i2 - 3);
                int iCap2 = cap(i6, 2, i3 - 3);
                int i14 = 0;
                for (int i15 = -2; i15 <= 2; i15++) {
                    int[] iArr2 = iArr[iCap2 + i15];
                    i14 += iArr2[iCap - 2] + iArr2[iCap - 1] + iArr2[iCap] + iArr2[iCap + 1] + iArr2[iCap + 2];
                }
                thresholdBlock(bArr, i13, i9, i14 / 25, i4, bitMatrix);
            }
        }
    }

    private static int cap(int i2, int i3, int i4) {
        if (i2 < i3) {
            return i3;
        }
        return i2 > i4 ? i4 : i2;
    }

    private static void thresholdBlock(byte[] bArr, int i2, int i3, int i4, int i5, BitMatrix bitMatrix) {
        int i6 = (i3 * i5) + i2;
        int i7 = 0;
        while (i7 < 8) {
            for (int i8 = 0; i8 < 8; i8++) {
                if ((bArr[i6 + i8] & 255) <= i4) {
                    bitMatrix.set(i2 + i8, i3 + i7);
                }
            }
            i7++;
            i6 += i5;
        }
    }

    @Override // com.google.zxing.common.GlobalHistogramBinarizer
    public final BitMatrix getBlackMatrix() throws NotFoundException {
        BitMatrix bitMatrix = this.matrix;
        if (bitMatrix != null) {
            return bitMatrix;
        }
        LuminanceSource luminanceSource = this.source;
        int i2 = luminanceSource.width;
        int i3 = luminanceSource.height;
        if (i2 < 40 || i3 < 40) {
            this.matrix = super.getBlackMatrix();
        } else {
            byte[] matrix = luminanceSource.getMatrix();
            int i4 = i2 >> 3;
            if ((i2 & 7) != 0) {
                i4++;
            }
            int i5 = i4;
            int i6 = i3 >> 3;
            if ((i3 & 7) != 0) {
                i6++;
            }
            int i7 = i6;
            int[][] iArrCalculateBlackPoints = calculateBlackPoints(matrix, i5, i7, i2, i3);
            BitMatrix bitMatrix2 = new BitMatrix(i2, i3);
            calculateThresholdForBlock(matrix, i5, i7, i2, i3, iArrCalculateBlackPoints, bitMatrix2);
            this.matrix = bitMatrix2;
        }
        return this.matrix;
    }
}
