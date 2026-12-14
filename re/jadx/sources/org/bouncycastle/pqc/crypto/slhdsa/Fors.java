package org.bouncycastle.pqc.crypto.slhdsa;

import java.math.BigInteger;
import java.util.LinkedList;
import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: classes21.dex */
class Fors {
    SLHDSAEngine engine;

    public Fors(SLHDSAEngine sLHDSAEngine) {
        this.engine = sLHDSAEngine;
    }

    public static int[] base2B(byte[] bArr, int i2, int i3) {
        int[] iArr = new int[i3];
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            while (i5 < i2) {
                bigIntegerAdd = bigIntegerAdd.shiftLeft(8).add(BigInteger.valueOf(bArr[i4] & 255));
                i4++;
                i5 += 8;
            }
            i5 -= i2;
            iArr[i6] = bigIntegerAdd.shiftRight(i5).mod(BigInteger.valueOf(2L).pow(i2)).intValue();
        }
        return iArr;
    }

    public byte[] pkFromSig(SIG_FORS[] sig_forsArr, byte[] bArr, byte[] bArr2, ADRS adrs) {
        int i2 = 2;
        byte[][] bArr3 = new byte[2][];
        SLHDSAEngine sLHDSAEngine = this.engine;
        int i3 = sLHDSAEngine.K;
        byte[][] bArr4 = new byte[i3][];
        int i4 = sLHDSAEngine.T;
        int[] iArrBase2B = base2B(bArr, sLHDSAEngine.A, i3);
        int i5 = 0;
        while (i5 < this.engine.K) {
            int i6 = iArrBase2B[i5];
            byte[] sk = sig_forsArr[i5].getSK();
            adrs.setTreeHeight(0);
            int i7 = (i5 * i4) + i6;
            adrs.setTreeIndex(i7);
            bArr3[0] = this.engine.F(bArr2, adrs, sk);
            byte[][] authPath = sig_forsArr[i5].getAuthPath();
            adrs.setTreeIndex(i7);
            int i8 = 0;
            while (i8 < this.engine.A) {
                int i9 = i8 + 1;
                adrs.setTreeHeight(i9);
                if ((i6 / (1 << i8)) % i2 == 0) {
                    adrs.setTreeIndex(adrs.getTreeIndex() / i2);
                    bArr3[1] = this.engine.H(bArr2, adrs, bArr3[0], authPath[i8]);
                } else {
                    adrs.setTreeIndex((adrs.getTreeIndex() - 1) / 2);
                    bArr3[1] = this.engine.H(bArr2, adrs, authPath[i8], bArr3[0]);
                }
                bArr3[0] = bArr3[1];
                i8 = i9;
                i2 = i2;
            }
            bArr4[i5] = bArr3[0];
            i5++;
            i2 = i2;
        }
        ADRS adrs2 = new ADRS(adrs);
        adrs2.setTypeAndClear(4);
        adrs2.setKeyPairAddress(adrs.getKeyPairAddress());
        return this.engine.T_l(bArr2, adrs2, Arrays.concatenate(bArr4));
    }

    public SIG_FORS[] sign(byte[] bArr, byte[] bArr2, byte[] bArr3, ADRS adrs) {
        Fors fors = this;
        ADRS adrs2 = new ADRS(adrs);
        SLHDSAEngine sLHDSAEngine = fors.engine;
        int[] iArrBase2B = base2B(bArr, sLHDSAEngine.A, sLHDSAEngine.K);
        SLHDSAEngine sLHDSAEngine2 = fors.engine;
        SIG_FORS[] sig_forsArr = new SIG_FORS[sLHDSAEngine2.K];
        int i2 = sLHDSAEngine2.T;
        int i3 = 0;
        while (i3 < fors.engine.K) {
            int i4 = iArrBase2B[i3];
            adrs2.setTypeAndClear(6);
            adrs2.setKeyPairAddress(adrs.getKeyPairAddress());
            adrs2.setTreeHeight(0);
            int i5 = i3 * i2;
            adrs2.setTreeIndex(i5 + i4);
            byte[] bArr4 = bArr2;
            byte[] bArr5 = bArr3;
            byte[] bArrPRF = fors.engine.PRF(bArr5, bArr4, adrs2);
            adrs2.changeType(3);
            byte[][] bArr6 = new byte[fors.engine.A][];
            int i6 = 0;
            while (i6 < fors.engine.A) {
                int i7 = 1 << i6;
                bArr6[i6] = fors.treehash(bArr4, (((i4 / i7) ^ 1) * i7) + i5, i6, bArr5, adrs2);
                i6++;
                fors = this;
                bArr4 = bArr2;
                bArr5 = bArr3;
            }
            sig_forsArr[i3] = new SIG_FORS(bArrPRF, bArr6);
            i3++;
            fors = this;
        }
        return sig_forsArr;
    }

    public byte[] treehash(byte[] bArr, int i2, int i3, byte[] bArr2, ADRS adrs) {
        if (((i2 >>> i3) << i3) != i2) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        ADRS adrs2 = new ADRS(adrs);
        for (int i4 = 0; i4 < (1 << i3); i4++) {
            adrs2.setTypeAndClear(6);
            adrs2.setKeyPairAddress(adrs.getKeyPairAddress());
            adrs2.setTreeHeight(0);
            int i5 = i2 + i4;
            adrs2.setTreeIndex(i5);
            byte[] bArrPRF = this.engine.PRF(bArr2, bArr, adrs2);
            adrs2.changeType(3);
            byte[] bArrF = this.engine.F(bArr2, adrs2, bArrPRF);
            adrs2.setTreeHeight(1);
            int i6 = 1;
            while (!linkedList.isEmpty() && ((NodeEntry) linkedList.get(0)).nodeHeight == i6) {
                i5 = (i5 - 1) / 2;
                adrs2.setTreeIndex(i5);
                bArrF = this.engine.H(bArr2, adrs2, ((NodeEntry) linkedList.remove(0)).nodeValue, bArrF);
                i6++;
                adrs2.setTreeHeight(i6);
            }
            linkedList.add(0, new NodeEntry(bArrF, i6));
        }
        return ((NodeEntry) linkedList.get(0)).nodeValue;
    }
}
