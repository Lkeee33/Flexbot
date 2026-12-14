package com.google.zxing.common;

import com.google.zxing.LuminanceSource;
import com.google.zxing.NotFoundException;

/* JADX INFO: loaded from: classes15.dex */
public class GlobalHistogramBinarizer {
    private static final byte[] EMPTY = new byte[0];
    private static final int LUMINANCE_BITS = 5;
    private static final int LUMINANCE_BUCKETS = 32;
    private static final int LUMINANCE_SHIFT = 3;
    public final LuminanceSource source;
    public byte[] luminances = EMPTY;
    public final int[] buckets = new int[32];

    public GlobalHistogramBinarizer(LuminanceSource luminanceSource) {
        this.source = luminanceSource;
    }

    private static int estimateBlackPoint(int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = iArr[i5];
            if (i6 > i2) {
                i4 = i5;
                i2 = i6;
            }
            if (i6 > i3) {
                i3 = i6;
            }
        }
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = i9 - i4;
            int i11 = iArr[i9] * i10 * i10;
            if (i11 > i8) {
                i7 = i9;
                i8 = i11;
            }
        }
        if (i4 <= i7) {
            int i12 = i4;
            i4 = i7;
            i7 = i12;
        }
        if (i4 - i7 <= length / 16) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i13 = i4 - 1;
        int i14 = -1;
        int i15 = i13;
        while (i13 > i7) {
            int i16 = i13 - i7;
            int i17 = (i3 - iArr[i13]) * (i4 - i13) * i16 * i16;
            if (i17 > i14) {
                i15 = i13;
                i14 = i17;
            }
            i13--;
        }
        return i15 << 3;
    }

    public BitMatrix getBlackMatrix() throws NotFoundException {
        int[] iArr;
        LuminanceSource luminanceSource = this.source;
        int i2 = luminanceSource.width;
        int i3 = luminanceSource.height;
        BitMatrix bitMatrix = new BitMatrix(i2, i3);
        if (this.luminances.length < i2) {
            this.luminances = new byte[i2];
        }
        int i4 = 0;
        while (true) {
            iArr = this.buckets;
            if (i4 >= 32) {
                break;
            }
            iArr[i4] = 0;
            i4++;
        }
        for (int i5 = 1; i5 < 5; i5++) {
            byte[] row = luminanceSource.getRow((i3 * i5) / 5, this.luminances);
            int i6 = (i2 * 4) / 5;
            for (int i7 = i2 / 5; i7 < i6; i7++) {
                int i8 = (row[i7] & 255) >> 3;
                iArr[i8] = iArr[i8] + 1;
            }
        }
        int iEstimateBlackPoint = estimateBlackPoint(iArr);
        byte[] matrix = luminanceSource.getMatrix();
        for (int i9 = 0; i9 < i3; i9++) {
            int i10 = i9 * i2;
            for (int i11 = 0; i11 < i2; i11++) {
                if ((matrix[i10 + i11] & 255) < iEstimateBlackPoint) {
                    bitMatrix.set(i11, i9);
                }
            }
        }
        return bitMatrix;
    }

    public final BitArray getBlackRow(int i2, BitArray bitArray) throws NotFoundException {
        int[] iArr;
        LuminanceSource luminanceSource = this.source;
        int i3 = luminanceSource.width;
        if (bitArray.size < i3) {
            bitArray = new BitArray(i3);
        } else {
            int length = bitArray.bits.length;
            for (int i4 = 0; i4 < length; i4++) {
                bitArray.bits[i4] = 0;
            }
        }
        if (this.luminances.length < i3) {
            this.luminances = new byte[i3];
        }
        int i5 = 0;
        while (true) {
            iArr = this.buckets;
            if (i5 >= 32) {
                break;
            }
            iArr[i5] = 0;
            i5++;
        }
        byte[] row = luminanceSource.getRow(i2, this.luminances);
        for (int i6 = 0; i6 < i3; i6++) {
            int i7 = (row[i6] & 255) >> 3;
            iArr[i7] = iArr[i7] + 1;
        }
        int iEstimateBlackPoint = estimateBlackPoint(iArr);
        int i8 = row[0] & 255;
        int i9 = row[1] & 255;
        int i10 = 1;
        while (i10 < i3 - 1) {
            int i11 = i10 + 1;
            int i12 = row[i11] & 255;
            if ((((i9 * 4) - i8) - i12) / 2 < iEstimateBlackPoint) {
                bitArray.set(i10);
            }
            i8 = i9;
            i10 = i11;
            i9 = i12;
        }
        return bitArray;
    }
}
