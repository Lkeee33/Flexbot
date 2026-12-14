package com.google.zxing.datamatrix;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.Dimension;
import com.google.zxing.EncodeHintType;
import com.google.zxing.Writer;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.datamatrix.encoder.DefaultPlacement;
import com.google.zxing.datamatrix.encoder.ErrorCorrection;
import com.google.zxing.datamatrix.encoder.HighLevelEncoder;
import com.google.zxing.datamatrix.encoder.SymbolInfo;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import com.google.zxing.qrcode.encoder.ByteMatrix;
import java.util.Map;

/* JADX INFO: loaded from: classes15.dex */
public final class DataMatrixWriter implements Writer {
    private static BitMatrix convertByteMatrixToBitMatrix(ByteMatrix byteMatrix) {
        int i2 = byteMatrix.width;
        int i3 = byteMatrix.height;
        BitMatrix bitMatrix = new BitMatrix(i2, i3);
        int[] iArr = bitMatrix.bits;
        int length = iArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            iArr[i4] = 0;
        }
        for (int i5 = 0; i5 < i2; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (byteMatrix.get(i5, i6) == 1) {
                    bitMatrix.set(i5, i6);
                }
            }
        }
        return bitMatrix;
    }

    private static BitMatrix encodeLowLevel(DefaultPlacement defaultPlacement, SymbolInfo symbolInfo) {
        int horizontalDataRegions = symbolInfo.getHorizontalDataRegions();
        int i2 = symbolInfo.matrixWidth;
        int i3 = horizontalDataRegions * i2;
        int i4 = symbolInfo.matrixHeight;
        int verticalDataRegions = symbolInfo.getVerticalDataRegions() * i4;
        ByteMatrix byteMatrix = new ByteMatrix(symbolInfo.getSymbolWidth(), (symbolInfo.getVerticalDataRegions() * 2) + (symbolInfo.getVerticalDataRegions() * i4));
        int i5 = 0;
        for (int i6 = 0; i6 < verticalDataRegions; i6++) {
            int i7 = i6 % i4;
            if (i7 == 0) {
                int i8 = 0;
                for (int i9 = 0; i9 < symbolInfo.getSymbolWidth(); i9++) {
                    byteMatrix.set(i8, i5, i9 % 2 == 0);
                    i8++;
                }
                i5++;
            }
            int i10 = 0;
            for (int i11 = 0; i11 < i3; i11++) {
                int i12 = i11 % i2;
                if (i12 == 0) {
                    byteMatrix.set(i10, i5, true);
                    i10++;
                }
                byteMatrix.set(i10, i5, defaultPlacement.bits[(defaultPlacement.numcols * i6) + i11] == 1);
                int i13 = i10 + 1;
                if (i12 == i2 - 1) {
                    byteMatrix.set(i13, i5, i6 % 2 == 0);
                    i10 += 2;
                } else {
                    i10 = i13;
                }
            }
            int i14 = i5 + 1;
            if (i7 == i4 - 1) {
                int i15 = 0;
                for (int i16 = 0; i16 < symbolInfo.getSymbolWidth(); i16++) {
                    byteMatrix.set(i15, i14, true);
                    i15++;
                }
                i5 += 2;
            } else {
                i5 = i14;
            }
        }
        return convertByteMatrixToBitMatrix(byteMatrix);
    }

    @Override // com.google.zxing.Writer
    public final BitMatrix encode(String str, BarcodeFormat barcodeFormat, int i2, int i3, Map<EncodeHintType, ?> map) {
        Dimension dimension;
        int i4;
        int i5;
        byte[] bArr;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (barcodeFormat != BarcodeFormat.DATA_MATRIX) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got " + barcodeFormat);
        }
        if (i2 < 0 || i3 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i2 + 'x' + i3);
        }
        SymbolShapeHint symbolShapeHint = SymbolShapeHint.FORCE_NONE;
        Dimension dimension2 = null;
        if (map != null) {
            SymbolShapeHint symbolShapeHint2 = (SymbolShapeHint) map.get(EncodeHintType.DATA_MATRIX_SHAPE);
            if (symbolShapeHint2 != null) {
                symbolShapeHint = symbolShapeHint2;
            }
            Dimension dimension3 = (Dimension) map.get(EncodeHintType.MIN_SIZE);
            if (dimension3 == null) {
                dimension3 = null;
            }
            dimension = (Dimension) map.get(EncodeHintType.MAX_SIZE);
            if (dimension == null) {
                dimension = null;
            }
            dimension2 = dimension3;
        } else {
            dimension = null;
        }
        String strEncodeHighLevel = HighLevelEncoder.encodeHighLevel(str, symbolShapeHint, dimension2, dimension);
        SymbolInfo symbolInfoLookup = SymbolInfo.lookup(strEncodeHighLevel.length(), symbolShapeHint, dimension2, dimension, true);
        String strEncodeECC200 = ErrorCorrection.encodeECC200(strEncodeHighLevel, symbolInfoLookup);
        int horizontalDataRegions = symbolInfoLookup.matrixWidth * symbolInfoLookup.getHorizontalDataRegions();
        int verticalDataRegions = symbolInfoLookup.matrixHeight * symbolInfoLookup.getVerticalDataRegions();
        DefaultPlacement defaultPlacement = new DefaultPlacement(strEncodeECC200, horizontalDataRegions, verticalDataRegions);
        int i6 = 4;
        int i7 = 0;
        int i8 = 0;
        int i9 = 4;
        while (true) {
            if (i9 == verticalDataRegions && i7 == 0) {
                int i10 = verticalDataRegions - 1;
                defaultPlacement.module(i10, 0, i8, 1);
                defaultPlacement.module(i10, 1, i8, 2);
                defaultPlacement.module(i10, 2, i8, 3);
                defaultPlacement.module(0, horizontalDataRegions - 2, i8, i6);
                int i11 = horizontalDataRegions - 1;
                defaultPlacement.module(0, i11, i8, 5);
                defaultPlacement.module(1, i11, i8, 6);
                defaultPlacement.module(2, i11, i8, 7);
                defaultPlacement.module(3, i11, i8, 8);
                i8++;
            }
            i4 = verticalDataRegions - 2;
            if (i9 == i4 && i7 == 0 && horizontalDataRegions % 4 != 0) {
                defaultPlacement.module(verticalDataRegions - 3, 0, i8, 1);
                defaultPlacement.module(i4, 0, i8, 2);
                defaultPlacement.module(verticalDataRegions - 1, 0, i8, 3);
                defaultPlacement.module(0, horizontalDataRegions - 4, i8, i6);
                defaultPlacement.module(0, horizontalDataRegions - 3, i8, 5);
                defaultPlacement.module(0, horizontalDataRegions - 2, i8, 6);
                int i12 = horizontalDataRegions - 1;
                defaultPlacement.module(0, i12, i8, 7);
                defaultPlacement.module(1, i12, i8, 8);
                i8++;
            }
            if (i9 == i4 && i7 == 0 && horizontalDataRegions % 8 == i6) {
                defaultPlacement.module(verticalDataRegions - 3, 0, i8, 1);
                defaultPlacement.module(i4, 0, i8, 2);
                defaultPlacement.module(verticalDataRegions - 1, 0, i8, 3);
                defaultPlacement.module(0, horizontalDataRegions - 2, i8, i6);
                int i13 = horizontalDataRegions - 1;
                defaultPlacement.module(0, i13, i8, 5);
                defaultPlacement.module(1, i13, i8, 6);
                defaultPlacement.module(2, i13, i8, 7);
                defaultPlacement.module(3, i13, i8, 8);
                i8++;
            }
            if (i9 == verticalDataRegions + 4 && i7 == 2 && horizontalDataRegions % 8 == 0) {
                int i14 = verticalDataRegions - 1;
                defaultPlacement.module(i14, 0, i8, 1);
                int i15 = horizontalDataRegions - 1;
                defaultPlacement.module(i14, i15, i8, 2);
                int i16 = horizontalDataRegions - 3;
                defaultPlacement.module(0, i16, i8, 3);
                int i17 = horizontalDataRegions - 2;
                defaultPlacement.module(0, i17, i8, i6);
                defaultPlacement.module(0, i15, i8, 5);
                defaultPlacement.module(1, i16, i8, 6);
                defaultPlacement.module(1, i17, i8, 7);
                defaultPlacement.module(1, i15, i8, 8);
                i8++;
            }
            while (true) {
                i5 = defaultPlacement.numcols;
                bArr = defaultPlacement.bits;
                if (i9 < verticalDataRegions && i7 >= 0 && bArr[(i9 * i5) + i7] < 0) {
                    defaultPlacement.utah(i9, i7, i8);
                    i8++;
                }
                int i18 = i9 - 2;
                int i19 = i7 + 2;
                if (i18 < 0 || i19 >= horizontalDataRegions) {
                    break;
                }
                i9 = i18;
                i7 = i19;
            }
            int i20 = i9 - 1;
            int i21 = i7 + 5;
            while (true) {
                if (i20 >= 0 && i21 < horizontalDataRegions && bArr[(i20 * i5) + i21] < 0) {
                    defaultPlacement.utah(i20, i21, i8);
                    i8++;
                }
                int i22 = i20 + 2;
                int i23 = i21 - 2;
                if (i22 >= verticalDataRegions || i23 < 0) {
                    break;
                }
                i20 = i22;
                i21 = i23;
            }
            i9 = i20 + 5;
            i7 = i21 - 1;
            if (i9 >= verticalDataRegions && i7 >= horizontalDataRegions) {
                break;
            }
            i6 = 4;
        }
        int i24 = horizontalDataRegions - 1;
        int i25 = verticalDataRegions - 1;
        if (bArr[(i25 * i5) + i24] < 0) {
            bArr[(i25 * i5) + i24] = 1;
            bArr[(i4 * i5) + (horizontalDataRegions - 2)] = 1;
        }
        return encodeLowLevel(defaultPlacement, symbolInfoLookup);
    }
}
