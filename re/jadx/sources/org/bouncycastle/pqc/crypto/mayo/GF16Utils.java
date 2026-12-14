package org.bouncycastle.pqc.crypto.mayo;

import org.bouncycastle.util.GF16;

/* JADX INFO: loaded from: classes21.dex */
class GF16Utils {
    static final long MASK_LSB = 1229782938247303441L;
    static final long MASK_MSB = -8608480567731124088L;
    static final long NIBBLE_MASK_LSB = -1229782938247303442L;
    static final long NIBBLE_MASK_MSB = 8608480567731124087L;

    public static void mVecMulAdd(int i2, long[] jArr, int i3, int i4, long[] jArr2, int i5) {
        long j2 = i4;
        long j3 = 4294967295L & j2;
        long j4 = j2 & 1;
        char c2 = 1;
        long j5 = (j3 >>> 1) & 1;
        long j6 = (j3 >>> 2) & 1;
        char c3 = 3;
        long j7 = (j3 >>> 3) & 1;
        int i6 = i5;
        int i7 = 0;
        int i8 = i3;
        while (i7 < i2) {
            long j8 = jArr[i8];
            char c4 = c3;
            long j9 = (-j4) & j8;
            long j10 = (j8 & MASK_MSB) >>> c4;
            long j11 = ((j8 & NIBBLE_MASK_MSB) << c2) ^ (j10 + (j10 << c2));
            long j12 = j4;
            long j13 = ((-j5) & j11) ^ j9;
            long j14 = (j11 & MASK_MSB) >>> c4;
            long j15 = (j14 + (j14 << c2)) ^ ((j11 & NIBBLE_MASK_MSB) << c2);
            char c5 = c2;
            long j16 = (j15 & MASK_MSB) >>> c4;
            jArr2[i6] = ((j13 ^ ((-j6) & j15)) ^ ((-j7) & ((j16 + (j16 << c5)) ^ ((j15 & NIBBLE_MASK_MSB) << c5)))) ^ jArr2[i6];
            i7++;
            c3 = c4;
            i6++;
            i8++;
            c2 = c5;
            j4 = j12;
            j5 = j5;
        }
    }

    public static void matMul(byte[] bArr, byte[] bArr2, int i2, byte[] bArr3, int i3, int i4) {
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < i4) {
            int i8 = 0;
            byte bMul = 0;
            while (i8 < i3) {
                bMul = (byte) (GF16.mul(bArr[i6], bArr2[i2 + i8]) ^ bMul);
                i8++;
                i6++;
            }
            bArr3[i7] = bMul;
            i5++;
            i7++;
        }
    }

    public static void mulAddMUpperTriangularMatXMat(int i2, long[] jArr, byte[] bArr, long[] jArr2, int i3, int i4, int i5) {
        int i6 = i5 * i2;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i7 < i4) {
            int i11 = i8;
            int i12 = i10;
            int i13 = i7;
            while (i13 < i4) {
                int i14 = 0;
                int i15 = 0;
                while (i14 < i5) {
                    mVecMulAdd(i2, jArr, i12, bArr[i11 + i14], jArr2, i3 + i9 + i15);
                    i14++;
                    i15 += i2;
                }
                i12 += i2;
                i13++;
                i11 += i5;
            }
            i7++;
            i8 += i5;
            i9 += i6;
            i10 = i12;
        }
    }

    public static void mulAddMUpperTriangularMatXMatTrans(int i2, long[] jArr, byte[] bArr, long[] jArr2, int i3, int i4) {
        int i5 = i2 * i4;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i6 < i3) {
            int i9 = i8;
            for (int i10 = i6; i10 < i3; i10++) {
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                while (i11 < i4) {
                    mVecMulAdd(i2, jArr, i9, bArr[i12 + i10], jArr2, i7 + i13);
                    i11++;
                    i12 += i3;
                    i13 += i2;
                }
                i9 += i2;
            }
            i6++;
            i7 += i5;
            i8 = i9;
        }
    }

    public static void mulAddMatTransXMMat(int i2, byte[] bArr, long[] jArr, int i3, long[] jArr2, int i4, int i5) {
        int i6 = i5 * i2;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i5) {
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (i9 < i4) {
                byte b2 = bArr[i10 + i7];
                int i12 = 0;
                int i13 = 0;
                while (i12 < i5) {
                    mVecMulAdd(i2, jArr, i3 + i11 + i13, b2, jArr2, i8 + i13);
                    i12++;
                    i13 += i2;
                }
                i9++;
                i10 += i5;
                i11 += i6;
            }
            i7++;
            i8 += i6;
        }
    }

    public static void mulAddMatXMMat(int i2, byte[] bArr, long[] jArr, int i3, long[] jArr2, int i4, int i5, int i6) {
        int i7 = i2 * i6;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i8 < i4) {
            int i11 = 0;
            int i12 = 0;
            while (i11 < i5) {
                byte b2 = bArr[i10 + i11];
                int i13 = 0;
                int i14 = 0;
                while (i13 < i6) {
                    mVecMulAdd(i2, jArr, i12 + i14 + i3, b2, jArr2, i9 + i14);
                    i13++;
                    i14 += i2;
                }
                i11++;
                i12 += i7;
            }
            i8++;
            i9 += i7;
            i10 += i5;
        }
    }

    public static void mulAddMatXMMat(int i2, byte[] bArr, long[] jArr, long[] jArr2, int i3, int i4) {
        int i5 = i2 * i3;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i6 < i3) {
            int i9 = 0;
            int i10 = 0;
            while (i9 < i4) {
                byte b2 = bArr[i7 + i9];
                int i11 = 0;
                int i12 = 0;
                while (i11 < i3) {
                    mVecMulAdd(i2, jArr, i10 + i12, b2, jArr2, i8 + i12);
                    i11++;
                    i12 += i2;
                }
                i9++;
                i10 += i5;
            }
            i6++;
            i7 += i4;
            i8 += i5;
        }
    }

    public static long mulFx8(byte b2, long j2) {
        int i2 = b2 & 255;
        long j3 = ((j2 << 3) & ((long) (-((i2 >> 3) & 1)))) ^ (((((long) (-(b2 & 1))) & j2) ^ (((long) (-((i2 >> 1) & 1))) & (j2 << 1))) ^ (((long) (-((i2 >> 2) & 1))) & (j2 << 2)));
        long j4 = (-1085102592571150096L) & j3;
        return ((j3 ^ (j4 >>> 4)) ^ (j4 >>> 3)) & 1085102592571150095L;
    }
}
