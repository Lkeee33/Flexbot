package com.google.zxing.common.reedsolomon;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda3;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes15.dex */
public final class ReedSolomonEncoder {
    public final ArrayList cachedGenerators;
    public final GenericGF field;

    public ReedSolomonEncoder(GenericGF genericGF) {
        this.field = genericGF;
        ArrayList arrayList = new ArrayList();
        this.cachedGenerators = arrayList;
        arrayList.add(new GenericGFPoly(genericGF, new int[]{1}));
    }

    public final void encode(int[] iArr, int i2) {
        if (i2 == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i2;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        ArrayList arrayList = this.cachedGenerators;
        int size = arrayList.size();
        GenericGF genericGF = this.field;
        if (i2 >= size) {
            GenericGFPoly genericGFPolyMultiply = (GenericGFPoly) Transition$$ExternalSyntheticLambda3.m(1, arrayList);
            for (int size2 = arrayList.size(); size2 <= i2; size2++) {
                genericGFPolyMultiply = genericGFPolyMultiply.multiply(new GenericGFPoly(genericGF, new int[]{1, genericGF.expTable[(size2 - 1) + genericGF.generatorBase]}));
                arrayList.add(genericGFPolyMultiply);
            }
        }
        GenericGFPoly genericGFPoly = (GenericGFPoly) arrayList.get(i2);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        if (length == 0) {
            throw new IllegalArgumentException();
        }
        if (length > 1 && iArr2[0] == 0) {
            int i3 = 1;
            while (i3 < length && iArr2[i3] == 0) {
                i3++;
            }
            if (i3 == length) {
                iArr2 = new int[]{0};
            } else {
                int i4 = length - i3;
                int[] iArr3 = new int[i4];
                System.arraycopy(iArr2, i3, iArr3, 0, i4);
                iArr2 = iArr3;
            }
        }
        if (i2 < 0) {
            throw new IllegalArgumentException();
        }
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2 + i2];
        for (int i5 = 0; i5 < length2; i5++) {
            iArr4[i5] = genericGF.multiply(iArr2[i5], 1);
        }
        GenericGFPoly genericGFPoly2 = new GenericGFPoly(genericGF, iArr4);
        if (!genericGF.equals(genericGFPoly.field)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (genericGFPoly.isZero()) {
            throw new IllegalArgumentException("Divide by 0");
        }
        GenericGFPoly genericGFPolyAddOrSubtract = genericGF.zero;
        int iInverse = genericGF.inverse(genericGFPoly.getCoefficient(genericGFPoly.getDegree()));
        while (genericGFPoly2.getDegree() >= genericGFPoly.getDegree() && !genericGFPoly2.isZero()) {
            int degree = genericGFPoly2.getDegree() - genericGFPoly.getDegree();
            int iMultiply = genericGF.multiply(genericGFPoly2.getCoefficient(genericGFPoly2.getDegree()), iInverse);
            GenericGFPoly genericGFPolyMultiplyByMonomial = genericGFPoly.multiplyByMonomial(degree, iMultiply);
            genericGFPolyAddOrSubtract = genericGFPolyAddOrSubtract.addOrSubtract(genericGF.buildMonomial(degree, iMultiply));
            genericGFPoly2 = genericGFPoly2.addOrSubtract(genericGFPolyMultiplyByMonomial);
        }
        int[] iArr5 = new GenericGFPoly[]{genericGFPolyAddOrSubtract, genericGFPoly2}[1].coefficients;
        int length3 = i2 - iArr5.length;
        for (int i6 = 0; i6 < length3; i6++) {
            iArr[length + i6] = 0;
        }
        System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
    }
}
