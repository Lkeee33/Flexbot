package org.bouncycastle.pqc.crypto.frodo;

/* JADX INFO: loaded from: classes21.dex */
abstract class Noise {
    public static void sample(short[] sArr, short[] sArr2, int i2, short[] sArr3) {
        int length = sArr3.length;
        for (int i3 = 0; i3 < length; i3++) {
            short s2 = sArr2[i2 + i3];
            int i4 = (65535 & s2) >>> 1;
            int i5 = s2 & 1;
            int i6 = 0;
            for (int i7 = 0; i7 < sArr.length - 1; i7++) {
                i6 += (sArr[i7] - i4) >>> 31;
            }
            sArr3[i3] = (short) (((-i5) ^ i6) + i5);
        }
    }
}
