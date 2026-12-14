package com.google.zxing.pdf417.decoder;

import com.google.zxing.ResultPoint;
import com.google.zxing.pdf417.PDF417Common;
import java.util.Formatter;

/* JADX INFO: loaded from: classes15.dex */
public final class DetectionResult {
    private static final int ADJUST_ROW_NUMBER_SKIP = 2;
    public final int barcodeColumnCount;
    public final BarcodeMetadata barcodeMetadata;
    public BoundingBox boundingBox;
    public final DetectionResultColumn[] detectionResultColumns;

    public DetectionResult(BarcodeMetadata barcodeMetadata, BoundingBox boundingBox) {
        this.barcodeMetadata = barcodeMetadata;
        int i2 = barcodeMetadata.columnCount;
        this.barcodeColumnCount = i2;
        this.boundingBox = boundingBox;
        this.detectionResultColumns = new DetectionResultColumn[i2 + 2];
    }

    private static boolean adjustRowNumber(Codeword codeword, Codeword codeword2) {
        if (codeword2 == null || !codeword2.isValidRowNumber(codeword2.rowNumber) || codeword2.bucket != codeword.bucket) {
            return false;
        }
        codeword.rowNumber = codeword2.rowNumber;
        return true;
    }

    private static int adjustRowNumberIfValid(int i2, int i3, Codeword codeword) {
        if (codeword == null || codeword.isValidRowNumber(codeword.rowNumber)) {
            return i3;
        }
        if (!codeword.isValidRowNumber(i2)) {
            return i3 + 1;
        }
        codeword.rowNumber = i2;
        return 0;
    }

    public final void adjustIndicatorColumnRowNumbers(DetectionResultColumn detectionResultColumn) {
        if (detectionResultColumn != null) {
            DetectionResultRowIndicatorColumn detectionResultRowIndicatorColumn = (DetectionResultRowIndicatorColumn) detectionResultColumn;
            Codeword[] codewordArr = detectionResultRowIndicatorColumn.codewords;
            for (Codeword codeword : codewordArr) {
                if (codeword != null) {
                    codeword.setRowNumberAsRowIndicatorColumn();
                }
            }
            BarcodeMetadata barcodeMetadata = this.barcodeMetadata;
            detectionResultRowIndicatorColumn.removeIncorrectCodewords(codewordArr, barcodeMetadata);
            BoundingBox boundingBox = detectionResultRowIndicatorColumn.boundingBox;
            boolean z2 = detectionResultRowIndicatorColumn.isLeft;
            ResultPoint resultPoint = z2 ? boundingBox.topLeft : boundingBox.topRight;
            ResultPoint resultPoint2 = z2 ? boundingBox.bottomLeft : boundingBox.bottomRight;
            int iImageRowToCodewordIndex = detectionResultRowIndicatorColumn.imageRowToCodewordIndex((int) resultPoint.f3333y);
            int iImageRowToCodewordIndex2 = detectionResultRowIndicatorColumn.imageRowToCodewordIndex((int) resultPoint2.f3333y);
            int i2 = barcodeMetadata.rowCount;
            int i3 = -1;
            int iMax = 1;
            int i4 = 0;
            while (iImageRowToCodewordIndex < iImageRowToCodewordIndex2) {
                Codeword codeword2 = codewordArr[iImageRowToCodewordIndex];
                if (codeword2 != null) {
                    int i5 = codeword2.rowNumber;
                    int i6 = i5 - i3;
                    if (i6 == 0) {
                        i4++;
                    } else {
                        if (i6 == 1) {
                            iMax = Math.max(iMax, i4);
                            i3 = codeword2.rowNumber;
                        } else if (i6 < 0 || i5 >= barcodeMetadata.rowCount || i6 > iImageRowToCodewordIndex) {
                            codewordArr[iImageRowToCodewordIndex] = null;
                        } else {
                            if (iMax > 2) {
                                i6 *= iMax - 2;
                            }
                            boolean z3 = i6 >= iImageRowToCodewordIndex;
                            for (int i7 = 1; i7 <= i6 && !z3; i7++) {
                                z3 = codewordArr[iImageRowToCodewordIndex - i7] != null;
                            }
                            if (z3) {
                                codewordArr[iImageRowToCodewordIndex] = null;
                            } else {
                                i3 = codeword2.rowNumber;
                            }
                        }
                        i4 = 1;
                    }
                }
                iImageRowToCodewordIndex++;
            }
        }
    }

