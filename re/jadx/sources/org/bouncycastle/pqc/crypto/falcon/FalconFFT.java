package org.bouncycastle.pqc.crypto.falcon;

/* JADX INFO: loaded from: classes21.dex */
class FalconFFT {
    public static void FFT(double[] dArr, int i2, int i3) {
        int i4 = (1 << i3) >> 1;
        int i5 = 2;
        int i6 = 1;
        int i7 = i4;
        while (i6 < i3) {
            int i8 = i7 >> 1;
            int i9 = i5 >> 1;
            int i10 = 0;
            int i11 = 0;
            while (i10 < i9) {
                int i12 = i11 + i8 + i2;
                int i13 = (i5 + i10) << 1;
                double[] dArr2 = FPREngine.fpr_gm_tab;
                double d2 = dArr2[i13];
                double d3 = dArr2[i13 + 1];
                int i14 = i2 + i11;
                int i15 = i14 + i4;
                int i16 = i14 + i8;
                int i17 = i16 + i4;
                while (i14 < i12) {
                    double d4 = dArr[i14];
                    double d5 = dArr[i15];
                    double d6 = dArr[i16];
                    double d7 = dArr[i17];
                    double d8 = (d6 * d2) - (d7 * d3);
                    double d9 = (d7 * d2) + (d6 * d3);
                    dArr[i14] = d4 + d8;
                    dArr[i15] = d5 + d9;
                    dArr[i16] = d4 - d8;
                    dArr[i17] = d5 - d9;
                    i14++;
                    i15++;
                    i16++;
                    i17++;
                }
                i10++;
                i11 += i7;
            }
            i6++;
            i5 <<= 1;
            i7 = i8;
        }
    }

    public static void iFFT(double[] dArr, int i2, int i3) {
        int i4;
        int i5 = 1 << i3;
        int i6 = i5 >> 1;
        int i7 = i3;
        int i8 = 1;
        int i9 = i5;
        while (true) {
            i4 = 0;
            if (i7 <= 1) {
                break;
            }
            i9 >>= 1;
            int i10 = i8 << 1;
            int i11 = 0;
            while (i4 < i6) {
                int i12 = i4 + i8 + i2;
                int i13 = (i9 + i11) << 1;
                double[] dArr2 = FPREngine.fpr_gm_tab;
                double d2 = dArr2[i13];
                double d3 = -dArr2[i13 + 1];
                int i14 = i2 + i4;
                int i15 = i14 + i6;
                int i16 = i14 + i8;
                int i17 = i16 + i6;
                while (i14 < i12) {
                    double d4 = dArr[i14];
                    double d5 = dArr[i15];
                    double d6 = dArr[i16];
                    double d7 = dArr[i17];
                    dArr[i14] = d4 + d6;
                    dArr[i15] = d5 + d7;
                    double d8 = d4 - d6;
                    double d9 = d5 - d7;
                    dArr[i16] = (d8 * d2) - (d9 * d3);
                    dArr[i17] = (d9 * d2) + (d8 * d3);
                    i14++;
                    i15++;
                    i16++;
                    i17++;
                }
                i11++;
                i4 += i10;
            }
            i7--;
            i8 = i10;
        }
        if (i3 > 0) {
            double d10 = FPREngine.fpr_p2_tab[i3];
            while (i4 < i5) {
                int i18 = i2 + i4;
                dArr[i18] = dArr[i18] * d10;
                i4++;
            }
        }
    }

    public static void poly_LDL_fft(double[] dArr, int i2, double[] dArr2, int i3, double[] dArr3, int i4, int i5) {
        int i6 = (1 << i5) >> 1;
        int i7 = i6;
        int i8 = 0;
        int i9 = i3 + i6;
        int i10 = i3;
        while (i8 < i6) {
            double d2 = dArr[i2 + i8];
            double d3 = dArr[i2 + i7];
            double d4 = dArr2[i10];
            double d5 = dArr2[i9];
            double d6 = 1.0d / ((d3 * d3) + (d2 * d2));
            double d7 = d2 * d6;
            double d8 = d6 * (-d3);
            double d9 = (d4 * d7) - (d5 * d8);
            double d10 = (d7 * d5) + (d8 * d4);
            double d11 = (d10 * d5) + (d9 * d4);
            double d12 = (d4 * d10) + ((-d5) * d9);
            int i11 = i4 + i8;
            dArr3[i11] = dArr3[i11] - d11;
            int i12 = i4 + i7;
            dArr3[i12] = dArr3[i12] - d12;
            dArr2[i10] = d9;
            dArr2[i9] = -d10;
            i8++;
            i7++;
            i10++;
            i9++;
        }
    }

