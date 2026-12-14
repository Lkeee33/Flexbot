package org.bouncycastle.pqc.crypto.falcon;

import org.bouncycastle.crypto.digests.SHAKEDigest;

/* JADX INFO: loaded from: classes21.dex */
class FalconSign {
    public int do_sign_dyn(SamplerCtx samplerCtx, short[] sArr, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, short[] sArr2, int i2, double[] dArr, int i3) {
        int i4 = 1 << i2;
        int i5 = i3 + i4;
        int i6 = i5 + i4;
        int i7 = i6 + i4;
        smallints_to_fpr(dArr, i5, bArr, i2);
        smallints_to_fpr(dArr, i3, bArr2, i2);
        smallints_to_fpr(dArr, i7, bArr3, i2);
        smallints_to_fpr(dArr, i6, bArr4, i2);
        FalconFFT.FFT(dArr, i5, i2);
        FalconFFT.FFT(dArr, i3, i2);
        FalconFFT.FFT(dArr, i7, i2);
        FalconFFT.FFT(dArr, i6, i2);
        FalconFFT.poly_neg(dArr, i5, i2);
        FalconFFT.poly_neg(dArr, i7, i2);
        int i8 = i7 + i4;
        int i9 = i8 + i4;
        System.arraycopy(dArr, i5, dArr, i8, i4);
        FalconFFT.poly_mulselfadj_fft(dArr, i8, i2);
        System.arraycopy(dArr, i3, dArr, i9, i4);
        FalconFFT.poly_muladj_fft(dArr, i9, dArr, i6, i2);
        FalconFFT.poly_mulselfadj_fft(dArr, i3, i2);
        FalconFFT.poly_add(dArr, i3, dArr, i8, i2);
        System.arraycopy(dArr, i5, dArr, i8, i4);
        FalconFFT.poly_muladj_fft(dArr, i5, dArr, i7, i2);
        FalconFFT.poly_add(dArr, i5, dArr, i9, i2);
        FalconFFT.poly_mulselfadj_fft(dArr, i6, i2);
        System.arraycopy(dArr, i7, dArr, i9, i4);
        FalconFFT.poly_mulselfadj_fft(dArr, i9, i2);
        FalconFFT.poly_add(dArr, i6, dArr, i9, i2);
        int i10 = i9 + i4;
        for (int i11 = 0; i11 < i4; i11++) {
            dArr[i9 + i11] = sArr2[i11];
        }
        FalconFFT.FFT(dArr, i9, i2);
        System.arraycopy(dArr, i9, dArr, i10, i4);
        FalconFFT.poly_mul_fft(dArr, i10, dArr, i8, i2);
        FalconFFT.poly_mulconst(dArr, i10, -8.137358613394092E-5d, i2);
        FalconFFT.poly_mul_fft(dArr, i9, dArr, i7, i2);
        FalconFFT.poly_mulconst(dArr, i9, 8.137358613394092E-5d, i2);
        int i12 = i4 * 2;
        System.arraycopy(dArr, i9, dArr, i7, i12);
        ffSampling_fft_dyntree(samplerCtx, dArr, i7, dArr, i8, dArr, i3, dArr, i5, dArr, i6, i2, i2, dArr, i9);
        System.arraycopy(dArr, i7, dArr, i8, i12);
        smallints_to_fpr(dArr, i5, bArr, i2);
        smallints_to_fpr(dArr, i3, bArr2, i2);
        smallints_to_fpr(dArr, i7, bArr3, i2);
        smallints_to_fpr(dArr, i6, bArr4, i2);
        FalconFFT.FFT(dArr, i5, i2);
        FalconFFT.FFT(dArr, i3, i2);
        FalconFFT.FFT(dArr, i7, i2);
        FalconFFT.FFT(dArr, i6, i2);
        FalconFFT.poly_neg(dArr, i5, i2);
        FalconFFT.poly_neg(dArr, i7, i2);
        int i13 = i10 + i4;
        System.arraycopy(dArr, i8, dArr, i10, i4);
        System.arraycopy(dArr, i9, dArr, i13, i4);
        FalconFFT.poly_mul_fft(dArr, i10, dArr, i3, i2);
        FalconFFT.poly_mul_fft(dArr, i13, dArr, i6, i2);
        FalconFFT.poly_add(dArr, i10, dArr, i13, i2);
        System.arraycopy(dArr, i8, dArr, i13, i4);
        FalconFFT.poly_mul_fft(dArr, i13, dArr, i5, i2);
        System.arraycopy(dArr, i10, dArr, i8, i4);
        FalconFFT.poly_mul_fft(dArr, i9, dArr, i7, i2);
        FalconFFT.poly_add(dArr, i9, dArr, i13, i2);
        FalconFFT.iFFT(dArr, i8, i2);
        FalconFFT.iFFT(dArr, i9, i2);
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < i4; i16++) {
            int iFpr_rint = (sArr2[i16] & 65535) - ((int) FPREngine.fpr_rint(dArr[i8 + i16]));
            i14 += iFpr_rint * iFpr_rint;
            i15 |= i14;
        }
        int i17 = i14 | (-(i15 >>> 31));
        short[] sArr3 = new short[i4];
        for (int i18 = 0; i18 < i4; i18++) {
            sArr3[i18] = (short) (-FPREngine.fpr_rint(dArr[i9 + i18]));
        }
        if (FalconCommon.is_short_half(i17, sArr3, i2) == 0) {
            return 0;
        }
        System.arraycopy(sArr3, 0, sArr, 0, i4);
        return 1;
    }

    public void ffSampling_fft_dyntree(SamplerCtx samplerCtx, double[] dArr, int i2, double[] dArr2, int i3, double[] dArr3, int i4, double[] dArr4, int i5, double[] dArr5, int i6, int i7, int i8, double[] dArr6, int i9) {
        if (i8 == 0) {
            double dSqrt = Math.sqrt(dArr3[i4]) * FPREngine.fpr_inv_sigma[i7];
            dArr[i2] = SamplerZ.sample(samplerCtx, dArr[i2], dSqrt);
            dArr2[i3] = SamplerZ.sample(samplerCtx, dArr2[i3], dSqrt);
            return;
        }
        int i10 = 1 << i8;
        int i11 = i10 >> 1;
        FalconFFT.poly_LDL_fft(dArr3, i4, dArr4, i5, dArr5, i6, i8);
        int i12 = i9 + i11;
        FalconFFT.poly_split_fft(dArr6, i9, dArr6, i12, dArr3, i4, i8);
        System.arraycopy(dArr6, i9, dArr3, i4, i10);
        FalconFFT.poly_split_fft(dArr6, i9, dArr6, i12, dArr5, i6, i8);
        System.arraycopy(dArr6, i9, dArr5, i6, i10);
        System.arraycopy(dArr4, i5, dArr6, i9, i10);
        System.arraycopy(dArr3, i4, dArr4, i5, i11);
        int i13 = i5 + i11;
        System.arraycopy(dArr5, i6, dArr4, i13, i11);
        int i14 = i9 + i10;
        int i15 = i14 + i11;
        FalconFFT.poly_split_fft(dArr6, i14, dArr6, i15, dArr2, i3, i8);
        int i16 = i8 - 1;
        ffSampling_fft_dyntree(samplerCtx, dArr6, i14, dArr6, i15, dArr5, i6, dArr5, i6 + i11, dArr4, i13, i7, i16, dArr6, i14 + i10);
        int i17 = i9 + (i10 << 1);
        FalconFFT.poly_merge_fft(dArr6, i17, dArr6, i14, dArr6, i15, i8);
        System.arraycopy(dArr2, i3, dArr6, i14, i10);
        FalconFFT.poly_sub(dArr6, i14, dArr6, i17, i8);
        System.arraycopy(dArr6, i17, dArr2, i3, i10);
        FalconFFT.poly_mul_fft(dArr6, i9, dArr6, i14, i8);
        FalconFFT.poly_add(dArr, i2, dArr6, i9, i8);
        FalconFFT.poly_split_fft(dArr6, i9, dArr6, i12, dArr, i2, i8);
        ffSampling_fft_dyntree(samplerCtx, dArr6, i9, dArr6, i12, dArr3, i4, dArr3, i4 + i11, dArr4, i5, i7, i16, dArr6, i14);
        FalconFFT.poly_merge_fft(dArr, i2, dArr6, i9, dArr6, i12, i8);
    }

    public void sign_dyn(short[] sArr, SHAKEDigest sHAKEDigest, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, short[] sArr2, int i2, double[] dArr) {
        SamplerCtx samplerCtx;
        do {
            samplerCtx = new SamplerCtx();
            samplerCtx.sigma_min = FPREngine.fpr_sigma_min[i2];
            samplerCtx.f9439p.prng_init(sHAKEDigest);
        } while (do_sign_dyn(samplerCtx, sArr, bArr, bArr2, bArr3, bArr4, sArr2, i2, dArr, 0) == 0);
    }

    public void smallints_to_fpr(double[] dArr, int i2, byte[] bArr, int i3) {
        int i4 = 1 << i3;
        for (int i5 = 0; i5 < i4; i5++) {
            dArr[i2 + i5] = bArr[i5];
        }
    }
}
