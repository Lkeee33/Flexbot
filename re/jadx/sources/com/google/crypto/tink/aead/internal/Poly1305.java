package com.google.crypto.tink.aead.internal;

import com.google.common.base.Ascii;
import com.google.crypto.tink.subtle.Bytes;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
public class Poly1305 {
    public static final int MAC_KEY_SIZE_IN_BYTES = 32;
    public static final int MAC_TAG_SIZE_IN_BYTES = 16;

    private Poly1305() {
    }

    public static byte[] computeMac(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        long jLoad26 = load26(bArr, 0, 0) & 67108863;
        int i2 = 3;
        int i3 = 2;
        long jLoad27 = load26(bArr, 3, 2) & 67108611;
        long jLoad28 = load26(bArr, 6, 4) & 67092735;
        long jLoad29 = load26(bArr, 9, 6) & 66076671;
        long jLoad210 = load26(bArr, 12, 8) & 1048575;
        long j2 = jLoad27 * 5;
        long j3 = jLoad28 * 5;
        long j4 = jLoad29 * 5;
        long j5 = jLoad210 * 5;
        byte[] bArr3 = new byte[17];
        long j6 = 0;
        int i4 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        while (i4 < bArr2.length) {
            copyBlockSize(bArr3, bArr2, i4);
            long jLoad211 = j10 + load26(bArr3, 0, 0);
            long jLoad212 = j6 + load26(bArr3, i2, i3);
            long jLoad213 = j7 + load26(bArr3, 6, 4);
            long jLoad214 = j8 + load26(bArr3, 9, 6);
            long j11 = jLoad27;
            long jLoad215 = j9 + (load26(bArr3, 12, 8) | ((long) (bArr3[16] << Ascii.CAN)));
            long j12 = (jLoad215 * j2) + (jLoad214 * j3) + (jLoad213 * j4) + (jLoad212 * j5) + (jLoad211 * jLoad26);
            long j13 = (jLoad215 * j3) + (jLoad214 * j4) + (jLoad213 * j5) + (jLoad212 * jLoad26) + (jLoad211 * j11);
            long j14 = (jLoad215 * j4) + (jLoad214 * j5) + (jLoad213 * jLoad26) + (jLoad212 * j11) + (jLoad211 * jLoad28);
            long j15 = (jLoad215 * j5) + (jLoad214 * jLoad26) + (jLoad213 * j11) + (jLoad212 * jLoad28) + (jLoad211 * jLoad29);
            long j16 = jLoad214 * j11;
            long j17 = jLoad215 * jLoad26;
            long j18 = j17 + j16 + (jLoad213 * jLoad28) + (jLoad212 * jLoad29) + (jLoad211 * jLoad210);
            long j19 = j13 + (j12 >> 26);
            long j20 = j14 + (j19 >> 26);
            j7 = j20 & 67108863;
            long j21 = j15 + (j20 >> 26);
            j8 = j21 & 67108863;
            long j22 = j18 + (j21 >> 26);
            long j23 = j22 >> 26;
            j9 = j22 & 67108863;
            long j24 = (j23 * 5) + (j12 & 67108863);
            j10 = j24 & 67108863;
            j6 = (j19 & 67108863) + (j24 >> 26);
            i4 += 16;
            jLoad27 = j11;
            i2 = 3;
            i3 = 2;
        }
        long j25 = j7 + (j6 >> 26);
        long j26 = j25 & 67108863;
        long j27 = j8 + (j25 >> 26);
        long j28 = j27 & 67108863;
        long j29 = j9 + (j27 >> 26);
        long j30 = j29 & 67108863;
        long j31 = ((j29 >> 26) * 5) + j10;
        long j32 = j31 >> 26;
        long j33 = j31 & 67108863;
        long j34 = (j6 & 67108863) + j32;
        long j35 = j33 + 5;
        long j36 = j35 & 67108863;
        long j37 = j34 + (j35 >> 26);
        long j38 = j26 + (j37 >> 26);
        long j39 = j28 + (j38 >> 26);
        long j40 = j39 & 67108863;
        long j41 = (j30 + (j39 >> 26)) - 67108864;
        long j42 = j41 >> 63;
        long j43 = j33 & j42;
        long j44 = j34 & j42;
        long j45 = j26 & j42;
        long j46 = j28 & j42;
        long j47 = j30 & j42;
        long j48 = ~j42;
        long j49 = j44 | (j37 & 67108863 & j48);
        long j50 = j45 | (j38 & 67108863 & j48);
        long j51 = j46 | (j40 & j48);
        long j52 = (j43 | (j36 & j48) | (j49 << 26)) & 4294967295L;
        long j53 = ((j49 >> 6) | (j50 << 20)) & 4294967295L;
        long j54 = ((j50 >> 12) | (j51 << 14)) & 4294967295L;
        long j55 = ((j51 >> 18) | ((j47 | (j41 & j48)) << 8)) & 4294967295L;
        long jLoad32 = j52 + load32(bArr, 16);
        long j56 = jLoad32 & 4294967295L;
        long jLoad33 = j53 + load32(bArr, 20) + (jLoad32 >> 32);
        long j57 = jLoad33 & 4294967295L;
        long jLoad34 = j54 + load32(bArr, 24) + (jLoad33 >> 32);
        long j58 = jLoad34 & 4294967295L;
        long jLoad35 = (j55 + load32(bArr, 28) + (jLoad34 >> 32)) & 4294967295L;
        byte[] bArr4 = new byte[16];
        toByteArray(bArr4, j56, 0);
        toByteArray(bArr4, j57, 4);
        toByteArray(bArr4, j58, 8);
        toByteArray(bArr4, jLoad35, 12);
        return bArr4;
    }

    private static void copyBlockSize(byte[] bArr, byte[] bArr2, int i2) {
        int iMin = Math.min(16, bArr2.length - i2);
        System.arraycopy(bArr2, i2, bArr, 0, iMin);
        bArr[iMin] = 1;
        if (iMin != 16) {
            Arrays.fill(bArr, iMin + 1, bArr.length, (byte) 0);
        }
    }

    private static long load26(byte[] bArr, int i2, int i3) {
        return (load32(bArr, i2) >> i3) & 67108863;
    }

    private static long load32(byte[] bArr, int i2) {
        return ((long) (((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16))) & 4294967295L;
    }

    private static void toByteArray(byte[] bArr, long j2, int i2) {
        int i3 = 0;
        while (i3 < 4) {
            bArr[i2 + i3] = (byte) (255 & j2);
            i3++;
            j2 >>= 8;
        }
    }

    public static void verifyMac(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (!Bytes.equal(computeMac(bArr, bArr2), bArr3)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }
}
