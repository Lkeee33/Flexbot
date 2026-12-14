package com.google.zxing.common.reedsolomon;

/* JADX INFO: loaded from: classes15.dex */
public final class ReedSolomonDecoder {
    public final GenericGF field;

    public ReedSolomonDecoder(GenericGF genericGF) {
        this.field = genericGF;
    }

    public final void decode(int[] iArr, int i2) throws ReedSolomonException {
        int[] iArr2;
        GenericGF genericGF;
        int[] iArr3;
        int i3;
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        int length = iArr.length;
        if (length <= 1 || iArr[0] != 0) {
            iArr2 = iArr;
        } else {
            int i4 = 1;
            while (i4 < length && iArr[i4] == 0) {
                i4++;
            }
            if (i4 == length) {
                iArr2 = new int[]{0};
            } else {
                int i5 = length - i4;
                int[] iArr4 = new int[i5];
                System.arraycopy(iArr, i4, iArr4, 0, i5);
                iArr2 = iArr4;
            }
        }
        int[] iArr5 = new int[i2];
        int i6 = 0;
        boolean z2 = true;
        while (true) {
            genericGF = this.field;
            if (i6 >= i2) {
                break;
            }
            int i7 = genericGF.expTable[genericGF.generatorBase + i6];
            if (i7 == 0) {
                i3 = iArr2[iArr2.length - 1];
            } else {
                int length2 = iArr2.length;
                if (i7 == 1) {
                    int iAddOrSubtract = 0;
                    for (int i8 : iArr2) {
                        iAddOrSubtract = GenericGF.addOrSubtract(iAddOrSubtract, i8);
                    }
                    i3 = iAddOrSubtract;
                } else {
                    int iAddOrSubtract2 = iArr2[0];
                    for (int i9 = 1; i9 < length2; i9++) {
                        iAddOrSubtract2 = GenericGF.addOrSubtract(genericGF.multiply(i7, iAddOrSubtract2), iArr2[i9]);
                    }
                    i3 = iAddOrSubtract2;
                }
            }
            iArr5[(i2 - 1) - i6] = i3;
            if (i3 != 0) {
                z2 = false;
            }
            i6++;
        }
        if (z2) {
            return;
        }
        GenericGFPoly genericGFPoly = new GenericGFPoly(genericGF, iArr5);
        GenericGFPoly genericGFPolyBuildMonomial = genericGF.buildMonomial(i2, 1);
        GenericGFPoly genericGFPoly2 = genericGF.zero;
        if (genericGFPolyBuildMonomial.getDegree() >= genericGFPoly.getDegree()) {
            genericGFPolyBuildMonomial = genericGFPoly;
            genericGFPoly = genericGFPolyBuildMonomial;
        }
        GenericGFPoly genericGFPoly3 = genericGF.one;
        GenericGFPoly genericGFPoly4 = genericGFPolyBuildMonomial;
        GenericGFPoly genericGFPolyAddOrSubtract = genericGFPoly;
        GenericGFPoly genericGFPoly5 = genericGFPoly4;
        GenericGFPoly genericGFPoly6 = genericGFPoly2;
        while (genericGFPoly5.getDegree() >= i2 / 2) {
            if (genericGFPoly5.isZero()) {
                throw new ReedSolomonException("r_{i-1} was zero");
            }
            int iInverse = genericGF.inverse(genericGFPoly5.getCoefficient(genericGFPoly5.getDegree()));
            GenericGFPoly genericGFPolyAddOrSubtract2 = genericGFPoly2;
            while (genericGFPolyAddOrSubtract.getDegree() >= genericGFPoly5.getDegree() && !genericGFPolyAddOrSubtract.isZero()) {
                int degree = genericGFPolyAddOrSubtract.getDegree() - genericGFPoly5.getDegree();
                int iMultiply = genericGF.multiply(genericGFPolyAddOrSubtract.getCoefficient(genericGFPolyAddOrSubtract.getDegree()), iInverse);
                genericGFPolyAddOrSubtract2 = genericGFPolyAddOrSubtract2.addOrSubtract(genericGF.buildMonomial(degree, iMultiply));
                genericGFPolyAddOrSubtract = genericGFPolyAddOrSubtract.addOrSubtract(genericGFPoly5.multiplyByMonomial(degree, iMultiply));
            }
            GenericGFPoly genericGFPolyAddOrSubtract3 = genericGFPolyAddOrSubtract2.multiply(genericGFPoly3).addOrSubtract(genericGFPoly6);
            if (genericGFPolyAddOrSubtract.getDegree() >= genericGFPoly5.getDegree()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
            }
            GenericGFPoly genericGFPoly7 = genericGFPolyAddOrSubtract;
            genericGFPolyAddOrSubtract = genericGFPoly5;
            genericGFPoly5 = genericGFPoly7;
            genericGFPoly6 = genericGFPoly3;
            genericGFPoly3 = genericGFPolyAddOrSubtract3;
        }
        int coefficient = genericGFPoly3.getCoefficient(0);
        if (coefficient == 0) {
            throw new ReedSolomonException("sigmaTilde(0) was zero");
        }
        int iInverse2 = genericGF.inverse(coefficient);
        GenericGFPoly[] genericGFPolyArr = {genericGFPoly3.multiply(iInverse2), genericGFPoly5.multiply(iInverse2)};
        GenericGFPoly genericGFPoly8 = genericGFPolyArr[0];
        GenericGFPoly genericGFPoly9 = genericGFPolyArr[1];
        int degree2 = genericGFPoly8.getDegree();
        if (degree2 == 1) {
            iArr3 = new int[]{genericGFPoly8.getCoefficient(1)};
        } else {
            int[] iArr6 = new int[degree2];
            int i10 = 0;
            for (int i11 = 1; i11 < genericGF.size && i10 < degree2; i11++) {
                if (genericGFPoly8.evaluateAt(i11) == 0) {
                    iArr6[i10] = genericGF.inverse(i11);
                    i10++;
                }
            }
            if (i10 != degree2) {
                throw new ReedSolomonException("Error locator degree does not match number of roots");
            }
            iArr3 = iArr6;
        }
        int length3 = iArr3.length;
        int[] iArr7 = new int[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            int iInverse3 = genericGF.inverse(iArr3[i12]);
            int iMultiply2 = 1;
            for (int i13 = 0; i13 < length3; i13++) {
                if (i12 != i13) {
                    int iMultiply3 = genericGF.multiply(iArr3[i13], iInverse3);
                    iMultiply2 = genericGF.multiply(iMultiply2, (iMultiply3 & 1) == 0 ? iMultiply3 | 1 : iMultiply3 & (-2));
                }
            }
            int iMultiply4 = genericGF.multiply(genericGFPoly9.evaluateAt(iInverse3), genericGF.inverse(iMultiply2));
            iArr7[i12] = iMultiply4;
            if (genericGF.generatorBase != 0) {
                iArr7[i12] = genericGF.multiply(iMultiply4, iInverse3);
            }
        }
        for (int i14 = 0; i14 < iArr3.length; i14++) {
            int length4 = iArr.length - 1;
            int i15 = iArr3[i14];
            if (i15 == 0) {
                throw new IllegalArgumentException();
            }
            int i16 = length4 - genericGF.logTable[i15];
            if (i16 < 0) {
                throw new ReedSolomonException("Bad error location");
            }
            iArr[i16] = GenericGF.addOrSubtract(iArr[i16], iArr7[i14]);
        }
    }
}
