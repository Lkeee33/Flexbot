package org.bouncycastle.pqc.crypto.falcon;

import org.bouncycastle.crypto.digests.SHAKEDigest;

/* JADX INFO: loaded from: classes21.dex */
class FalconCommon {
    static final int[] l2bound = {0, 101498, 208714, 428865, 892039, 1852696, 3842630, 7959734, 16468416, 34034726, 70265242};

    public static void hash_to_point_vartime(SHAKEDigest sHAKEDigest, short[] sArr, int i2) {
        int i3 = 1 << i2;
        byte[] bArr = new byte[2];
        int i4 = 0;
        while (i3 > 0) {
            sHAKEDigest.doOutput(bArr, 0, 2);
            int i5 = ((bArr[0] & 255) << 8) | (bArr[1] & 255);
            if (i5 < 61445) {
                sArr[i4] = (short) (i5 % 12289);
                i3--;
                i4++;
            }
        }
    }

    public static int is_short(short[] sArr, int i2, short[] sArr2, int i3) {
        int i4 = 1 << i3;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < i4) {
            short s2 = sArr[i2 + i5];
            int i8 = (s2 * s2) + i6;
            int i9 = i7 | i8;
            short s3 = sArr2[i5];
            int i10 = (s3 * s3) + i8;
            i5++;
            i7 = i9 | i10;
            i6 = i10;
        }
        return (((long) ((-(i7 >>> 31)) | i6)) & 4294967295L) <= ((long) l2bound[i3]) ? 1 : 0;
    }

    public static int is_short_half(int i2, short[] sArr, int i3) {
        int i4 = 1 << i3;
        int i5 = -(i2 >>> 31);
        for (int i6 = 0; i6 < i4; i6++) {
            short s2 = sArr[i6];
            i2 += s2 * s2;
            i5 |= i2;
        }
        return (((long) (i2 | (-(i5 >>> 31)))) & 4294967295L) <= ((long) l2bound[i3]) ? 1 : 0;
    }
}
