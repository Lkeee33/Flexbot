package com.google.zxing.datamatrix.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;

/* JADX INFO: loaded from: classes15.dex */
public final class BitMatrixParser {
    public final BitMatrix mappingBitMatrix;
    public final BitMatrix readMappingMatrix;
    public final Version version;

    public BitMatrixParser(BitMatrix bitMatrix) throws FormatException {
        int i2 = bitMatrix.height;
        if (i2 < 8 || i2 > 144 || (i2 & 1) != 0) {
            throw FormatException.getFormatInstance();
        }
        Version version = readVersion(bitMatrix);
        this.version = version;
        int i3 = version.symbolSizeRows;
        int i4 = version.symbolSizeColumns;
        if (bitMatrix.height != i3) {
            throw new IllegalArgumentException("Dimension of bitMarix must match the version size");
        }
        int i5 = version.dataRegionSizeRows;
        int i6 = version.dataRegionSizeColumns;
        int i7 = i3 / i5;
        int i8 = i4 / i6;
        BitMatrix bitMatrix2 = new BitMatrix(i8 * i6, i7 * i5);
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = i9 * i5;
            for (int i11 = 0; i11 < i8; i11++) {
                int i12 = i11 * i6;
                for (int i13 = 0; i13 < i5; i13++) {
                    int i14 = ((i5 + 2) * i9) + 1 + i13;
                    int i15 = i10 + i13;
                    for (int i16 = 0; i16 < i6; i16++) {
                        if (bitMatrix.get(((i6 + 2) * i11) + 1 + i16, i14)) {
                            bitMatrix2.set(i12 + i16, i15);
                        }
                    }
                }
            }
        }
        this.mappingBitMatrix = bitMatrix2;
        this.readMappingMatrix = new BitMatrix(bitMatrix2.width, bitMatrix2.height);
    }

    private static Version readVersion(BitMatrix bitMatrix) throws FormatException {
        return Version.getVersionForDimensions(bitMatrix.height, bitMatrix.width);
    }

    public final boolean readModule(int i2, int i3, int i4, int i5) {
        if (i2 < 0) {
            i2 += i4;
            i3 += 4 - ((i4 + 4) & 7);
        }
        if (i3 < 0) {
            i3 += i5;
            i2 += 4 - ((i5 + 4) & 7);
        }
        this.readMappingMatrix.set(i3, i2);
        return this.mappingBitMatrix.get(i3, i2);
    }

    public final int readUtah(int i2, int i3, int i4, int i5) {
        int i6 = i2 - 2;
        int i7 = i3 - 2;
        int i8 = (readModule(i6, i7, i4, i5) ? 1 : 0) << 1;
        int i9 = i3 - 1;
        if (readModule(i6, i9, i4, i5)) {
            i8 |= 1;
        }
        int i10 = i8 << 1;
        int i11 = i2 - 1;
        if (readModule(i11, i7, i4, i5)) {
            i10 |= 1;
        }
        int i12 = i10 << 1;
        if (readModule(i11, i9, i4, i5)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (readModule(i11, i3, i4, i5)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (readModule(i2, i7, i4, i5)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        if (readModule(i2, i9, i4, i5)) {
            i15 |= 1;
        }
        int i16 = i15 << 1;
        return readModule(i2, i3, i4, i5) ? i16 | 1 : i16;
    }
}
