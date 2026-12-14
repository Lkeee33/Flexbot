package com.google.zxing.datamatrix.decoder;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonDecoder;
import com.google.zxing.common.reedsolomon.ReedSolomonException;

/* JADX INFO: loaded from: classes15.dex */
public final class Decoder {
    public final ReedSolomonDecoder rsDecoder = new ReedSolomonDecoder(GenericGF.DATA_MATRIX_FIELD_256);

    public final DecoderResult decode(BitMatrix bitMatrix) throws ChecksumException, FormatException {
        int i2;
        BitMatrix bitMatrix2;
        boolean z2;
        boolean z3;
        BitMatrixParser bitMatrixParser = new BitMatrixParser(bitMatrix);
        Version version = bitMatrixParser.version;
        byte[] bArr = new byte[version.totalCodewords];
        BitMatrix bitMatrix3 = bitMatrixParser.mappingBitMatrix;
        int i3 = bitMatrix3.height;
        int i4 = bitMatrix3.width;
        int i5 = 0;
        int i6 = 0;
        boolean z4 = false;
        int i7 = 0;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        int i8 = 4;
        while (true) {
            if (i8 == i3 && i6 == 0 && !z4) {
                int i9 = i7 + 1;
                int i10 = i3 - 1;
                int i11 = (bitMatrixParser.readModule(i10, i5, i3, i4) ? 1 : 0) << 1;
                if (bitMatrixParser.readModule(i10, 1, i3, i4)) {
                    i11 |= 1;
                }
                int i12 = i11 << 1;
                if (bitMatrixParser.readModule(i10, 2, i3, i4)) {
                    i12 |= 1;
                }
                int i13 = i12 << 1;
                if (bitMatrixParser.readModule(i5, i4 - 2, i3, i4)) {
                    i13 |= 1;
                }
                int i14 = i13 << 1;
                int i15 = i4 - 1;
                if (bitMatrixParser.readModule(i5, i15, i3, i4)) {
                    i14 |= 1;
                }
                int i16 = i14 << 1;
                if (bitMatrixParser.readModule(1, i15, i3, i4)) {
                    i16 |= 1;
                }
                int i17 = i16 << 1;
                if (bitMatrixParser.readModule(2, i15, i3, i4)) {
                    i17 |= 1;
                }
                int i18 = i17 << 1;
                if (bitMatrixParser.readModule(3, i15, i3, i4)) {
                    i18 |= 1;
                }
                bArr[i7] = (byte) i18;
                i8 -= 2;
                i6 += 2;
                i2 = i5;
                i7 = i9;
                z3 = true;
                z2 = z7;
            } else {
                int i19 = i3 - 2;
                if (i8 == i19 && i6 == 0 && (i4 & 3) != 0 && !z5) {
                    int i20 = i7 + 1;
                    int i21 = (bitMatrixParser.readModule(i3 + (-3), i5, i3, i4) ? 1 : 0) << 1;
                    if (bitMatrixParser.readModule(i19, i5, i3, i4)) {
                        i21 |= 1;
                    }
                    int i22 = i21 << 1;
                    if (bitMatrixParser.readModule(i3 - 1, i5, i3, i4)) {
                        i22 |= 1;
                    }
                    int i23 = i22 << 1;
                    if (bitMatrixParser.readModule(i5, i4 - 4, i3, i4)) {
                        i23 |= 1;
                    }
                    int i24 = i23 << 1;
                    if (bitMatrixParser.readModule(i5, i4 - 3, i3, i4)) {
                        i24 |= 1;
                    }
                    int i25 = i24 << 1;
                    if (bitMatrixParser.readModule(i5, i4 - 2, i3, i4)) {
                        i25 |= 1;
                    }
                    int i26 = i25 << 1;
                    int i27 = i4 - 1;
                    if (bitMatrixParser.readModule(i5, i27, i3, i4)) {
                        i26 |= 1;
                    }
                    int i28 = i26 << 1;
                    if (bitMatrixParser.readModule(1, i27, i3, i4)) {
                        i28 |= 1;
                    }
                    bArr[i7] = (byte) i28;
                    i8 -= 2;
                    i6 += 2;
                    i2 = i5;
                    i7 = i20;
                    z5 = true;
                    z3 = z4;
                    z2 = z7;
                } else if (i8 == i3 + 4 && i6 == 2 && (i4 & 7) == 0 && !z6) {
                    int i29 = i7 + 1;
                    int i30 = i3 - 1;
                    int i31 = (bitMatrixParser.readModule(i30, i5, i3, i4) ? 1 : 0) << 1;
                    int i32 = i4 - 1;
                    if (bitMatrixParser.readModule(i30, i32, i3, i4)) {
                        i31 |= 1;
                    }
                    int i33 = i31 << 1;
                    int i34 = i4 - 3;
                    if (bitMatrixParser.readModule(i5, i34, i3, i4)) {
                        i33 |= 1;
                    }
                    int i35 = i33 << 1;
                    int i36 = i4 - 2;
                    if (bitMatrixParser.readModule(i5, i36, i3, i4)) {
                        i35 |= 1;
                    }
                    int i37 = i35 << 1;
                    if (bitMatrixParser.readModule(i5, i32, i3, i4)) {
                        i37 |= 1;
                    }
                    int i38 = i37 << 1;
                    if (bitMatrixParser.readModule(1, i34, i3, i4)) {
                        i38 |= 1;
                    }
                    int i39 = i38 << 1;
                    if (bitMatrixParser.readModule(1, i36, i3, i4)) {
                        i39 |= 1;
                    }
                    int i40 = i39 << 1;
                    if (bitMatrixParser.readModule(1, i32, i3, i4)) {
                        i40 |= 1;
                    }
                    bArr[i7] = (byte) i40;
                    i8 -= 2;
                    i6 += 2;
                    i7 = i29;
                    z6 = true;
                    i2 = 0;
                    z3 = z4;
                    z2 = z7;
                } else if (i8 == i19 && i6 == 0 && (i4 & 7) == 4 && !z7) {
                    int i41 = i7 + 1;
                    i2 = 0;
                    int i42 = (bitMatrixParser.readModule(i3 + (-3), 0, i3, i4) ? 1 : 0) << 1;
                    if (bitMatrixParser.readModule(i19, 0, i3, i4)) {
                        i42 |= 1;
                    }
                    int i43 = i42 << 1;
                    if (bitMatrixParser.readModule(i3 - 1, 0, i3, i4)) {
                        i43 |= 1;
                    }
                    int i44 = i43 << 1;
                    if (bitMatrixParser.readModule(0, i4 - 2, i3, i4)) {
                        i44 |= 1;
                    }
                    int i45 = i44 << 1;
                    int i46 = i4 - 1;
                    if (bitMatrixParser.readModule(0, i46, i3, i4)) {
                        i45 |= 1;
                    }
                    int i47 = i45 << 1;
                    if (bitMatrixParser.readModule(1, i46, i3, i4)) {
                        i47 |= 1;
                    }
                    int i48 = i47 << 1;
                    if (bitMatrixParser.readModule(2, i46, i3, i4)) {
                        i48 |= 1;
                    }
                    int i49 = i48 << 1;
                    if (bitMatrixParser.readModule(3, i46, i3, i4)) {
                        i49 |= 1;
                    }
                    bArr[i7] = (byte) i49;
                    i8 -= 2;
                    i6 += 2;
                    i7 = i41;
                    z2 = true;
                    z3 = z4;
                } else {
                    i2 = 0;
                    while (true) {
                        bitMatrix2 = bitMatrixParser.readMappingMatrix;
                        if (i8 < i3 && i6 >= 0 && !bitMatrix2.get(i6, i8)) {
                            bArr[i7] = (byte) bitMatrixParser.readUtah(i8, i6, i3, i4);
                            i7++;
                        }
                        int i50 = i8 - 2;
                        int i51 = i6 + 2;
                        if (i50 < 0 || i51 >= i4) {
                            break;
                        }
                        i8 = i50;
                        i6 = i51;
                    }
                    int i52 = i8 - 1;
                    int i53 = i6 + 5;
                    while (true) {
                        if (i52 >= 0 && i53 < i4 && !bitMatrix2.get(i53, i52)) {
                            bArr[i7] = (byte) bitMatrixParser.readUtah(i52, i53, i3, i4);
                            i7++;
                        }
                        int i54 = i52 + 2;
                        int i55 = i53 - 2;
                        if (i54 >= i3 || i55 < 0) {
                            break;
                        }
                        i52 = i54;
                        i53 = i55;
                    }
                    i8 = i52 + 5;
                    i6 = i53 - 1;
                    z3 = z4;
                    z2 = z7;
                }
            }
            if (i8 >= i3 && i6 >= i4) {
                break;
            }
            i5 = i2;
            z4 = z3;
            z7 = z2;
        }
        if (i7 != version.totalCodewords) {
            throw FormatException.getFormatInstance();
        }
        DataBlock[] dataBlocks = DataBlock.getDataBlocks(bArr, version);
        int length = dataBlocks.length;
        int length2 = dataBlocks.length;
        int i56 = i2;
        int i57 = i56;
        while (i56 < length2) {
            i57 += dataBlocks[i56].numDataCodewords;
            i56++;
        }
        byte[] bArr2 = new byte[i57];
        for (int i58 = i2; i58 < length; i58++) {
            DataBlock dataBlock = dataBlocks[i58];
            byte[] bArr3 = dataBlock.codewords;
            int i59 = dataBlock.numDataCodewords;
            int length3 = bArr3.length;
            int[] iArr = new int[length3];
            for (int i60 = i2; i60 < length3; i60++) {
                iArr[i60] = bArr3[i60] & 255;
            }
            try {
                this.rsDecoder.decode(iArr, bArr3.length - i59);
                for (int i61 = i2; i61 < i59; i61++) {
                    bArr3[i61] = (byte) iArr[i61];
                }
                for (int i62 = i2; i62 < i59; i62++) {
                    bArr2[(i62 * length) + i58] = bArr3[i62];
                }
            } catch (ReedSolomonException unused) {
                throw ChecksumException.getChecksumInstance();
            }
        }
        return DecodedBitStreamParser.decode(bArr2);
    }
}
