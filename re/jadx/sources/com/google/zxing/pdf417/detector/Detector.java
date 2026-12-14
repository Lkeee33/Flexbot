package com.google.zxing.pdf417.detector;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.BitMatrix;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes15.dex */
public final class Detector {
    private static final int BARCODE_MIN_HEIGHT = 10;
    private static final float MAX_AVG_VARIANCE = 0.42f;
    private static final float MAX_INDIVIDUAL_VARIANCE = 0.8f;
    private static final int MAX_PATTERN_DRIFT = 5;
    private static final int MAX_PIXEL_DRIFT = 3;
    private static final int ROW_STEP = 5;
    private static final int SKIPPED_ROW_COUNT_MAX = 25;
    private static final int[] INDEXES_START_PATTERN = {0, 4, 1, 5};
    private static final int[] INDEXES_STOP_PATTERN = {6, 2, 7, 3};
    private static final int[] START_PATTERN = {8, 1, 1, 1, 1, 1, 1, 3};
    private static final int[] STOP_PATTERN = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    private Detector() {
    }

    private static void copyToResult(ResultPoint[] resultPointArr, ResultPoint[] resultPointArr2, int[] iArr) {
        for (int i2 = 0; i2 < iArr.length; i2++) {
            resultPointArr[iArr[i2]] = resultPointArr2[i2];
        }
    }

    public static PDF417DetectorResult detect(BinaryBitmap binaryBitmap, Map<DecodeHintType, ?> map, boolean z2) throws NotFoundException {
        BitMatrix blackMatrix = binaryBitmap.getBlackMatrix();
        List<ResultPoint[]> listDetect = detect(z2, blackMatrix);
        if (listDetect.isEmpty()) {
            int i2 = blackMatrix.width;
            int i3 = blackMatrix.height;
            BitMatrix bitMatrix = new BitMatrix(i2, i3, blackMatrix.rowSize, (int[]) blackMatrix.bits.clone());
            BitArray bitArray = new BitArray(i2);
            BitArray bitArray2 = new BitArray(i2);
            for (int i4 = 0; i4 < (i3 + 1) / 2; i4++) {
                bitArray = bitMatrix.getRow(i4, bitArray);
                int i5 = (i3 - 1) - i4;
                bitArray2 = bitMatrix.getRow(i5, bitArray2);
                bitArray.reverse();
                bitArray2.reverse();
                int[] iArr = bitArray2.bits;
                int i6 = bitMatrix.rowSize;
                int[] iArr2 = bitMatrix.bits;
                System.arraycopy(iArr, 0, iArr2, i4 * i6, i6);
                System.arraycopy(bitArray.bits, 0, iArr2, i5 * i6, i6);
            }
            listDetect = detect(z2, bitMatrix);
            blackMatrix = bitMatrix;
        }
        return new PDF417DetectorResult(blackMatrix, listDetect);
    }

    private static List<ResultPoint[]> detect(boolean z2, BitMatrix bitMatrix) {
        float f2;
        ArrayList<ResultPoint[]> arrayList = new ArrayList();
        int iMax = 0;
        int i2 = 0;
        loop0: while (true) {
            int i3 = i2;
            while (iMax < bitMatrix.height) {
                ResultPoint[] resultPointArrFindVertices = findVertices(bitMatrix, iMax, i2);
                if (resultPointArrFindVertices[0] == null && resultPointArrFindVertices[3] == null) {
                    if (i3 == 0) {
                        break;
                    }
                    for (ResultPoint[] resultPointArr : arrayList) {
                        ResultPoint resultPoint = resultPointArr[1];
                        if (resultPoint != null) {
                            iMax = (int) Math.max(iMax, resultPoint.f3333y);
                        }
                        ResultPoint resultPoint2 = resultPointArr[3];
                        if (resultPoint2 != null) {
                            iMax = Math.max(iMax, (int) resultPoint2.f3333y);
                        }
                    }
                    iMax += 5;
                    i2 = 0;
                } else {
                    arrayList.add(resultPointArrFindVertices);
                    if (!z2) {
                        break loop0;
                    }
                    ResultPoint resultPoint3 = resultPointArrFindVertices[2];
                    if (resultPoint3 != null) {
                        i2 = (int) resultPoint3.f3332x;
                        f2 = resultPoint3.f3333y;
                    } else {
                        ResultPoint resultPoint4 = resultPointArrFindVertices[4];
                        i2 = (int) resultPoint4.f3332x;
                        f2 = resultPoint4.f3333y;
                    }
                    iMax = (int) f2;
                    i3 = 1;
                }
            }
            break loop0;
        }
        return arrayList;
    }

