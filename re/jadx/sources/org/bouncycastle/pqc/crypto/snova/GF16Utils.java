package org.bouncycastle.pqc.crypto.snova;

import com.amazon.rabbit.android.error.ErrorCode;
import org.bouncycastle.util.GF16;

/* JADX INFO: loaded from: classes21.dex */
class GF16Utils {
    private static final int GF16_MASK = 585;

    public static int ctGF16IsNotZero(byte b2) {
        int i2 = b2 & 255;
        return ((i2 >>> 3) | (i2 >>> 1) | i2 | (i2 >>> 2)) & 1;
    }

    public static void decodeMergeInHalf(byte[] bArr, byte[] bArr2, int i2) {
        int i3 = (i2 + 1) >>> 1;
        for (int i4 = 0; i4 < i3; i4++) {
            bArr2[i4] = (byte) (bArr[i4] & 15);
            bArr2[i4 + i3] = (byte) ((bArr[i4] >>> 4) & 15);
        }
    }

    public static void encodeMergeInHalf(byte[] bArr, int i2, byte[] bArr2) {
        int i3 = (i2 + 1) >>> 1;
        int i4 = 0;
        while (i4 < i2 / 2) {
            bArr2[i4] = (byte) (bArr[i4] | (bArr[i3] << 4));
            i4++;
            i3++;
        }
        if ((i2 & 1) == 1) {
            bArr2[i4] = bArr[i4];
        }
    }

    public static int gf16FromNibble(int i2) {
        int i3 = i2 | (i2 << 4);
        return ((i3 << 2) & ErrorCode.SYNC_PROVIDER_DETAILS_DOCUMENT) | (i3 & 65);
    }

    private static int gf16Reduce(int i2) {
        int i3 = 1227133513 & i2;
        int i4 = i2 >>> 12;
        int i5 = (i4 ^ (i4 << 3)) ^ i3;
        int i6 = i5 >>> 12;
        int i7 = i5 ^ (i6 ^ (i6 << 3));
        int i8 = i7 >>> 12;
        return (i7 ^ (i8 ^ (i8 << 3))) & GF16_MASK;
    }

    public static byte gf16ToNibble(int i2) {
        int iGf16Reduce = gf16Reduce(i2);
        int i3 = iGf16Reduce | (iGf16Reduce >>> 4);
        return (byte) (((i3 >>> 2) & 10) | (i3 & 5));
    }

    public static void gf16mMul(byte[] bArr, byte[] bArr2, byte[] bArr3, int i2) {
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < i2) {
            int i6 = 0;
            while (i6 < i2) {
                bArr3[i5] = GF16.innerProduct(bArr, i4, bArr2, i6, i2);
                i6++;
                i5++;
            }
            i3++;
            i4 += i2;
        }
    }

    public static void gf16mMulMul(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, int i2) {
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < i2) {
            for (int i6 = 0; i6 < i2; i6++) {
                bArr4[i6] = GF16.innerProduct(bArr, i4, bArr2, i6, i2);
            }
            int i7 = 0;
            while (i7 < i2) {
                bArr5[i5] = GF16.innerProduct(bArr4, 0, bArr3, i7, i2);
                i7++;
                i5++;
            }
            i3++;
            i4 += i2;
        }
    }

    public static void gf16mMulMulTo(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, int i2) {
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < i2) {
            for (int i6 = 0; i6 < i2; i6++) {
                bArr4[i6] = GF16.innerProduct(bArr, i4, bArr2, i6, i2);
            }
            int i7 = 0;
            while (i7 < i2) {
                bArr5[i5] = (byte) (bArr5[i5] ^ GF16.innerProduct(bArr4, 0, bArr3, i7, i2));
                i7++;
                i5++;
            }
            i3++;
            i4 += i2;
        }
    }

    public static void gf16mMulTo(byte[] bArr, byte[] bArr2, int i2, byte[] bArr3, int i3, int i4) {
        int i5 = 0;
        int i6 = 0;
        while (i5 < i4) {
            int i7 = 0;
            while (i7 < i4) {
                bArr3[i3] = (byte) (bArr3[i3] ^ GF16.innerProduct(bArr, i6, bArr2, i2 + i7, i4));
                i7++;
                i3++;
            }
            i5++;
            i6 += i4;
        }
    }

    public static void gf16mMulTo(byte[] bArr, byte[] bArr2, byte[] bArr3, int i2) {
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < i2) {
            int i6 = 0;
            while (i6 < i2) {
                bArr3[i5] = (byte) (bArr3[i5] ^ GF16.innerProduct(bArr, i4, bArr2, i6, i2));
                i6++;
                i5++;
            }
            i3++;
            i4 += i2;
        }
    }

    public static void gf16mMulTo(byte[] bArr, byte[] bArr2, byte[] bArr3, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        while (i4 < i3) {
            int i6 = 0;
            while (i6 < i3) {
                bArr3[i2] = (byte) (bArr3[i2] ^ GF16.innerProduct(bArr, i5, bArr2, i6, i3));
                i6++;
                i2++;
            }
            i4++;
            i5 += i3;
        }
    }

    public static void gf16mMulTo(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        while (i4 < i3) {
            int i6 = 0;
            while (i6 < i3) {
                bArr5[i2] = (byte) (bArr5[i2] ^ (GF16.innerProduct(bArr, i5, bArr2, i6, i3) ^ GF16.innerProduct(bArr3, i5, bArr4, i6, i3)));
                i6++;
                i2++;
            }
            i4++;
            i5 += i3;
        }
    }

    public static void gf16mMulToTo(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, int i2) {
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < i2) {
            int i6 = 0;
            while (i6 < i2) {
                bArr4[i5] = (byte) (bArr4[i5] ^ GF16.innerProduct(bArr, i4, bArr2, i6, i2));
                bArr5[i5] = (byte) (bArr5[i5] ^ GF16.innerProduct(bArr2, i4, bArr3, i6, i2));
                i6++;
                i5++;
            }
            i3++;
            i4 += i2;
        }
    }

    public static void gf16mTranMulMul(byte[] bArr, int i2, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7, byte[] bArr8, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < i3) {
            for (int i7 = 0; i7 < i3; i7++) {
                int i8 = i2 + i7;
                int i9 = 0;
                byte bMul = 0;
                int i10 = i4;
                while (i9 < i3) {
                    bMul = (byte) (bMul ^ GF16.mul(bArr[i8], bArr4[i10]));
                    i9++;
                    i8 += i3;
                    i10 += i3;
                }
                bArr6[i7] = bMul;
            }
            int i11 = 0;
            int i12 = 0;
            while (i11 < i3) {
                byte bMul2 = 0;
                for (int i13 = 0; i13 < i3; i13++) {
                    bMul2 = (byte) (bMul2 ^ GF16.mul(bArr2[i12 + i13], bArr6[i13]));
                }
                bArr7[i4 + i12] = bMul2;
                i11++;
                i12 += i3;
            }
            for (int i14 = 0; i14 < i3; i14++) {
                bArr6[i14] = GF16.innerProduct(bArr5, i5, bArr, i2 + i14, i3);
            }
            int i15 = 0;
            while (i15 < i3) {
                bArr8[i6] = GF16.innerProduct(bArr6, 0, bArr3, i15, i3);
                i15++;
                i6++;
            }
            i4++;
            i5 += i3;
        }
    }
}
