package com.google.zxing.qrcode.detector;

import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitMatrix;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes15.dex */
public final class AlignmentPatternFinder {
    public final int height;
    public final BitMatrix image;
    public final float moduleSize;
    public final ResultPointCallback resultPointCallback;
    public final int startX;
    public final int startY;
    public final int width;
    public final ArrayList possibleCenters = new ArrayList(5);
    public final int[] crossCheckStateCount = new int[3];

    public AlignmentPatternFinder(BitMatrix bitMatrix, int i2, int i3, int i4, int i5, float f2, ResultPointCallback resultPointCallback) {
        this.image = bitMatrix;
        this.startX = i2;
        this.startY = i3;
        this.width = i4;
        this.height = i5;
        this.moduleSize = f2;
        this.resultPointCallback = resultPointCallback;
    }

    private static float centerFromEnd(int[] iArr, int i2) {
        return (i2 - iArr[2]) - (iArr[1] / 2.0f);
    }

    public final boolean foundPatternCross(int[] iArr) {
        float f2 = this.moduleSize;
        float f3 = f2 / 2.0f;
        for (int i2 = 0; i2 < 3; i2++) {
            if (Math.abs(f2 - iArr[i2]) >= f3) {
                return false;
            }
        }
        return true;
    }

    public final AlignmentPattern handlePossibleCenter(int[] iArr, int i2, int i3) {
        int i4 = iArr[0] + iArr[1] + iArr[2];
        float fCenterFromEnd = centerFromEnd(iArr, i3);
        int i5 = (int) fCenterFromEnd;
        int i6 = iArr[1] * 2;
        BitMatrix bitMatrix = this.image;
        int i7 = bitMatrix.height;
        int[] iArr2 = this.crossCheckStateCount;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        int i8 = i2;
        while (i8 >= 0 && bitMatrix.get(i5, i8)) {
            int i9 = iArr2[1];
            if (i9 > i6) {
                break;
            }
            iArr2[1] = i9 + 1;
            i8--;
        }
        float fCenterFromEnd2 = Float.NaN;
        if (i8 >= 0 && iArr2[1] <= i6) {
            while (i8 >= 0 && !bitMatrix.get(i5, i8)) {
                int i10 = iArr2[0];
                if (i10 > i6) {
                    break;
                }
                iArr2[0] = i10 + 1;
                i8--;
            }
            if (iArr2[0] <= i6) {
                int i11 = i2 + 1;
                while (i11 < i7 && bitMatrix.get(i5, i11)) {
                    int i12 = iArr2[1];
                    if (i12 > i6) {
                        break;
                    }
                    iArr2[1] = i12 + 1;
                    i11++;
                }
                if (i11 != i7 && iArr2[1] <= i6) {
                    while (i11 < i7 && !bitMatrix.get(i5, i11)) {
                        int i13 = iArr2[2];
                        if (i13 > i6) {
                            break;
                        }
                        iArr2[2] = i13 + 1;
                        i11++;
                    }
                    int i14 = iArr2[2];
                    if (i14 <= i6 && Math.abs(((iArr2[0] + iArr2[1]) + i14) - i4) * 5 < i4 * 2 && foundPatternCross(iArr2)) {
                        fCenterFromEnd2 = centerFromEnd(iArr2, i11);
                    }
                }
            }
        }
        if (Float.isNaN(fCenterFromEnd2)) {
            return null;
        }
        float f2 = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        ArrayList<AlignmentPattern> arrayList = this.possibleCenters;
        for (AlignmentPattern alignmentPattern : arrayList) {
            float f3 = alignmentPattern.estimatedModuleSize;
            float f4 = alignmentPattern.f3332x;
            float f5 = alignmentPattern.f3333y;
            if (Math.abs(fCenterFromEnd2 - f5) <= f2 && Math.abs(fCenterFromEnd - f4) <= f2) {
                float fAbs = Math.abs(f2 - f3);
                if (fAbs <= 1.0f || fAbs <= f3) {
                    return new AlignmentPattern((f4 + fCenterFromEnd) / 2.0f, (f5 + fCenterFromEnd2) / 2.0f, (alignmentPattern.estimatedModuleSize + f2) / 2.0f);
                }
            }
        }
        AlignmentPattern alignmentPattern2 = new AlignmentPattern(fCenterFromEnd, fCenterFromEnd2, f2);
        arrayList.add(alignmentPattern2);
        ResultPointCallback resultPointCallback = this.resultPointCallback;
        if (resultPointCallback == null) {
            return null;
        }
        resultPointCallback.foundPossibleResultPoint(alignmentPattern2);
        return null;
    }
}
