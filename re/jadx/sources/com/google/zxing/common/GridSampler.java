package com.google.zxing.common;

import com.google.zxing.NotFoundException;

/* JADX INFO: loaded from: classes15.dex */
public abstract class GridSampler {
    private static GridSampler gridSampler = new DefaultGridSampler();

    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x0034 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0036  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:55:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0079 A[SYNTHETIC] */
    public static void checkAndNudgePoints(BitMatrix bitMatrix, float[] fArr) throws NotFoundException {
        int i2 = bitMatrix.width;
        int i3 = bitMatrix.height;
        boolean z2 = true;
        for (int i4 = 0; i4 < fArr.length && z2; i4 += 2) {
            int i5 = (int) fArr[i4];
            int i6 = i4 + 1;
            int i7 = (int) fArr[i6];
            if (i5 < -1 || i5 > i2 || i7 < -1 || i7 > i3) {
                throw NotFoundException.getNotFoundInstance();
            }
            if (i5 == -1) {
                fArr[i4] = 0.0f;
            } else {
                if (i5 == i2) {
                    fArr[i4] = i2 - 1;
                } else {
                    z2 = false;
                }
                if (i7 == -1) {
                    fArr[i6] = 0.0f;
                } else {
                    if (i7 == i3) {
                        fArr[i6] = i3 - 1;
                    }
                }
                z2 = true;
            }
            z2 = true;
            if (i7 == -1) {
                fArr[i6] = 0.0f;
            } else {
                if (i7 == i3) {
                    fArr[i6] = i3 - 1;
                }
            }
            z2 = true;
        }
        boolean z3 = true;
        for (int length = fArr.length - 2; length >= 0 && z3; length -= 2) {
            int i8 = (int) fArr[length];
            int i9 = length + 1;
            int i10 = (int) fArr[i9];
            if (i8 < -1 || i8 > i2 || i10 < -1 || i10 > i3) {
                throw NotFoundException.getNotFoundInstance();
            }
            if (i8 == -1) {
                fArr[length] = 0.0f;
            } else {
                if (i8 == i2) {
                    fArr[length] = i2 - 1;
                } else {
                    z3 = false;
                }
                if (i10 == -1) {
                    fArr[i9] = 0.0f;
                } else {
                    if (i10 == i3) {
                        fArr[i9] = i3 - 1;
                    }
                }
                z3 = true;
            }
            z3 = true;
            if (i10 == -1) {
                fArr[i9] = 0.0f;
            } else {
                if (i10 == i3) {
                    fArr[i9] = i3 - 1;
                }
            }
            z3 = true;
        }
    }

    public static GridSampler getInstance() {
        return gridSampler;
    }

    public static void setGridSampler(GridSampler gridSampler2) {
        gridSampler = gridSampler2;
    }

    public abstract BitMatrix sampleGrid(BitMatrix bitMatrix, int i2, int i3, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) throws NotFoundException;

    public abstract BitMatrix sampleGrid(BitMatrix bitMatrix, int i2, int i3, PerspectiveTransform perspectiveTransform) throws NotFoundException;
}
