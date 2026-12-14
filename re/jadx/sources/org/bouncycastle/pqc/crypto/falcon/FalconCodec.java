package org.bouncycastle.pqc.crypto.falcon;

/* JADX INFO: loaded from: classes21.dex */
class FalconCodec {
    static final byte[] max_fg_bits = {0, 8, 8, 8, 8, 8, 7, 7, 6, 6, 5};
    static final byte[] max_FG_bits = {0, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8};

    public static int comp_decode(short[] sArr, int i2, byte[] bArr, int i3) {
        int i4 = 1 << i2;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < i4; i8++) {
            if (i7 >= i3) {
                return 0;
            }
            i5 = (i5 << 8) | (bArr[i7] & 255);
            i7++;
            int i9 = i5 >>> i6;
            int i10 = i9 & 128;
            int i11 = i9 & 127;
            do {
                if (i6 == 0) {
                    if (i7 >= i3) {
                        return 0;
                    }
                    i5 = (i5 << 8) | (bArr[i7] & 255);
                    i7++;
                    i6 = 8;
                }
                i6--;
                if (((i5 >>> i6) & 1) == 0) {
                    i11 += 128;
                } else {
                    if (i10 != 0 && i11 == 0) {
                        return 0;
                    }
                    if (i10 != 0) {
                        i11 = -i11;
                    }
                    sArr[i8] = (short) i11;
                }
            } while (i11 <= 2047);
            return 0;
        }
        if ((((1 << i6) - 1) & i5) != 0) {
            return 0;
        }
        return i7;
    }

    public static int comp_encode(byte[] bArr, int i2, short[] sArr, int i3) {
        int i4 = 1 << i3;
        for (int i5 = 0; i5 < i4; i5++) {
            short s2 = sArr[i5];
            if (s2 < -2047 || s2 > 2047) {
                return 0;
            }
        }
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < i4; i9++) {
            int i10 = i7 << 1;
            short s3 = sArr[i9];
            int i11 = s3;
            if (s3 < 0) {
                i10 |= 1;
                i11 = -s3;
            }
            int i12 = (i10 << 7) | (i11 & 127);
            int i13 = (i11 >>> 7) + 1;
            i7 = (i12 << i13) | 1;
            i6 = i6 + 8 + i13;
            while (i6 >= 8) {
                i6 -= 8;
                if (bArr != null) {
                    if (i8 >= i2) {
                        return 0;
                    }
                    bArr[i8] = (byte) (i7 >>> i6);
                }
                i8++;
            }
        }
        if (i6 <= 0) {
            return i8;
        }
        if (bArr != null) {
            if (i8 >= i2) {
                return 0;
            }
            bArr[i8] = (byte) (i7 << (8 - i6));
        }
        return i8 + 1;
    }

    public static int modq_decode(short[] sArr, int i2, byte[] bArr, int i3) {
        int i4 = 1 << i2;
        int i5 = ((i4 * 14) + 7) >> 3;
        if (i5 > i3) {
            return 0;
        }
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i6 < i4) {
            int i10 = i9 + 1;
            i7 = (i7 << 8) | (bArr[i9] & 255);
            int i11 = i8 + 8;
            if (i11 >= 14) {
                i8 -= 6;
                int i12 = (i7 >>> i8) & 16383;
                if (i12 >= 12289) {
                    return 0;
                }
                sArr[i6] = (short) i12;
                i6++;
            } else {
                i8 = i11;
            }
            i9 = i10;
        }
        if ((((1 << i8) - 1) & i7) != 0) {
            return 0;
        }
        return i5;
    }

    public static int modq_encode(byte[] bArr, int i2, short[] sArr, int i3) {
        int i4 = 1;
        int i5 = 1 << i3;
        for (int i6 = 0; i6 < i5; i6++) {
            if ((65535 & sArr[i6]) >= 12289) {
                return 0;
            }
        }
        int i7 = ((i5 * 14) + 7) >> 3;
        if (bArr != null) {
            if (i7 > i2) {
                return 0;
            }
            int i8 = 0;
            int i9 = 0;
            for (int i10 = 0; i10 < i5; i10++) {
                i9 = (i9 << 14) | (sArr[i10] & 65535);
                i8 += 14;
                while (i8 >= 8) {
                    i8 -= 8;
                    bArr[i4] = (byte) (i9 >> i8);
                    i4++;
                }
            }
            if (i8 > 0) {
                bArr[i4] = (byte) (i9 << (8 - i8));
            }
        }
        return i7;
    }

    public static int trim_i8_decode(byte[] bArr, int i2, int i3, byte[] bArr2, int i4, int i5) {
        int i6 = 1 << i2;
        int i7 = ((i6 * i3) + 7) >> 3;
        if (i7 > i5) {
            return 0;
        }
        int i8 = (1 << i3) - 1;
        int i9 = 1 << (i3 - 1);
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < i6) {
            int i13 = i4 + 1;
            i11 = (i11 << 8) | (bArr2[i4] & 255);
            i12 += 8;
            while (i12 >= i3 && i10 < i6) {
                i12 -= i3;
                int i14 = (i11 >>> i12) & i8;
                int i15 = i14 | (-(i14 & i9));
                if (i15 == (-i9)) {
                    return 0;
                }
                bArr[i10] = (byte) i15;
                i10++;
            }
            i4 = i13;
        }
        if ((((1 << i12) - 1) & i11) != 0) {
            return 0;
        }
        return i7;
    }

    public static int trim_i8_encode(byte[] bArr, int i2, int i3, byte[] bArr2, int i4, int i5) {
        int i6 = 1 << i4;
        int i7 = (1 << (i5 - 1)) - 1;
        int i8 = -i7;
        for (int i9 = 0; i9 < i6; i9++) {
            int i10 = bArr2[i9];
            if (i10 < i8 || i10 > i7) {
                return 0;
            }
        }
        int i11 = ((i6 * i5) + 7) >> 3;
        if (bArr != null) {
            if (i11 > i3) {
                return 0;
            }
            int i12 = (1 << i5) - 1;
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < i6; i15++) {
                i14 = (i14 << i5) | (bArr2[i15] & 65535 & i12);
                i13 += i5;
                while (i13 >= 8) {
                    i13 -= 8;
                    bArr[i2] = (byte) (i14 >>> i13);
                    i2++;
                }
            }
            if (i13 > 0) {
                bArr[i2] = (byte) (i14 << (8 - i13));
            }
        }
        return i11;
    }
}
