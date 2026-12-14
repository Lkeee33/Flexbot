package org.bouncycastle.pqc.math.ntru;

import a.a$$ExternalSyntheticOutline0;
import org.bouncycastle.pqc.math.ntru.parameters.NTRUHRSSParameterSet;

/* JADX INFO: loaded from: classes21.dex */
public class HRSSPolynomial extends Polynomial {
    public HRSSPolynomial(NTRUHRSSParameterSet nTRUHRSSParameterSet) {
        super(nTRUHRSSParameterSet);
    }

    @Override // org.bouncycastle.pqc.math.ntru.Polynomial
    public void lift(Polynomial polynomial) {
        int length = this.coeffs.length;
        Polynomial polynomialCreatePolynomial = this.params.createPolynomial();
        short s2 = (short) (3 - (length % 3));
        short[] sArr = polynomialCreatePolynomial.coeffs;
        short[] sArr2 = polynomial.coeffs;
        int i2 = 0;
        int i3 = 2 - s2;
        int i4 = sArr2[0] * i3;
        short s3 = sArr2[1];
        short s4 = sArr2[2];
        sArr[0] = (short) ((s4 * s2) + i4);
        sArr[1] = (short) (s3 * i3);
        sArr[2] = (short) (s4 * i3);
        short s5 = 0;
        for (int i5 = 3; i5 < length; i5++) {
            short[] sArr3 = polynomialCreatePolynomial.coeffs;
            short s6 = sArr3[0];
            short[] sArr4 = polynomial.coeffs;
            sArr3[0] = (short) ((((s2 * 2) + s5) * sArr4[i5]) + s6);
            int i6 = s5 + s2;
            sArr3[1] = (short) ((sArr4[i5] * i6) + sArr3[1]);
            sArr3[2] = (short) ((sArr4[i5] * s5) + sArr3[2]);
            s5 = (short) (i6 % 3);
        }
        short[] sArr5 = polynomialCreatePolynomial.coeffs;
        short s7 = sArr5[1];
        short[] sArr6 = polynomial.coeffs;
        short s8 = sArr6[0];
        int i7 = s2 + s5;
        sArr5[1] = (short) ((s8 * i7) + s7);
        short s9 = (short) ((s8 * s5) + sArr5[2]);
        sArr5[2] = s9;
        sArr5[2] = (short) ((sArr6[1] * i7) + s9);
        for (int i8 = 3; i8 < length; i8++) {
            short[] sArr7 = polynomialCreatePolynomial.coeffs;
            short s10 = sArr7[i8 - 3];
            short[] sArr8 = polynomial.coeffs;
            sArr7[i8] = (short) a$$ExternalSyntheticOutline0.m$1(sArr8[i8] + sArr8[i8 - 1], sArr8[i8 - 2], 2, s10);
        }
        polynomialCreatePolynomial.mod3PhiN();
        polynomialCreatePolynomial.z3ToZq();
        this.coeffs[0] = (short) (-polynomialCreatePolynomial.coeffs[0]);
        while (i2 < length - 1) {
            short[] sArr9 = this.coeffs;
            int i9 = i2 + 1;
            short[] sArr10 = polynomialCreatePolynomial.coeffs;
            sArr9[i9] = (short) (sArr10[i2] - sArr10[i9]);
            i2 = i9;
        }
    }

    @Override // org.bouncycastle.pqc.math.ntru.Polynomial
    public void sqFromBytes(byte[] bArr) {
        int i2 = 0;
        while (i2 < this.params.packDegree() / 8) {
            short[] sArr = this.coeffs;
            int i3 = i2 * 8;
            int i4 = i2 * 13;
            int i5 = bArr[i4] & 255;
            byte b2 = bArr[i4 + 1];
            sArr[i3] = (short) (i5 | ((((short) (b2 & 255)) & 31) << 8));
            int i6 = ((b2 & 255) >>> 5) | (((short) (bArr[i4 + 2] & 255)) << 3);
            byte b3 = bArr[i4 + 3];
            sArr[i3 + 1] = (short) (i6 | ((((short) (b3 & 255)) & 3) << 11));
            int i7 = (b3 & 255) >>> 2;
            byte b4 = bArr[i4 + 4];
            sArr[i3 + 2] = (short) (i7 | ((((short) (b4 & 255)) & 127) << 6));
            int i8 = ((b4 & 255) >>> 7) | (((short) (bArr[i4 + 5] & 255)) << 1);
            byte b5 = bArr[i4 + 6];
            sArr[i3 + 3] = (short) (i8 | ((((short) (b5 & 255)) & 15) << 9));
            int i9 = (((short) (bArr[i4 + 7] & 255)) << 4) | ((b5 & 255) >>> 4);
            byte b6 = bArr[i4 + 8];
            sArr[i3 + 4] = (short) (i9 | ((((short) (b6 & 255)) & 1) << 12));
            int i10 = (b6 & 255) >>> 1;
            byte b7 = bArr[i4 + 9];
            sArr[i3 + 5] = (short) (i10 | ((((short) (b7 & 255)) & 63) << 7));
            int i11 = (((short) (bArr[i4 + 10] & 255)) << 2) | ((b7 & 255) >>> 6);
            byte b8 = bArr[i4 + 11];
            sArr[i3 + 6] = (short) (i11 | ((((short) (b8 & 255)) & 7) << 10));
            sArr[i3 + 7] = (short) (((b8 & 255) >>> 3) | (((short) (bArr[i4 + 12] & 255)) << 5));
            i2++;
        }
        int iPackDegree = this.params.packDegree() & 7;
        if (iPackDegree == 2) {
            short[] sArr2 = this.coeffs;
            int i12 = i2 * 8;
            int i13 = i2 * 13;
            int i14 = bArr[i13] & 255;
            byte b9 = bArr[i13 + 1];
            sArr2[i12] = (short) (i14 | ((((short) (b9 & 255)) & 31) << 8));
            sArr2[i12 + 1] = (short) (((((short) (bArr[i13 + 3] & 255)) & 3) << 11) | ((b9 & 255) >>> 5) | (((short) (bArr[i13 + 2] & 255)) << 3));
        } else if (iPackDegree == 4) {
            short[] sArr3 = this.coeffs;
            int i15 = i2 * 8;
            int i16 = i2 * 13;
            int i17 = bArr[i16] & 255;
            byte b10 = bArr[i16 + 1];
            sArr3[i15] = (short) (i17 | ((((short) (b10 & 255)) & 31) << 8));
            int i18 = ((b10 & 255) >>> 5) | (((short) (bArr[i16 + 2] & 255)) << 3);
            byte b11 = bArr[i16 + 3];
            sArr3[i15 + 1] = (short) (i18 | ((((short) (b11 & 255)) & 3) << 11));
            byte b12 = bArr[i16 + 4];
            sArr3[i15 + 2] = (short) (((b11 & 255) >>> 2) | ((((short) (b12 & 255)) & 127) << 6));
            sArr3[i15 + 3] = (short) (((((short) (bArr[i16 + 6] & 255)) & 15) << 9) | ((b12 & 255) >>> 7) | (((short) (bArr[i16 + 5] & 255)) << 1));
        }
        this.coeffs[this.params.n() - 1] = 0;
    }

