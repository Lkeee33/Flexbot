package org.bouncycastle.pqc.crypto.mldsa;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes21.dex */
class PolyVecK {
    private final Poly[] vec;

    public PolyVecK(MLDSAEngine mLDSAEngine) {
        int dilithiumK = mLDSAEngine.getDilithiumK();
        this.vec = new Poly[dilithiumK];
        for (int i2 = 0; i2 < dilithiumK; i2++) {
            this.vec[i2] = new Poly(mLDSAEngine);
        }
    }

    public void addPolyVecK(PolyVecK polyVecK) {
        for (int i2 = 0; i2 < this.vec.length; i2++) {
            getVectorIndex(i2).addPoly(polyVecK.getVectorIndex(i2));
        }
    }

    public boolean checkNorm(int i2) {
        for (int i3 = 0; i3 < this.vec.length; i3++) {
            if (getVectorIndex(i3).checkNorm(i2)) {
                return true;
            }
        }
        return false;
    }

    public void conditionalAddQ() {
        for (int i2 = 0; i2 < this.vec.length; i2++) {
            getVectorIndex(i2).conditionalAddQ();
        }
    }

    public void decompose(PolyVecK polyVecK) {
        for (int i2 = 0; i2 < this.vec.length; i2++) {
            getVectorIndex(i2).decompose(polyVecK.getVectorIndex(i2));
        }
    }

    public Poly getVectorIndex(int i2) {
        return this.vec[i2];
    }

    public void invNttToMont() {
        for (int i2 = 0; i2 < this.vec.length; i2++) {
            getVectorIndex(i2).invNttToMont();
        }
    }

    public int makeHint(PolyVecK polyVecK, PolyVecK polyVecK2) {
        int iPolyMakeHint = 0;
        for (int i2 = 0; i2 < this.vec.length; i2++) {
            iPolyMakeHint += getVectorIndex(i2).polyMakeHint(polyVecK.getVectorIndex(i2), polyVecK2.getVectorIndex(i2));
        }
        return iPolyMakeHint;
    }

    public void packW1(MLDSAEngine mLDSAEngine, byte[] bArr, int i2) {
        for (int i3 = 0; i3 < this.vec.length; i3++) {
            getVectorIndex(i3).packW1(bArr, (mLDSAEngine.getDilithiumPolyW1PackedBytes() * i3) + i2);
        }
    }

    public void pointwisePolyMontgomery(Poly poly, PolyVecK polyVecK) {
        for (int i2 = 0; i2 < this.vec.length; i2++) {
            getVectorIndex(i2).pointwiseMontgomery(poly, polyVecK.getVectorIndex(i2));
        }
    }

    public void polyVecNtt() {
        int i2 = 0;
        while (true) {
            Poly[] polyArr = this.vec;
            if (i2 >= polyArr.length) {
                return;
            }
            polyArr[i2].polyNtt();
            i2++;
        }
    }

    public void power2Round(PolyVecK polyVecK) {
        for (int i2 = 0; i2 < this.vec.length; i2++) {
            getVectorIndex(i2).power2Round(polyVecK.getVectorIndex(i2));
        }
    }

    public void reduce() {
        for (int i2 = 0; i2 < this.vec.length; i2++) {
            getVectorIndex(i2).reduce();
        }
    }

    public void setVectorIndex(int i2, Poly poly) {
        this.vec[i2] = poly;
    }

    public void shiftLeft() {
        for (int i2 = 0; i2 < this.vec.length; i2++) {
            getVectorIndex(i2).shiftLeft();
        }
    }

    public void subtract(PolyVecK polyVecK) {
        for (int i2 = 0; i2 < this.vec.length; i2++) {
            getVectorIndex(i2).subtract(polyVecK.getVectorIndex(i2));
        }
    }

    public String toString() {
        String strM = "[";
        for (int i2 = 0; i2 < this.vec.length; i2++) {
            strM = strM + i2 + " " + getVectorIndex(i2).toString();
            if (i2 != this.vec.length - 1) {
                strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, ",\n");
            }
        }
        return JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, "]");
    }

    public String toString(String str) {
        StringBuilder sbM = C0742g$$ExternalSyntheticOutline0.m(str, ": ");
        sbM.append(toString());
        return sbM.toString();
    }

    public void uniformEta(byte[] bArr, short s2) {
        int i2 = 0;
        while (true) {
            Poly[] polyArr = this.vec;
            if (i2 >= polyArr.length) {
                return;
            }
            polyArr[i2].uniformEta(bArr, s2);
            i2++;
            s2 = (short) (s2 + 1);
        }
    }

    public void useHint(PolyVecK polyVecK, PolyVecK polyVecK2) {
        for (int i2 = 0; i2 < this.vec.length; i2++) {
            getVectorIndex(i2).polyUseHint(polyVecK.getVectorIndex(i2), polyVecK2.getVectorIndex(i2));
        }
    }
}
