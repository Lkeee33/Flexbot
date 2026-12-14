package org.bouncycastle.util;

/* JADX INFO: loaded from: classes21.dex */
public class GF16 {
    private static final byte[] F_STAR = {1, 2, 4, 8, 3, 6, 12, 11, 5, 10, 7, 14, 15, 13, 9};
    private static final byte[] MT4B = new byte[256];
    private static final byte[] INV4B = new byte[16];

    static {
        for (int i2 = 0; i2 < 15; i2++) {
            for (int i3 = 0; i3 < 15; i3++) {
                byte[] bArr = MT4B;
                byte[] bArr2 = F_STAR;
                bArr[(bArr2[i2] << 4) ^ bArr2[i3]] = bArr2[(i2 + i3) % 15];
            }
        }
        byte[] bArr3 = F_STAR;
        byte bMt = 1;
        byte b2 = bArr3[1];
        byte b3 = bArr3[14];
        INV4B[1] = 1;
        byte bMt2 = 1;
        for (int i4 = 0; i4 < 14; i4++) {
            bMt = mt(bMt, b2);
            bMt2 = mt(bMt2, b3);
            INV4B[bMt] = bMt2;
        }
    }

    public static void decode(byte[] bArr, int i2, byte[] bArr2, int i3, int i4) {
        int i5 = i4 >> 1;
        int i6 = 0;
        while (i6 < i5) {
            int i7 = i3 + 1;
            bArr2[i3] = (byte) (bArr[i2] & 15);
            i3 += 2;
            bArr2[i7] = (byte) ((bArr[i2] >>> 4) & 15);
            i6++;
            i2++;
        }
        if ((i4 & 1) == 1) {
            bArr2[i3] = (byte) (bArr[i2] & 15);
        }
    }

    public static void decode(byte[] bArr, byte[] bArr2, int i2) {
        int i3 = i2 >> 1;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i3) {
            int i6 = i5 + 1;
            bArr2[i5] = (byte) (bArr[i4] & 15);
            i5 += 2;
            bArr2[i6] = (byte) ((bArr[i4] >>> 4) & 15);
            i4++;
        }
        if ((i2 & 1) == 1) {
            bArr2[i5] = (byte) (bArr[i4] & 15);
        }
    }

    public static void encode(byte[] bArr, byte[] bArr2, int i2) {
        int i3 = i2 >> 1;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i3) {
            int i6 = i5 + 1;
            int i7 = bArr[i5] & 15;
            i5 += 2;
            bArr2[i4] = (byte) (((bArr[i6] & 15) << 4) | i7);
            i4++;
        }
        if ((i2 & 1) == 1) {
            bArr2[i4] = (byte) (bArr[i5] & 15);
        }
    }

    public static void encode(byte[] bArr, byte[] bArr2, int i2, int i3) {
        int i4 = i3 >> 1;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i4) {
            int i7 = i6 + 1;
            int i8 = bArr[i6] & 15;
            i6 += 2;
            bArr2[i2] = (byte) (((bArr[i7] & 15) << 4) | i8);
            i5++;
            i2++;
        }
        if ((i3 & 1) == 1) {
            bArr2[i2] = (byte) (bArr[i6] & 15);
        }
    }

    public static byte innerProduct(byte[] bArr, int i2, byte[] bArr2, int i3, int i4) {
        int i5 = 0;
        byte bMul = 0;
        while (i5 < i4) {
            bMul = (byte) (mul(bArr[i2], bArr2[i3]) ^ bMul);
            i5++;
            i3 += i4;
            i2++;
        }
        return bMul;
    }

    public static byte inv(byte b2) {
        return INV4B[b2 & 15];
    }

    public static byte mt(int i2, int i3) {
        return MT4B[(i2 << 4) ^ i3];
    }

    public static byte mul(byte b2, byte b3) {
        return MT4B[(b2 << 4) | b3];
    }

    public static int mul(int i2, int i3) {
        return MT4B[(i2 << 4) | i3];
    }
}
