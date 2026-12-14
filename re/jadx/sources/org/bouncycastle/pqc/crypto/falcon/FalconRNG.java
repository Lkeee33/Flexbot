package org.bouncycastle.pqc.crypto.falcon;

import org.bouncycastle.crypto.digests.SHAKEDigest;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes21.dex */
class FalconRNG {
    byte[] bd = new byte[512];
    int ptr = 0;
    byte[] sd = new byte[256];

    private void QROUND(int i2, int i3, int i4, int i5, int[] iArr) {
        int i6 = iArr[i2] + iArr[i3];
        iArr[i2] = i6;
        int i7 = i6 ^ iArr[i5];
        iArr[i5] = i7;
        int i8 = (i7 >>> 16) | (i7 << 16);
        iArr[i5] = i8;
        int i9 = iArr[i4] + i8;
        iArr[i4] = i9;
        int i10 = iArr[i3] ^ i9;
        iArr[i3] = i10;
        int i11 = (i10 >>> 20) | (i10 << 12);
        iArr[i3] = i11;
        int i12 = iArr[i2] + i11;
        iArr[i2] = i12;
        int i13 = iArr[i5] ^ i12;
        iArr[i5] = i13;
        int i14 = (i13 >>> 24) | (i13 << 8);
        iArr[i5] = i14;
        int i15 = iArr[i4] + i14;
        iArr[i4] = i15;
        int i16 = iArr[i3] ^ i15;
        iArr[i3] = i16;
        iArr[i3] = (i16 >>> 25) | (i16 << 7);
    }

    public long prng_get_u64() {
        int i2 = this.ptr;
        if (i2 >= this.bd.length - 9) {
            prng_refill();
            i2 = 0;
        }
        this.ptr = i2 + 8;
        return Pack.littleEndianToLong(this.bd, i2);
    }

    public byte prng_get_u8() {
        byte[] bArr = this.bd;
        int i2 = this.ptr;
        int i3 = i2 + 1;
        this.ptr = i3;
        byte b2 = bArr[i2];
        if (i3 == bArr.length) {
            prng_refill();
        }
        return b2;
    }

    public void prng_init(SHAKEDigest sHAKEDigest) {
        sHAKEDigest.doOutput(this.sd, 0, 56);
        prng_refill();
    }

    public void prng_refill() {
        FalconRNG falconRNG = this;
        int[] iArr = {1634760805, 857760878, 2036477234, 1797285236};
        int[] iArr2 = new int[16];
        long jLittleEndianToLong = Pack.littleEndianToLong(falconRNG.sd, 48);
        for (int i2 = 0; i2 < 8; i2++) {
            System.arraycopy(iArr, 0, iArr2, 0, 4);
            Pack.littleEndianToInt(falconRNG.sd, 0, iArr2, 4, 12);
            int i3 = (int) jLittleEndianToLong;
            iArr2[14] = iArr2[14] ^ i3;
            int i4 = (int) (jLittleEndianToLong >>> 32);
            iArr2[15] = iArr2[15] ^ i4;
            int i5 = 0;
            while (i5 < 10) {
                falconRNG.QROUND(0, 4, 8, 12, iArr2);
                falconRNG = this;
                falconRNG.QROUND(1, 5, 9, 13, iArr2);
                falconRNG.QROUND(2, 6, 10, 14, iArr2);
                falconRNG.QROUND(3, 7, 11, 15, iArr2);
                falconRNG.QROUND(0, 5, 10, 15, iArr2);
                falconRNG.QROUND(1, 6, 11, 12, iArr2);
                falconRNG.QROUND(2, 7, 8, 13, iArr2);
                falconRNG.QROUND(3, 4, 9, 14, iArr2);
                i5++;
                i4 = i4;
            }
            int i6 = i4;
            for (int i7 = 0; i7 < 4; i7++) {
                iArr2[i7] = iArr2[i7] + iArr[i7];
            }
            for (int i8 = 4; i8 < 14; i8++) {
                iArr2[i8] = Pack.littleEndianToInt(falconRNG.sd, (i8 * 4) - 16) + iArr2[i8];
            }
            iArr2[14] = iArr2[14] + (Pack.littleEndianToInt(falconRNG.sd, 40) ^ i3);
            iArr2[15] = iArr2[15] + (Pack.littleEndianToInt(falconRNG.sd, 44) ^ i6);
            jLittleEndianToLong++;
            for (int i9 = 0; i9 < 16; i9++) {
                Pack.intToLittleEndian(iArr2[i9], falconRNG.bd, (i2 << 2) + (i9 << 5));
            }
        }
        Pack.longToLittleEndian(jLittleEndianToLong, falconRNG.sd, 48);
        falconRNG.ptr = 0;
    }
}
