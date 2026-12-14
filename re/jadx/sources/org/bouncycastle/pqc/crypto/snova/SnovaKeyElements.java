package org.bouncycastle.pqc.crypto.snova;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes21.dex */
class SnovaKeyElements {
    public final byte[][][] T12;
    public final MapGroup1 map1;
    public final MapGroup2 map2;

    public SnovaKeyElements(SnovaParameters snovaParameters) {
        int o2 = snovaParameters.getO();
        int v2 = snovaParameters.getV();
        int lsq = snovaParameters.getLsq();
        this.map1 = new MapGroup1(snovaParameters);
        this.T12 = (byte[][][]) Array.newInstance((Class<?>) Byte.TYPE, v2, o2, lsq);
        this.map2 = new MapGroup2(snovaParameters);
    }

    public static int copy3d(byte[] bArr, int i2, byte[][][] bArr2) {
        for (int i3 = 0; i3 < bArr2.length; i3++) {
            int i4 = 0;
            while (true) {
                byte[][] bArr3 = bArr2[i3];
                if (i4 < bArr3.length) {
                    byte[] bArr4 = bArr3[i4];
                    System.arraycopy(bArr, i2, bArr4, 0, bArr4.length);
                    i2 += bArr2[i3][i4].length;
                    i4++;
                }
            }
        }
        return i2;
    }

    public static int copy3d(byte[][][] bArr, byte[] bArr2, int i2) {
        for (int i3 = 0; i3 < bArr.length; i3++) {
            int i4 = 0;
            while (true) {
                byte[][] bArr3 = bArr[i3];
                if (i4 < bArr3.length) {
                    byte[] bArr4 = bArr3[i4];
                    System.arraycopy(bArr4, 0, bArr2, i2, bArr4.length);
                    i2 += bArr[i3][i4].length;
                    i4++;
                }
            }
        }
        return i2;
    }

    public static int copy4d(byte[] bArr, int i2, byte[][][][] bArr2) {
        for (int i3 = 0; i3 < bArr2.length; i3++) {
            for (int i4 = 0; i4 < bArr2[i3].length; i4++) {
                int i5 = 0;
                while (true) {
                    byte[][] bArr3 = bArr2[i3][i4];
                    if (i5 < bArr3.length) {
                        byte[] bArr4 = bArr3[i5];
                        System.arraycopy(bArr, i2, bArr4, 0, bArr4.length);
                        i2 += bArr2[i3][i4][i5].length;
                        i5++;
                    }
                }
            }
        }
        return i2;
    }

    public static int copy4d(byte[][][][] bArr, byte[] bArr2, int i2) {
        for (byte[][][] bArr3 : bArr) {
            i2 = copy3d(bArr3, bArr2, i2);
        }
        return i2;
    }
}