    public final DetectionResultColumn[] getDetectionResultColumns() {
        int i2;
        int i3;
        DetectionResultColumn detectionResultColumn;
        Codeword codeword;
        DetectionResultColumn[] detectionResultColumnArr = this.detectionResultColumns;
        int i4 = 0;
        adjustIndicatorColumnRowNumbers(detectionResultColumnArr[0]);
        int i5 = this.barcodeColumnCount;
        adjustIndicatorColumnRowNumbers(detectionResultColumnArr[i5 + 1]);
        int i6 = PDF417Common.MAX_CODEWORDS_IN_BARCODE;
        while (true) {
            DetectionResultColumn detectionResultColumn2 = detectionResultColumnArr[i4];
            if (detectionResultColumn2 != null && (detectionResultColumn = detectionResultColumnArr[i5 + 1]) != null) {
                Codeword[] codewordArr = detectionResultColumn2.codewords;
                Codeword[] codewordArr2 = detectionResultColumn.codewords;
                for (int i7 = i4; i7 < codewordArr.length; i7++) {
                    Codeword codeword2 = codewordArr[i7];
                    if (codeword2 != null && (codeword = codewordArr2[i7]) != null && codeword2.rowNumber == codeword.rowNumber) {
                        for (int i8 = 1; i8 <= i5; i8++) {
                            Codeword codeword3 = detectionResultColumnArr[i8].codewords[i7];
                            if (codeword3 != null) {
                                int i9 = codewordArr[i7].rowNumber;
                                codeword3.rowNumber = i9;
                                if (!codeword3.isValidRowNumber(i9)) {
                                    detectionResultColumnArr[i8].codewords[i7] = null;
                                }
                            }
                        }
                    }
                }
            }
            DetectionResultColumn detectionResultColumn3 = detectionResultColumnArr[i4];
            if (detectionResultColumn3 == null) {
                i2 = i4;
            } else {
                Codeword[] codewordArr3 = detectionResultColumn3.codewords;
                int i10 = i4;
                i2 = i10;
                while (i10 < codewordArr3.length) {
                    Codeword codeword4 = codewordArr3[i10];
                    if (codeword4 != null) {
                        int i11 = codeword4.rowNumber;
                        int iAdjustRowNumberIfValid = i4;
                        for (int i12 = 1; i12 < i5 + 1 && iAdjustRowNumberIfValid < 2; i12++) {
                            Codeword codeword5 = detectionResultColumnArr[i12].codewords[i10];
                            if (codeword5 != null) {
                                iAdjustRowNumberIfValid = adjustRowNumberIfValid(i11, iAdjustRowNumberIfValid, codeword5);
                                if (!codeword5.isValidRowNumber(codeword5.rowNumber)) {
                                    i2++;
                                }
                            }
                        }
                    }
                    i10++;
                }
            }
            int i13 = i5 + 1;
            DetectionResultColumn detectionResultColumn4 = detectionResultColumnArr[i13];
            if (detectionResultColumn4 == null) {
                i3 = i4;
            } else {
                Codeword[] codewordArr4 = detectionResultColumn4.codewords;
                int i14 = i4;
                i3 = i14;
                while (i14 < codewordArr4.length) {
                    Codeword codeword6 = codewordArr4[i14];
                    if (codeword6 != null) {
                        int i15 = codeword6.rowNumber;
                        int iAdjustRowNumberIfValid2 = i4;
                        for (int i16 = i13; i16 > 0 && iAdjustRowNumberIfValid2 < 2; i16--) {
                            Codeword codeword7 = detectionResultColumnArr[i16].codewords[i14];
                            if (codeword7 != null) {
                                iAdjustRowNumberIfValid2 = adjustRowNumberIfValid(i15, iAdjustRowNumberIfValid2, codeword7);
                                if (!codeword7.isValidRowNumber(codeword7.rowNumber)) {
                                    i3++;
                                }
                            }
                        }
                    }
                    i14++;
                }
            }
            int i17 = i2 + i3;
            if (i17 != 0) {
                int i18 = 1;
                while (i18 < i13) {
                    Codeword[] codewordArr5 = detectionResultColumnArr[i18].codewords;
                    int i19 = i4;
                    while (i19 < codewordArr5.length) {
                        Codeword codeword8 = codewordArr5[i19];
                        if (codeword8 != null && !codeword8.isValidRowNumber(codeword8.rowNumber)) {
                            Codeword codeword9 = codewordArr5[i19];
                            Codeword[] codewordArr6 = detectionResultColumnArr[i18 - 1].codewords;
                            DetectionResultColumn detectionResultColumn5 = detectionResultColumnArr[i18 + 1];
                            Codeword[] codewordArr7 = detectionResultColumn5 != null ? detectionResultColumn5.codewords : codewordArr6;
                            Codeword[] codewordArr8 = new Codeword[14];
                            codewordArr8[2] = codewordArr6[i19];
                            codewordArr8[3] = codewordArr7[i19];
                            if (i19 > 0) {
                                int i20 = i19 - 1;
                                codewordArr8[i4] = codewordArr5[i20];
                                codewordArr8[4] = codewordArr6[i20];
                                codewordArr8[5] = codewordArr7[i20];
                            }
                            if (i19 > 1) {
                                int i21 = i19 - 2;
                                codewordArr8[8] = codewordArr5[i21];
                                codewordArr8[10] = codewordArr6[i21];
                                codewordArr8[11] = codewordArr7[i21];
                            }
                            if (i19 < codewordArr5.length - 1) {
                                int i22 = i19 + 1;
                                codewordArr8[1] = codewordArr5[i22];
                                codewordArr8[6] = codewordArr6[i22];
                                codewordArr8[7] = codewordArr7[i22];
                            }
                            if (i19 < codewordArr5.length - 2) {
                                int i23 = i19 + 2;
                                codewordArr8[9] = codewordArr5[i23];
                                codewordArr8[12] = codewordArr6[i23];
                                codewordArr8[13] = codewordArr7[i23];
                            }
                            for (int i24 = 0; i24 < 14 && !adjustRowNumber(codeword9, codewordArr8[i24]); i24++) {
                            }
                        }
                        i19++;
                        i4 = 0;
                    }
                    i18++;
                    i4 = 0;
                }
                i4 = i17;
            }
            if (i4 <= 0 || i4 >= i6) {
                break;
            }
            i6 = i4;
            i4 = 0;
        }
        return detectionResultColumnArr;
    }

    public final String toString() {
        DetectionResultColumn[] detectionResultColumnArr = this.detectionResultColumns;
        DetectionResultColumn detectionResultColumn = detectionResultColumnArr[0];
        int i2 = this.barcodeColumnCount;
        if (detectionResultColumn == null) {
            detectionResultColumn = detectionResultColumnArr[i2 + 1];
        }
        Formatter formatter = new Formatter();
        for (int i3 = 0; i3 < detectionResultColumn.codewords.length; i3++) {
            formatter.format("CW %3d:", Integer.valueOf(i3));
            for (int i4 = 0; i4 < i2 + 2; i4++) {
                DetectionResultColumn detectionResultColumn2 = detectionResultColumnArr[i4];
                if (detectionResultColumn2 == null) {
                    formatter.format("    |   ", new Object[0]);
                } else {
                    Codeword codeword = detectionResultColumn2.codewords[i3];
                    if (codeword == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        formatter.format(" %3d|%3d", Integer.valueOf(codeword.rowNumber), Integer.valueOf(codeword.value));
                    }
                }
            }
            formatter.format("%n", new Object[0]);
        }
        String string = formatter.toString();
        formatter.close();
        return string;
    }
}