    private static int[] findGuardPattern(BitMatrix bitMatrix, int i2, int i3, int i4, boolean z2, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int length = iArr.length;
        int i5 = 0;
        while (bitMatrix.get(i2, i3) && i2 > 0) {
            int i6 = i5 + 1;
            if (i5 >= 3) {
                break;
            }
            i2--;
            i5 = i6;
        }
        boolean z3 = z2;
        int i7 = 0;
        int i8 = i2;
        while (i2 < i4) {
            if (bitMatrix.get(i2, i3) ^ z3) {
                iArr2[i7] = iArr2[i7] + 1;
            } else {
                int i9 = length - 1;
                if (i7 != i9) {
                    i7++;
                } else {
                    if (patternMatchVariance(iArr2, iArr, 0.8f) < 0.42f) {
                        return new int[]{i8, i2};
                    }
                    i8 += iArr2[0] + iArr2[1];
                    int i10 = length - 2;
                    System.arraycopy(iArr2, 2, iArr2, 0, i10);
                    iArr2[i10] = 0;
                    iArr2[i9] = 0;
                    i7--;
                }
                iArr2[i7] = 1;
                z3 = !z3;
            }
            i2++;
        }
        if (i7 != length - 1 || patternMatchVariance(iArr2, iArr, 0.8f) >= 0.42f) {
            return null;
        }
        return new int[]{i8, i2 - 1};
    }

    private static ResultPoint[] findRowsWithPattern(BitMatrix bitMatrix, int i2, int i3, int i4, int i5, int[] iArr) {
        int i6;
        int i7;
        boolean z2;
        int[] iArr2;
        ResultPoint[] resultPointArr = new ResultPoint[4];
        int[] iArr3 = iArr;
        int[] iArr4 = new int[iArr3.length];
        int i8 = i4;
        while (true) {
            if (i8 >= i2) {
                i7 = i8;
                z2 = false;
                break;
            }
            int[] iArrFindGuardPattern = findGuardPattern(bitMatrix, i5, i8, i3, false, iArr3, iArr4);
            if (iArrFindGuardPattern != null) {
                do {
                    i7 = i8;
                    iArr2 = iArrFindGuardPattern;
                    if (i7 <= 0) {
                        break;
                    }
                    i8 = i7 - 1;
                    iArrFindGuardPattern = findGuardPattern(bitMatrix, i5, i8, i3, false, iArr, iArr4);
                } while (iArrFindGuardPattern != null);
                float f2 = i7;
                resultPointArr[0] = new ResultPoint(iArr2[0], f2);
                resultPointArr[1] = new ResultPoint(iArr2[1], f2);
                z2 = true;
                break;
            }
            i8 += 5;
            iArr3 = iArr;
        }
        int i9 = i7 + 1;
        if (z2) {
            int[] iArr5 = {(int) resultPointArr[0].f3332x, (int) resultPointArr[1].f3332x};
            int i10 = i9;
            int i11 = 0;
            while (i10 < i2) {
                int[] iArrFindGuardPattern2 = findGuardPattern(bitMatrix, iArr5[0], i10, i3, false, iArr, iArr4);
                if (iArrFindGuardPattern2 != null && Math.abs(iArr5[0] - iArrFindGuardPattern2[0]) < 5 && Math.abs(iArr5[1] - iArrFindGuardPattern2[1]) < 5) {
                    iArr5 = iArrFindGuardPattern2;
                    i11 = 0;
                } else {
                    if (i11 > 25) {
                        break;
                    }
                    i11++;
                }
                i10++;
            }
            i9 = i10 - (i11 + 1);
            float f3 = i9;
            resultPointArr[2] = new ResultPoint(iArr5[0], f3);
            resultPointArr[3] = new ResultPoint(iArr5[1], f3);
        }
        if (i9 - i7 < 10) {
            for (i6 = 0; i6 < 4; i6++) {
                resultPointArr[i6] = null;
            }
        }
        return resultPointArr;
    }

    private static ResultPoint[] findVertices(BitMatrix bitMatrix, int i2, int i3) {
        int i4 = bitMatrix.height;
        int i5 = bitMatrix.width;
        ResultPoint[] resultPointArr = new ResultPoint[8];
        int i6 = i2;
        int i7 = i3;
        copyToResult(resultPointArr, findRowsWithPattern(bitMatrix, i4, i5, i6, i7, START_PATTERN), INDEXES_START_PATTERN);
        ResultPoint resultPoint = resultPointArr[4];
        if (resultPoint != null) {
            int i8 = (int) resultPoint.f3332x;
            i6 = (int) resultPoint.f3333y;
            i7 = i8;
        }
        copyToResult(resultPointArr, findRowsWithPattern(bitMatrix, i4, i5, i6, i7, STOP_PATTERN), INDEXES_STOP_PATTERN);
        return resultPointArr;
    }

    private static float patternMatchVariance(int[] iArr, int[] iArr2, float f2) {
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            i2 += iArr[i4];
            i3 += iArr2[i4];
        }
        if (i2 < i3) {
            return Float.POSITIVE_INFINITY;
        }
        float f3 = i2;
        float f4 = f3 / i3;
        float f5 = f2 * f4;
        float f6 = 0.0f;
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = iArr[i5];
            float f7 = iArr2[i5] * f4;
            float f8 = i6;
            float f9 = f8 > f7 ? f8 - f7 : f7 - f8;
            if (f9 > f5) {
                return Float.POSITIVE_INFINITY;
            }
            f6 += f9;
        }
        return f6 / f3;
    }
}
