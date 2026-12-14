package org.bouncycastle.pqc.crypto.frodo;

import a.Z$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import java.security.SecureRandom;
import org.bouncycastle.crypto.Xof;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes21.dex */
class FrodoEngine {
    private static final int len_chi = 16;
    private static final int len_chi_bytes = 2;
    private static final int len_seedA = 128;
    private static final int len_seedA_bytes = 16;
    private static final int len_z = 128;
    private static final int len_z_bytes = 16;
    private static final int mbar = 8;
    static final int nbar = 8;
    private final int B;
    private final int D;
    private final short[] T_chi;
    private final Xof digest;
    private final FrodoMatrixGenerator gen;
    private final int len_ct_bytes;
    private final int len_k;
    private final int len_k_bytes;
    private final int len_mu;
    private final int len_mu_bytes;
    private final int len_pk_bytes;
    private final int len_pkh;
    private final int len_pkh_bytes;
    private final int len_s;
    private final int len_s_bytes;
    private final int len_seedSE;
    private final int len_seedSE_bytes;
    private final int len_sk_bytes;
    private final int len_ss;
    private final int len_ss_bytes;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f9440n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f9441q;

    public FrodoEngine(int i2, int i3, int i4, short[] sArr, Xof xof, FrodoMatrixGenerator frodoMatrixGenerator) {
        this.f9440n = i2;
        this.D = i3;
        this.f9441q = 1 << i3;
        this.B = i4;
        int i5 = i4 * 64;
        this.len_mu = i5;
        this.len_seedSE = i5;
        this.len_s = i5;
        this.len_k = i5;
        this.len_pkh = i5;
        this.len_ss = i5;
        this.len_mu_bytes = i5 / 8;
        this.len_seedSE_bytes = i5 / 8;
        int i6 = i5 / 8;
        this.len_s_bytes = i6;
        this.len_k_bytes = i5 / 8;
        int i7 = i5 / 8;
        this.len_pkh_bytes = i7;
        this.len_ss_bytes = i5 / 8;
        int i8 = ((i3 * i2) * 8) / 8;
        this.len_ct_bytes = Exif$$ExternalSyntheticOutline0.m(i3, 64, 8, i8);
        int i9 = i8 + 16;
        this.len_pk_bytes = i9;
        this.len_sk_bytes = Z$$ExternalSyntheticOutline0.m$1(i2, 16, i7, i6 + i9);
        this.T_chi = sArr;
        this.digest = xof;
        this.gen = frodoMatrixGenerator;
    }

