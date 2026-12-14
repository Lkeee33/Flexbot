package org.bouncycastle.pqc.crypto.falcon;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes21.dex */
class SamplerZ {
    private static int BerExp(FalconRNG falconRNG, double d2, double d3) {
        int iPrng_get_u8;
        int i2 = (int) (1.4426950408889634d * d2);
        long jFpr_expm_p63 = ((FPREngine.fpr_expm_p63(d2 - (((double) i2) * 0.6931471805599453d), d3) << 1) - 1) >>> (i2 ^ ((i2 ^ 63) & (-((63 - i2) >>> 31))));
        int i3 = 64;
        do {
            i3 -= 8;
            iPrng_get_u8 = (falconRNG.prng_get_u8() & 255) - (((int) (jFpr_expm_p63 >>> i3)) & 255);
            if (iPrng_get_u8 != 0) {
                break;
            }
        } while (i3 > 0);
        return iPrng_get_u8 >>> 31;
    }

    public static int gaussian0_sampler(FalconRNG falconRNG) {
        int[] iArr = {10745844, 3068844, 3741698, 5559083, 1580863, 8248194, 2260429, 13669192, 2736639, 708981, 4421575, 10046180, 169348, 7122675, 4136815, 30538, 13063405, 7650655, 4132, 14505003, 7826148, 417, 16768101, 11363290, 31, 8444042, 8086568, 1, 12844466, 265321, 0, 1232676, 13644283, 0, 38047, 9111839, 0, 870, 6138264, 0, 14, 12545723, 0, 0, 3104126, 0, 0, 28824, 0, 0, 198, 0, 0, 1};
        long jPrng_get_u64 = falconRNG.prng_get_u64();
        int i2 = ((int) jPrng_get_u64) & 16777215;
        int i3 = 16777215 & ((int) (jPrng_get_u64 >>> 24));
        int iPrng_get_u8 = ((falconRNG.prng_get_u8() & 255) << 16) | ((int) (jPrng_get_u64 >>> 48));
        int i4 = 0;
        for (int i5 = 0; i5 < 54; i5 += 3) {
            i4 += ((iPrng_get_u8 - iArr[i5]) - (((i3 - iArr[i5 + 1]) - ((i2 - iArr[i5 + 2]) >>> 31)) >>> 31)) >>> 31;
        }
        return i4;
    }

    public static int sample(SamplerCtx samplerCtx, double d2, double d3) {
        return sampler(samplerCtx, d2, d3);
    }

    private static int sampler(SamplerCtx samplerCtx, double d2, double d3) {
        int iGaussian0_sampler;
        int iM;
        double d4;
        int iFpr_floor = (int) FPREngine.fpr_floor(d2);
        double d5 = d2 - ((double) iFpr_floor);
        double d6 = d3 * d3 * 0.5d;
        double d7 = d3 * samplerCtx.sigma_min;
        do {
            iGaussian0_sampler = gaussian0_sampler(samplerCtx.f9439p);
            int iPrng_get_u8 = samplerCtx.f9439p.prng_get_u8() & 1;
            iM = Util$$ExternalSyntheticOutline0.m(iPrng_get_u8 << 1, 1, iGaussian0_sampler, iPrng_get_u8);
            d4 = ((double) iM) - d5;
        } while (BerExp(samplerCtx.f9439p, ((d4 * d4) * d6) - (((double) (iGaussian0_sampler * iGaussian0_sampler)) * 0.15086504887537272d), d7) == 0);
        return iFpr_floor + iM;
    }
}