    @Override // org.bouncycastle.pqc.math.ntru.Polynomial
    public byte[] sqToBytes(int i2) {
        byte[] bArr = new byte[i2];
        short[] sArr = new short[8];
        int i3 = 0;
        while (i3 < this.params.packDegree() / 8) {
            for (int i4 = 0; i4 < 8; i4++) {
                sArr[i4] = (short) Polynomial.modQ(this.coeffs[(i3 * 8) + i4] & 65535, this.params.q());
            }
            int i5 = i3 * 13;
            short s2 = sArr[0];
            bArr[i5] = (byte) (s2 & 255);
            short s3 = sArr[1];
            bArr[i5 + 1] = (byte) ((s2 >>> 8) | ((s3 & 7) << 5));
            bArr[i5 + 2] = (byte) ((s3 >>> 3) & 255);
            int i6 = s3 >>> 11;
            short s4 = sArr[2];
            bArr[i5 + 3] = (byte) (i6 | ((s4 & 63) << 2));
            short s5 = sArr[3];
            bArr[i5 + 4] = (byte) ((s4 >>> 6) | ((s5 & 1) << 7));
            bArr[i5 + 5] = (byte) ((s5 >>> 1) & 255);
            int i7 = s5 >>> 9;
            short s6 = sArr[4];
            bArr[i5 + 6] = (byte) (i7 | ((s6 & 15) << 4));
            bArr[i5 + 7] = (byte) ((s6 >>> 4) & 255);
            short s7 = sArr[5];
            bArr[i5 + 8] = (byte) ((s6 >>> 12) | ((s7 & 127) << 1));
            int i8 = s7 >>> 7;
            short s8 = sArr[6];
            bArr[i5 + 9] = (byte) (i8 | ((s8 & 3) << 6));
            bArr[i5 + 10] = (byte) ((s8 >>> 2) & 255);
            short s9 = sArr[7];
            bArr[i5 + 11] = (byte) ((s8 >>> 10) | ((s9 & 31) << 3));
            bArr[i5 + 12] = (byte) (s9 >>> 5);
            i3++;
        }
        int i9 = 0;
        while (true) {
            int i10 = i3 * 8;
            if (i9 >= this.params.packDegree() - i10) {
                break;
            }
            sArr[i9] = (short) Polynomial.modQ(this.coeffs[i10 + i9] & 65535, this.params.q());
            i9++;
        }
        while (i9 < 8) {
            sArr[i9] = 0;
            i9++;
        }
        int iPackDegree = this.params.packDegree() - ((this.params.packDegree() / 8) * 8);
        if (iPackDegree != 2) {
            if (iPackDegree != 4) {
                return bArr;
            }
            int i11 = i3 * 13;
            short s10 = sArr[0];
            bArr[i11] = (byte) (s10 & 255);
            short s11 = sArr[1];
            bArr[i11 + 1] = (byte) ((s10 >>> 8) | ((s11 & 7) << 5));
            bArr[i11 + 2] = (byte) ((s11 >>> 3) & 255);
            int i12 = s11 >>> 11;
            short s12 = sArr[2];
            bArr[i11 + 3] = (byte) (i12 | ((s12 & 63) << 2));
            int i13 = s12 >>> 6;
            short s13 = sArr[3];
            bArr[i11 + 4] = (byte) (i13 | ((s13 & 1) << 7));
            bArr[i11 + 5] = (byte) ((s13 >>> 1) & 255);
            bArr[i11 + 6] = (byte) ((s13 >>> 9) | ((sArr[4] & 15) << 4));
        }
        int i14 = i3 * 13;
        short s14 = sArr[0];
        bArr[i14] = (byte) (s14 & 255);
        short s15 = sArr[1];
        bArr[i14 + 1] = (byte) ((s14 >>> 8) | ((s15 & 7) << 5));
        bArr[i14 + 2] = (byte) ((s15 >>> 3) & 255);
        bArr[i14 + 3] = (byte) ((s15 >>> 11) | ((sArr[2] & 63) << 2));
        return bArr;
    }
}