    private byte[] ctselect(byte[] bArr, byte[] bArr2, short s2) {
        byte[] bArr3 = new byte[bArr.length];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr3[i2] = (byte) (((~s2) & bArr[i2] & 255) | (bArr2[i2] & s2 & 255));
        }
        return bArr3;
    }

    private short ctverify(short[] sArr, short[] sArr2, short[] sArr3, short[] sArr4) {
        short s2 = 0;
        for (short s3 = 0; s3 < sArr.length; s3 = (short) (s3 + 1)) {
            s2 = (short) (s2 | (sArr[s3] ^ sArr3[s3]));
        }
        for (short s4 = 0; s4 < sArr2.length; s4 = (short) (s4 + 1)) {
            s2 = (short) ((sArr2[s4] ^ sArr4[s4]) | s2);
        }
        return s2 == 0 ? (short) 0 : (short) -1;
    }

    private byte[] decode(short[] sArr) {
        int i2 = this.B;
        short s2 = (short) ((1 << i2) - 1);
        short s3 = (short) ((1 << this.D) - 1);
        byte[] bArr = new byte[i2 * 8];
        int i3 = 0;
        for (int i4 = 0; i4 < 8; i4++) {
            long j2 = 0;
            for (int i5 = 0; i5 < 8; i5++) {
                int i6 = sArr[i3] & s3;
                int i7 = this.D;
                int i8 = this.B;
                j2 |= ((long) (((short) ((i6 + (1 << ((i7 - i8) - 1))) >> (i7 - i8))) & s2)) << (i8 * i5);
                i3++;
            }
            int i9 = 0;
            while (true) {
                int i10 = this.B;
                if (i9 < i10) {
                    bArr[(i10 * i4) + i9] = (byte) ((j2 >> (i9 * 8)) & 255);
                    i9++;
                }
            }
        }
        return bArr;
    }

    private short[] encode(byte[] bArr) {
        int i2;
        short[] sArr = new short[64];
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < 8; i5++) {
            for (int i6 = 0; i6 < 8; i6++) {
                int i7 = 0;
                int i8 = 0;
                while (true) {
                    i2 = this.B;
                    if (i7 < i2) {
                        i8 += ((bArr[i3] >>> i4) & 1) << i7;
                        int i9 = i4 + 1;
                        i3 += i9 >>> 3;
                        i4 = i9 & 7;
                        i7++;
                    }
                }
                sArr[(i5 * 8) + i6] = (short) ((this.f9441q / (1 << i2)) * i8);
            }
        }
        return sArr;
    }

    private short[] matrix_add(short[] sArr, short[] sArr2, int i2, int i3) {
        int i4 = this.f9441q - 1;
        short[] sArr3 = new short[i2 * i3];
        for (int i5 = 0; i5 < i2; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                int i7 = (i5 * i3) + i6;
                sArr3[i7] = (short) ((sArr[i7] + sArr2[i7]) & i4);
            }
        }
        return sArr3;
    }

    private short[] matrix_mul(short[] sArr, int i2, int i3, short[] sArr2, int i4, int i5) {
        int i6 = this.f9441q - 1;
        short[] sArr3 = new short[i2 * i5];
        for (int i7 = 0; i7 < i2; i7++) {
            for (int i8 = 0; i8 < i5; i8++) {
                int i9 = 0;
                for (int i10 = 0; i10 < i3; i10++) {
                    i9 += sArr[(i7 * i3) + i10] * sArr2[(i10 * i5) + i8];
                }
                sArr3[(i7 * i5) + i8] = (short) (i9 & i6);
            }
        }
        return sArr3;
    }

    private short[] matrix_sub(short[] sArr, short[] sArr2, int i2, int i3) {
        int i4 = this.f9441q - 1;
        short[] sArr3 = new short[i2 * i3];
        for (int i5 = 0; i5 < i2; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                int i7 = (i5 * i3) + i6;
                sArr3[i7] = (short) ((sArr[i7] - sArr2[i7]) & i4);
            }
        }
        return sArr3;
    }

    private short[] matrix_transpose(short[] sArr, int i2, int i3) {
        short[] sArr2 = new short[i2 * i3];
        for (int i4 = 0; i4 < i3; i4++) {
            for (int i5 = 0; i5 < i2; i5++) {
                sArr2[(i4 * i2) + i5] = sArr[(i5 * i3) + i4];
            }
        }
        return sArr2;
    }

    private byte[] pack(short[] sArr) {
        int length = sArr.length;
        int i2 = (this.D * length) / 8;
        byte[] bArr = new byte[i2];
        short s2 = 0;
        short s3 = 0;
        byte b2 = 0;
        short s4 = 0;
        while (s2 < i2 && (s3 < length || (s3 == length && b2 > 0))) {
            byte b3 = 0;
            while (b3 < 8) {
                int i3 = 8 - b3;
                int iMin = Math.min(i3, (int) b2);
                int i4 = b2 - iMin;
                bArr[s2] = (byte) (bArr[s2] + (((byte) (((short) ((1 << iMin) - 1)) & (s4 >> i4))) << (i3 - iMin)));
                b3 = (byte) (b3 + iMin);
                b2 = (byte) i4;
                if (b2 == 0) {
                    if (s3 >= length) {
                        break;
                    }
                    short s5 = sArr[s3];
                    s3 = (short) (s3 + 1);
                    s4 = s5;
                    b2 = (byte) this.D;
                }
            }
            if (b3 == 8) {
                s2 = (short) (s2 + 1);
            }
        }
        return bArr;
    }

    private short[] sample_matrix(short[] sArr, int i2, int i3, int i4) {
        short[] sArr2 = new short[i3 * i4];
        Noise.sample(this.T_chi, sArr, i2, sArr2);
        return sArr2;
    }

    private short[] unpack(byte[] bArr, int i2, int i3) {
        int i4 = i2 * i3;
        short[] sArr = new short[i4];
        short s2 = 0;
        short s3 = 0;
        byte b2 = 0;
        byte b3 = 0;
        while (s2 < i4 && (s3 < bArr.length || (s3 == bArr.length && b2 > 0))) {
            byte b4 = 0;
            while (true) {
                int i5 = this.D;
                if (b4 >= i5) {
                    break;
                }
                int iMin = Math.min(i5 - b4, (int) b2);
                short s4 = (short) (((1 << iMin) - 1) & 65535);
                sArr[s2] = (short) (((sArr[s2] & 65535) + ((((byte) ((((b3 & 255) >>> ((b2 & 255) - iMin)) & (s4 & 65535)) & 255)) & 255) << ((this.D - (b4 & 255)) - iMin))) & 65535);
                b4 = (byte) (b4 + iMin);
                byte b5 = (byte) (b2 - iMin);
                byte b6 = (byte) ((~(s4 << b5)) & b3);
                if (b5 != 0) {
                    b3 = b6;
                    b2 = b5;
                } else {
                    if (s3 >= bArr.length) {
                        b3 = b6;
                        b2 = b5;
                        break;
                    }
                    byte b7 = bArr[s3];
                    s3 = (short) (s3 + 1);
                    b2 = 8;
                    b3 = b7;
                }
            }
            if (b4 == this.D) {
                s2 = (short) (s2 + 1);
            }
        }
        return sArr;
    }

    public int getCipherTextSize() {
        return this.len_ct_bytes;
    }

    public int getPrivateKeySize() {
        return this.len_sk_bytes;
    }

    public int getPublicKeySize() {
        return this.len_pk_bytes;
    }

    public int getSessionKeySize() {
        return this.len_ss_bytes;
    }

    public void kem_dec(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int i2 = ((this.f9440n * 8) * this.D) / 8;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, 0, i2);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr2, i2, Exif$$ExternalSyntheticOutline0.m(this.D, 64, 8, i2));
        int i3 = this.len_s_bytes;
        byte[] bArrCopyOfRange3 = Arrays.copyOfRange(bArr3, 0, i3);
        int i4 = i3 + 16;
        byte[] bArrCopyOfRange4 = Arrays.copyOfRange(bArr3, i3, i4);
        int i5 = (((this.D * this.f9440n) * 8) / 8) + i4;
        byte[] bArrCopyOfRange5 = Arrays.copyOfRange(bArr3, i4, i5);
        int iM = Exif$$ExternalSyntheticOutline0.m(this.f9440n, 128, 8, i5);
        byte[] bArrCopyOfRange6 = Arrays.copyOfRange(bArr3, i5, iM);
        short[] sArr = new short[this.f9440n * 8];
        for (int i6 = 0; i6 < 8; i6++) {
            int i7 = 0;
            while (true) {
                int i8 = this.f9440n;
                if (i7 < i8) {
                    sArr[(i6 * i8) + i7] = Pack.littleEndianToShort(bArrCopyOfRange6, (i7 * 2) + (i8 * i6 * 2));
                    i7++;
                }
            }
        }
        short[] sArrMatrix_transpose = matrix_transpose(sArr, 8, this.f9440n);
        byte[] bArrCopyOfRange7 = Arrays.copyOfRange(bArr3, iM, this.len_pkh_bytes + iM);
        short[] sArrUnpack = unpack(bArrCopyOfRange, 8, this.f9440n);
        short[] sArrUnpack2 = unpack(bArrCopyOfRange2, 8, 8);
        int i9 = this.f9440n;
        byte[] bArrDecode = decode(matrix_sub(sArrUnpack2, matrix_mul(sArrUnpack, 8, i9, sArrMatrix_transpose, i9, 8), 8, 8));
        byte[] bArr4 = new byte[this.len_seedSE_bytes + this.len_k_bytes];
        this.digest.update(bArrCopyOfRange7, 0, this.len_pkh_bytes);
        this.digest.update(bArrDecode, 0, this.len_mu_bytes);
        this.digest.doFinal(bArr4, 0, this.len_seedSE_bytes + this.len_k_bytes);
        int i10 = this.len_seedSE_bytes;
        byte[] bArrCopyOfRange8 = Arrays.copyOfRange(bArr4, i10, this.len_k_bytes + i10);
        int iM2 = ExifInterface$$ExternalSyntheticOutline0.m(this.f9440n, 16, 64, 2);
        byte[] bArr5 = new byte[iM2];
        this.digest.update((byte) -106);
        this.digest.update(bArr4, 0, this.len_seedSE_bytes);
        this.digest.doFinal(bArr5, 0, iM2);
        int i11 = (this.f9440n * 16) + 64;
        short[] sArr2 = new short[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            sArr2[i12] = Pack.littleEndianToShort(bArr5, i12 * 2);
        }
        short[] sArrSample_matrix = sample_matrix(sArr2, 0, 8, this.f9440n);
        int i13 = this.f9440n;
        short[] sArrSample_matrix2 = sample_matrix(sArr2, i13 * 8, 8, i13);
        short[] sArrGenMatrix = this.gen.genMatrix(bArrCopyOfRange4);
        int i14 = this.f9440n;
        short[] sArrMatrix_add = matrix_add(matrix_mul(sArrSample_matrix, 8, i14, sArrGenMatrix, i14, i14), sArrSample_matrix2, 8, this.f9440n);
        short[] sArrSample_matrix3 = sample_matrix(sArr2, this.f9440n * 16, 8, 8);
        short[] sArrUnpack3 = unpack(bArrCopyOfRange5, this.f9440n, 8);
        int i15 = this.f9440n;
        byte[] bArrCtselect = ctselect(bArrCopyOfRange8, bArrCopyOfRange3, ctverify(sArrUnpack, sArrUnpack2, sArrMatrix_add, matrix_add(matrix_add(matrix_mul(sArrSample_matrix, 8, i15, sArrUnpack3, i15, 8), sArrSample_matrix3, 8, 8), encode(bArrDecode), 8, 8)));
        this.digest.update(bArrCopyOfRange, 0, bArrCopyOfRange.length);
        this.digest.update(bArrCopyOfRange2, 0, bArrCopyOfRange2.length);
        this.digest.update(bArrCtselect, 0, bArrCtselect.length);
        this.digest.doFinal(bArr, 0, this.len_ss_bytes);
    }

    public void kem_enc(byte[] bArr, byte[] bArr2, byte[] bArr3, SecureRandom secureRandom) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr3, 0, 16);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr3, 16, this.len_pk_bytes);
        byte[] bArr4 = new byte[this.len_mu_bytes];
        secureRandom.nextBytes(bArr4);
        byte[] bArr5 = new byte[this.len_pkh_bytes];
        this.digest.update(bArr3, 0, this.len_pk_bytes);
        this.digest.doFinal(bArr5, 0, this.len_pkh_bytes);
        byte[] bArr6 = new byte[this.len_seedSE + this.len_k];
        this.digest.update(bArr5, 0, this.len_pkh_bytes);
        this.digest.update(bArr4, 0, this.len_mu_bytes);
        this.digest.doFinal(bArr6, 0, this.len_seedSE_bytes + this.len_k_bytes);
        byte[] bArrCopyOfRange3 = Arrays.copyOfRange(bArr6, 0, this.len_seedSE_bytes);
        int i2 = this.len_seedSE_bytes;
        byte[] bArrCopyOfRange4 = Arrays.copyOfRange(bArr6, i2, this.len_k_bytes + i2);
        int iM = ExifInterface$$ExternalSyntheticOutline0.m(this.f9440n, 16, 64, 2);
        byte[] bArr7 = new byte[iM];
        this.digest.update((byte) -106);
        this.digest.update(bArrCopyOfRange3, 0, bArrCopyOfRange3.length);
        this.digest.doFinal(bArr7, 0, iM);
        int i3 = iM / 2;
        short[] sArr = new short[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            sArr[i4] = Pack.littleEndianToShort(bArr7, i4 * 2);
        }
        short[] sArrSample_matrix = sample_matrix(sArr, 0, 8, this.f9440n);
        int i5 = this.f9440n;
        short[] sArrSample_matrix2 = sample_matrix(sArr, i5 * 8, 8, i5);
        short[] sArrGenMatrix = this.gen.genMatrix(bArrCopyOfRange);
        int i6 = this.f9440n;
        byte[] bArrPack = pack(matrix_add(matrix_mul(sArrSample_matrix, 8, i6, sArrGenMatrix, i6, i6), sArrSample_matrix2, 8, this.f9440n));
        short[] sArrSample_matrix3 = sample_matrix(sArr, this.f9440n * 16, 8, 8);
        short[] sArrUnpack = unpack(bArrCopyOfRange2, this.f9440n, 8);
        int i7 = this.f9440n;
        byte[] bArrPack2 = pack(matrix_add(matrix_add(matrix_mul(sArrSample_matrix, 8, i7, sArrUnpack, i7, 8), sArrSample_matrix3, 8, 8), encode(bArr4), 8, 8));
        System.arraycopy(Arrays.concatenate(bArrPack, bArrPack2), 0, bArr, 0, this.len_ct_bytes);
        this.digest.update(bArrPack, 0, bArrPack.length);
        this.digest.update(bArrPack2, 0, bArrPack2.length);
        this.digest.update(bArrCopyOfRange4, 0, this.len_k_bytes);
        this.digest.doFinal(bArr2, 0, this.len_s_bytes);
    }

    public void kem_keypair(byte[] bArr, byte[] bArr2, SecureRandom secureRandom) {
        byte[] bArr3 = new byte[this.len_s_bytes + this.len_seedSE_bytes + 16];
        secureRandom.nextBytes(bArr3);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr3, 0, this.len_s_bytes);
        int i2 = this.len_s_bytes;
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr3, i2, this.len_seedSE_bytes + i2);
        int i3 = this.len_s_bytes;
        int i4 = this.len_seedSE_bytes;
        byte[] bArrCopyOfRange3 = Arrays.copyOfRange(bArr3, i3 + i4, i3 + i4 + 16);
        byte[] bArr4 = new byte[16];
        this.digest.update(bArrCopyOfRange3, 0, bArrCopyOfRange3.length);
        this.digest.doFinal(bArr4, 0, 16);
        short[] sArrGenMatrix = this.gen.genMatrix(bArr4);
        int i5 = this.f9440n * 32;
        byte[] bArr5 = new byte[i5];
        this.digest.update((byte) 95);
        this.digest.update(bArrCopyOfRange2, 0, bArrCopyOfRange2.length);
        this.digest.doFinal(bArr5, 0, i5);
        int i6 = this.f9440n * 16;
        short[] sArr = new short[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            sArr[i7] = Pack.littleEndianToShort(bArr5, i7 * 2);
        }
        short[] sArrSample_matrix = sample_matrix(sArr, 0, 8, this.f9440n);
        short[] sArrMatrix_transpose = matrix_transpose(sArrSample_matrix, 8, this.f9440n);
        int i8 = this.f9440n;
        short[] sArrSample_matrix2 = sample_matrix(sArr, i8 * 8, i8, 8);
        int i9 = this.f9440n;
        System.arraycopy(Arrays.concatenate(bArr4, pack(matrix_add(matrix_mul(sArrGenMatrix, i9, i9, sArrMatrix_transpose, i9, 8), sArrSample_matrix2, this.f9440n, 8))), 0, bArr, 0, this.len_pk_bytes);
        int i10 = this.len_pkh_bytes;
        byte[] bArr6 = new byte[i10];
        this.digest.update(bArr, 0, bArr.length);
        this.digest.doFinal(bArr6, 0, i10);
        System.arraycopy(Arrays.concatenate(bArrCopyOfRange, bArr), 0, bArr2, 0, this.len_s_bytes + this.len_pk_bytes);
        for (int i11 = 0; i11 < 8; i11++) {
            int i12 = 0;
            while (true) {
                int i13 = this.f9440n;
                if (i12 < i13) {
                    System.arraycopy(Pack.shortToLittleEndian(sArrSample_matrix[(i13 * i11) + i12]), 0, bArr2, (i12 * 2) + (this.f9440n * i11 * 2) + this.len_s_bytes + this.len_pk_bytes, 2);
                    i12++;
                }
            }
        }
        int i14 = this.len_sk_bytes;
        int i15 = this.len_pkh_bytes;
        System.arraycopy(bArr6, 0, bArr2, i14 - i15, i15);
    }
}