    public static void poly_add(double[] dArr, int i2, double[] dArr2, int i3, int i4) {
        int i5 = 1 << i4;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = i2 + i6;
            dArr[i7] = dArr[i7] + dArr2[i3 + i6];
        }
    }

    public static void poly_add_muladj_fft(double[] dArr, double[] dArr2, double[] dArr3, double[] dArr4, double[] dArr5, int i2) {
        int i3 = (1 << i2) >> 1;
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i4 + i3;
            double d2 = dArr2[i4];
            double d3 = dArr2[i5];
            double d4 = dArr3[i4];
            double d5 = dArr3[i5];
            double d6 = dArr4[i4];
            double d7 = dArr4[i5];
            double d8 = dArr5[i4];
            double d9 = dArr5[i5];
            double d10 = (d3 * d7) + (d2 * d6);
            double d11 = (d3 * d6) - (d2 * d7);
            dArr[i4] = d10 + (d5 * d9) + (d4 * d8);
            dArr[i5] = d11 + ((d5 * d8) - (d4 * d9));
        }
    }

    public static void poly_adj_fft(double[] dArr, int i2, int i3) {
        int i4 = 1 << i3;
        for (int i5 = i4 >> 1; i5 < i4; i5++) {
            int i6 = i2 + i5;
            dArr[i6] = -dArr[i6];
        }
    }

    public static void poly_div_autoadj_fft(double[] dArr, int i2, double[] dArr2, int i3, int i4) {
        int i5 = (1 << i4) >> 1;
        for (int i6 = 0; i6 < i5; i6++) {
            double d2 = 1.0d / dArr2[i3 + i6];
            int i7 = i2 + i6;
            dArr[i7] = dArr[i7] * d2;
            int i8 = i7 + i5;
            dArr[i8] = dArr[i8] * d2;
        }
    }

    public static void poly_invnorm2_fft(double[] dArr, int i2, double[] dArr2, int i3, double[] dArr3, int i4, int i5) {
        int i6 = (1 << i5) >> 1;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = i3 + i7;
            double d2 = dArr2[i8];
            double d3 = dArr2[i8 + i6];
            int i9 = i4 + i7;
            double d4 = dArr3[i9];
            double d5 = dArr3[i9 + i6];
            double d6 = d4 * d4;
            double d7 = d5 * d5;
            dArr[i2 + i7] = 1.0d / (d7 + (d6 + ((d3 * d3) + (d2 * d2))));
        }
    }

    public static void poly_merge_fft(double[] dArr, int i2, double[] dArr2, int i3, double[] dArr3, int i4, int i5) {
        int i6 = 1 << i5;
        int i7 = i6 >> 1;
        int i8 = i6 >> 2;
        dArr[i2] = dArr2[i3];
        dArr[i2 + i7] = dArr3[i4];
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = i4 + i9;
            double d2 = dArr3[i10];
            double d3 = dArr3[i10 + i8];
            int i11 = (i9 + i7) << 1;
            double[] dArr4 = FPREngine.fpr_gm_tab;
            double d4 = dArr4[i11];
            double d5 = dArr4[i11 + 1];
            double d6 = (d2 * d4) - (d3 * d5);
            double d7 = (d3 * d4) + (d2 * d5);
            int i12 = i3 + i9;
            double d8 = dArr2[i12];
            double d9 = dArr2[i12 + i8];
            int i13 = i2 + (i9 << 1);
            dArr[i13] = d8 + d6;
            int i14 = i13 + 1;
            dArr[i13 + i7] = d9 + d7;
            dArr[i14] = d8 - d6;
            dArr[i14 + i7] = d9 - d7;
        }
    }

    public static void poly_mul_autoadj_fft(double[] dArr, int i2, double[] dArr2, int i3, int i4) {
        int i5 = (1 << i4) >> 1;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = i2 + i6;
            int i8 = i3 + i6;
            dArr[i7] = dArr[i7] * dArr2[i8];
            int i9 = i7 + i5;
            dArr[i9] = dArr[i9] * dArr2[i8];
        }
    }

    public static void poly_mul_fft(double[] dArr, int i2, double[] dArr2, int i3, int i4) {
        int i5 = (1 << i4) >> 1;
        int i6 = i2 + i5;
        int i7 = 0;
        int i8 = i2;
        int i9 = i3;
        while (i7 < i5) {
            double d2 = dArr[i8];
            double d3 = dArr[i6];
            double d4 = dArr2[i9];
            double d5 = dArr2[i9 + i5];
            dArr[i8] = (d2 * d4) - (d3 * d5);
            dArr[i6] = (d3 * d4) + (d2 * d5);
            i7++;
            i8++;
            i9++;
            i6++;
        }
    }

    public static void poly_muladj_fft(double[] dArr, int i2, double[] dArr2, int i3, int i4) {
        int i5 = (1 << i4) >> 1;
        int i6 = 0;
        int i7 = i2;
        while (i6 < i5) {
            double d2 = dArr[i7];
            int i8 = i7 + i5;
            double d3 = dArr[i8];
            int i9 = i3 + i6;
            double d4 = dArr2[i9];
            double d5 = dArr2[i9 + i5];
            dArr[i7] = (d3 * d5) + (d2 * d4);
            dArr[i8] = (d3 * d4) - (d2 * d5);
            i6++;
            i7++;
        }
    }

    public static void poly_mulconst(double[] dArr, int i2, double d2, int i3) {
        int i4 = 1 << i3;
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = i2 + i5;
            dArr[i6] = dArr[i6] * d2;
        }
    }

    public static void poly_mulselfadj_fft(double[] dArr, int i2, int i3) {
        int i4 = (1 << i3) >> 1;
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = i2 + i5;
            double d2 = dArr[i6];
            int i7 = i6 + i4;
            double d3 = dArr[i7];
            dArr[i6] = (d3 * d3) + (d2 * d2);
            dArr[i7] = 0.0d;
        }
    }

    public static void poly_neg(double[] dArr, int i2, int i3) {
        int i4 = 1 << i3;
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = i2 + i5;
            dArr[i6] = -dArr[i6];
        }
    }

    public static void poly_split_fft(double[] dArr, int i2, double[] dArr2, int i3, double[] dArr3, int i4, int i5) {
        int i6 = 1 << i5;
        int i7 = i6 >> 1;
        int i8 = i6 >> 2;
        dArr[i2] = dArr3[i4];
        dArr2[i3] = dArr3[i4 + i7];
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = i4 + (i9 << 1);
            double d2 = dArr3[i10];
            int i11 = i10 + 1;
            double d3 = dArr3[i10 + i7];
            double d4 = dArr3[i11];
            double d5 = dArr3[i11 + i7];
            int i12 = i2 + i9;
            dArr[i12] = (d2 + d4) * 0.5d;
            dArr[i12 + i8] = (d3 + d5) * 0.5d;
            double d6 = d2 - d4;
            double d7 = d3 - d5;
            int i13 = (i9 + i7) << 1;
            double[] dArr4 = FPREngine.fpr_gm_tab;
            double d8 = dArr4[i13];
            double d9 = -dArr4[i13 + 1];
            int i14 = i3 + i9;
            dArr2[i14] = ((d6 * d8) - (d7 * d9)) * 0.5d;
            dArr2[i14 + i8] = ((d7 * d8) + (d6 * d9)) * 0.5d;
        }
    }

    public static void poly_sub(double[] dArr, int i2, double[] dArr2, int i3, int i4) {
        int i5 = 1 << i4;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = i2 + i6;
            dArr[i7] = dArr[i7] - dArr2[i3 + i6];
        }
    }
}
