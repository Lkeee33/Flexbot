package com.google.zxing.common;

import com.google.zxing.NotFoundException;

/* JADX INFO: loaded from: classes15.dex */
public final class DefaultGridSampler extends GridSampler {
    @Override // com.google.zxing.common.GridSampler
    public final BitMatrix sampleGrid(BitMatrix bitMatrix, int i2, int i3, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) throws NotFoundException {
        return sampleGrid(bitMatrix, i2, i3, PerspectiveTransform.quadrilateralToQuadrilateral(f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17));
    }

    @Override // com.google.zxing.common.GridSampler
    public final BitMatrix sampleGrid(BitMatrix bitMatrix, int i2, int i3, PerspectiveTransform perspectiveTransform) throws NotFoundException {
        int i4 = i3;
        if (i2 <= 0 || i4 <= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        BitMatrix bitMatrix2 = new BitMatrix(i2, i4);
        int i5 = i2 * 2;
        float[] fArr = new float[i5];
        int i6 = 0;
        while (i6 < i4) {
            float f2 = i6 + 0.5f;
            for (int i7 = 0; i7 < i5; i7 += 2) {
                fArr[i7] = (i7 / 2) + 0.5f;
                fArr[i7 + 1] = f2;
            }
            perspectiveTransform.getClass();
            float f3 = perspectiveTransform.a11;
            float f4 = perspectiveTransform.a12;
            float f5 = perspectiveTransform.a13;
            float f6 = perspectiveTransform.a21;
            float f7 = perspectiveTransform.a22;
            float f8 = perspectiveTransform.a23;
            float f9 = perspectiveTransform.a31;
            float f10 = perspectiveTransform.a32;
            float f11 = perspectiveTransform.a33;
            for (int i8 = 0; i8 < i5; i8 += 2) {
                float f12 = fArr[i8];
                int i9 = i8 + 1;
                float f13 = fArr[i9];
                float f14 = (f8 * f13) + (f5 * f12) + f11;
                fArr[i8] = (((f6 * f13) + (f3 * f12)) + f9) / f14;
                fArr[i9] = (((f13 * f7) + (f12 * f4)) + f10) / f14;
            }
            GridSampler.checkAndNudgePoints(bitMatrix, fArr);
            for (int i10 = 0; i10 < i5; i10 += 2) {
                try {
                    if (bitMatrix.get((int) fArr[i10], (int) fArr[i10 + 1])) {
                        bitMatrix2.set(i10 / 2, i6);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw NotFoundException.getNotFoundInstance();
                }
            }
            i6++;
            i4 = i3;
        }
        return bitMatrix2;
    }
}
