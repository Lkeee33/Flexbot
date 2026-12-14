package org.bouncycastle.pqc.crypto.mldsa;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes21.dex */
class PolyVecL {
    private final Poly[] vec;

    public PolyVecL() throws Exception {
        throw new Exception("Requires Parameter");
    }

    public PolyVecL(MLDSAEngine mLDSAEngine) {
        int dilithiumL = mLDSAEngine.getDilithiumL();
        this.vec = new Poly[dilithiumL];
        for (int i2 = 0; i2 < dilithiumL; i2++) {
            this.vec[i2] = new Poly(mLDSAEngine);
        }
    }

    public void addPolyVecL(PolyVecL polyVecL) {
        for (int i2 = 0; i2 < this.vec.length; i2++) {
            getVectorIndex(i2).addPoly(polyVecL.getVectorIndex(i2));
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

    public void copyTo(PolyVecL polyVecL) {
        int i2 = 0;
        while (true) {
            Poly[] polyArr = this.vec;
            if (i2 >= polyArr.length) {
                return;
            }
            polyArr[i2].copyTo(polyVecL.vec[i2]);
            i2++;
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

    public void pointwisePolyMontgomery(Poly poly, PolyVecL polyVecL) {
        for (int i2 = 0; i2 < this.vec.length; i2++) {
            getVectorIndex(i2).pointwiseMontgomery(poly, polyVecL.getVectorIndex(i2));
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

    public void reduce() {
        for (int i2 = 0; i2 < this.vec.length; i2++) {
            getVectorIndex(i2).reduce();
        }
    }

    public String toString() {
        String strM = "\n[";
        for (int i2 = 0; i2 < this.vec.length; i2++) {
            strM = strM + "Inner Matrix " + i2 + " " + getVectorIndex(i2).toString();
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

    public void uniformBlocks(byte[] bArr, int i2) {
        int i3 = 0;
        while (true) {
            Poly[] polyArr = this.vec;
            if (i3 >= polyArr.length) {
                return;
            }
            polyArr[i3].uniformBlocks(bArr, (short) (i2 + i3));
            i3++;
        }
    }

    public void uniformEta(byte[] bArr, short s2) {
        int i2 = 0;
        while (i2 < this.vec.length) {
            getVectorIndex(i2).uniformEta(bArr, s2);
            i2++;
            s2 = (short) (s2 + 1);
        }
    }

    public void uniformGamma1(byte[] bArr, short s2) {
        for (int i2 = 0; i2 < this.vec.length; i2++) {
            getVectorIndex(i2).uniformGamma1(bArr, (short) ((this.vec.length * s2) + i2));
        }
    }
}
