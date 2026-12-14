package org.bouncycastle.pqc.math.ntru;

import org.bouncycastle.pqc.math.ntru.parameters.NTRUParameterSet;

/* JADX INFO: loaded from: classes21.dex */
public abstract class Polynomial {
    public short[] coeffs;
    protected NTRUParameterSet params;

    public Polynomial(NTRUParameterSet nTRUParameterSet) {
        this.coeffs = new short[nTRUParameterSet.n()];
        this.params = nTRUParameterSet;
    }

    public static short bothNegativeMask(short s2, short s3) {
        return (short) ((s2 & s3) >>> 15);
    }

    public static byte mod3(byte b2) {
        return (byte) ((b2 & 255) % 3);
    }

    public static short mod3(short s2) {
        return (short) ((s2 & 65535) % 3);
    }

    public static int modQ(int i2, int i3) {
        return i2 % i3;
    }

    private void r2InvToRqInv(Polynomial polynomial, Polynomial polynomial2, Polynomial polynomial3, Polynomial polynomial4, Polynomial polynomial5) {
        int length = this.coeffs.length;
        for (int i2 = 0; i2 < length; i2++) {
            polynomial3.coeffs[i2] = (short) (-polynomial2.coeffs[i2]);
        }
        for (int i3 = 0; i3 < length; i3++) {
            this.coeffs[i3] = polynomial.coeffs[i3];
        }
        polynomial4.rqMul(this, polynomial3);
        short[] sArr = polynomial4.coeffs;
        sArr[0] = (short) (sArr[0] + 2);
        polynomial5.rqMul(polynomial4, this);
        polynomial4.rqMul(polynomial5, polynomial3);
        short[] sArr2 = polynomial4.coeffs;
        sArr2[0] = (short) (sArr2[0] + 2);
        rqMul(polynomial4, polynomial5);
        polynomial4.rqMul(this, polynomial3);
        short[] sArr3 = polynomial4.coeffs;
        sArr3[0] = (short) (sArr3[0] + 2);
        polynomial5.rqMul(polynomial4, this);
        polynomial4.rqMul(polynomial5, polynomial3);
        short[] sArr4 = polynomial4.coeffs;
        sArr4[0] = (short) (sArr4[0] + 2);
        rqMul(polynomial4, polynomial5);
    }

    public abstract void lift(Polynomial polynomial);

    public void mod3PhiN() {
        int iN = this.params.n();
        for (int i2 = 0; i2 < iN; i2++) {
            short[] sArr = this.coeffs;
            sArr[i2] = mod3((short) ((sArr[iN - 1] * 2) + sArr[i2]));
        }
    }

    public void modQPhiN() {
        int iN = this.params.n();
        for (int i2 = 0; i2 < iN; i2++) {
            short[] sArr = this.coeffs;
            sArr[i2] = (short) (sArr[i2] - sArr[iN - 1]);
        }
    }

    public void r2Inv(Polynomial polynomial) {
        r2Inv(polynomial, this.params.createPolynomial(), this.params.createPolynomial(), this.params.createPolynomial(), this.params.createPolynomial());
    }

    public void r2Inv(Polynomial polynomial, Polynomial polynomial2, Polynomial polynomial3, Polynomial polynomial4, Polynomial polynomial5) {
        int i2;
        int length = this.coeffs.length;
        short s2 = 0;
        polynomial5.coeffs[0] = 1;
        for (int i3 = 0; i3 < length; i3++) {
            polynomial2.coeffs[i3] = 1;
        }
        int i4 = 0;
        while (true) {
            i2 = length - 1;
            if (i4 >= i2) {
                break;
            }
            short[] sArr = polynomial.coeffs;
            polynomial3.coeffs[(length - 2) - i4] = (short) ((sArr[i2] ^ sArr[i4]) & 1);
            i4++;
        }
        polynomial3.coeffs[i2] = 0;
        int i5 = 0;
        short s3 = 1;
        for (short s4 = 1; i5 < (i2 * 2) - s4; s4 = 1) {
            for (int i6 = i2; i6 > 0; i6--) {
                short[] sArr2 = polynomial4.coeffs;
                sArr2[i6] = sArr2[i6 - 1];
            }
            polynomial4.coeffs[s2] = s2;
            short s5 = polynomial3.coeffs[s2];
            short s6 = (short) (polynomial2.coeffs[s2] & s5);
            int i7 = -s3;
            short sBothNegativeMask = bothNegativeMask((short) i7, (short) (-s5));
            s3 = (short) (((short) (s3 ^ ((i7 ^ s3) & sBothNegativeMask))) + s4);
            int i8 = s2;
            short s7 = s2;
            while (i8 < length) {
                short[] sArr3 = polynomial2.coeffs;
                short s8 = sArr3[i8];
                short s9 = s7;
                short[] sArr4 = polynomial3.coeffs;
                short s10 = (short) (sBothNegativeMask & (s8 ^ sArr4[i8]));
                sArr3[i8] = (short) (s8 ^ s10);
                sArr4[i8] = (short) (s10 ^ sArr4[i8]);
                short[] sArr5 = polynomial4.coeffs;
                short s11 = sArr5[i8];
                short[] sArr6 = polynomial5.coeffs;
                short s12 = (short) ((sArr6[i8] ^ s11) & sBothNegativeMask);
                sArr5[i8] = (short) (s11 ^ s12);
                sArr6[i8] = (short) (sArr6[i8] ^ s12);
                i8++;
                s7 = s9 == true ? 1 : 0;
            }
            short s13 = s7;
            for (int i9 = s7; i9 < length; i9++) {
                short[] sArr7 = polynomial3.coeffs;
                sArr7[i9] = (short) (sArr7[i9] ^ (polynomial2.coeffs[i9] & s6));
            }
            for (int i10 = s13; i10 < length; i10++) {
                short[] sArr8 = polynomial5.coeffs;
                sArr8[i10] = (short) (sArr8[i10] ^ (polynomial4.coeffs[i10] & s6));
            }
            int i11 = s13;
            while (i11 < i2) {
                short[] sArr9 = polynomial3.coeffs;
                int i12 = i11 + 1;
                sArr9[i11] = sArr9[i12];
                i11 = i12;
            }
            polynomial3.coeffs[i2] = s13;
            i5++;
            s2 = s13;
        }
        short s14 = s2;
        for (int i13 = s14; i13 < i2; i13++) {
            this.coeffs[i13] = polynomial4.coeffs[(length - 2) - i13];
        }
        this.coeffs[i2] = s14;
    }

    public void rqInv(Polynomial polynomial) {
        rqInv(polynomial, this.params.createPolynomial(), this.params.createPolynomial(), this.params.createPolynomial(), this.params.createPolynomial());
    }

    public void rqInv(Polynomial polynomial, Polynomial polynomial2, Polynomial polynomial3, Polynomial polynomial4, Polynomial polynomial5) {
        polynomial2.r2Inv(polynomial);
        r2InvToRqInv(polynomial2, polynomial, polynomial3, polynomial4, polynomial5);
    }

    public void rqMul(Polynomial polynomial, Polynomial polynomial2) {
        int i2;
        int length = this.coeffs.length;
        int i3 = 0;
        while (i3 < length) {
            this.coeffs[i3] = 0;
            for (int i4 = 1; i4 < length - i3; i4++) {
                short[] sArr = this.coeffs;
                sArr[i3] = (short) ((polynomial.coeffs[i3 + i4] * polynomial2.coeffs[length - i4]) + sArr[i3]);
            }
            int i5 = 0;
            while (true) {
                i2 = i3 + 1;
                if (i5 < i2) {
                    short[] sArr2 = this.coeffs;
                    sArr2[i3] = (short) ((polynomial.coeffs[i3 - i5] * polynomial2.coeffs[i5]) + sArr2[i3]);
                    i5++;
                }
            }
            i3 = i2;
        }
    }

    public void rqSumZeroFromBytes(byte[] bArr) {
        int length = this.coeffs.length;
        sqFromBytes(bArr);
        int i2 = length - 1;
        this.coeffs[i2] = 0;
        for (int i3 = 0; i3 < this.params.packDegree(); i3++) {
            short[] sArr = this.coeffs;
            sArr[i2] = (short) (sArr[i2] - sArr[i3]);
        }
    }

    public byte[] rqSumZeroToBytes(int i2) {
        return sqToBytes(i2);
    }

    public void rqToS3(Polynomial polynomial) {
        int length = this.coeffs.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.coeffs[i2] = (short) modQ(polynomial.coeffs[i2] & 65535, this.params.q());
            short sLogQ = (short) (this.coeffs[i2] >>> (this.params.logQ() - 1));
            short[] sArr = this.coeffs;
            sArr[i2] = (short) (sArr[i2] + (sLogQ << (1 - (this.params.logQ() & 1))));
        }
        mod3PhiN();
    }

    public void s3FromBytes(byte[] bArr) {
        int length = this.coeffs.length;
        for (int i2 = 0; i2 < this.params.packDegree() / 5; i2++) {
            byte b2 = bArr[i2];
            short[] sArr = this.coeffs;
            int i3 = i2 * 5;
            sArr[i3] = b2;
            int i4 = b2 & 255;
            sArr[i3 + 1] = (short) ((i4 * 171) >>> 9);
            sArr[i3 + 2] = (short) ((i4 * 57) >>> 9);
            sArr[i3 + 3] = (short) ((i4 * 19) >>> 9);
            sArr[i3 + 4] = (short) ((i4 * 203) >>> 14);
        }
        if (this.params.packDegree() > (this.params.packDegree() / 5) * 5) {
            int iPackDegree = this.params.packDegree() / 5;
            byte b3 = bArr[iPackDegree];
            int i5 = 0;
            while (true) {
                int i6 = (iPackDegree * 5) + i5;
                if (i6 >= this.params.packDegree()) {
                    break;
                }
                this.coeffs[i6] = b3;
                b3 = (byte) (((b3 & 255) * 171) >> 9);
                i5++;
            }
        }
        this.coeffs[length - 1] = 0;
        mod3PhiN();
    }

    public void s3Inv(Polynomial polynomial) {
        s3Inv(polynomial, this.params.createPolynomial(), this.params.createPolynomial(), this.params.createPolynomial(), this.params.createPolynomial());
    }

    public void s3Inv(Polynomial polynomial, Polynomial polynomial2, Polynomial polynomial3, Polynomial polynomial4, Polynomial polynomial5) {
        int i2;
        int length = this.coeffs.length;
        short s2 = 0;
        polynomial5.coeffs[0] = 1;
        for (int i3 = 0; i3 < length; i3++) {
            polynomial2.coeffs[i3] = 1;
        }
        int i4 = 0;
        while (true) {
            i2 = length - 1;
            if (i4 >= i2) {
                break;
            }
            short[] sArr = polynomial.coeffs;
            polynomial3.coeffs[(length - 2) - i4] = mod3((short) (((sArr[i2] & 3) * 2) + (sArr[i4] & 3)));
            i4++;
        }
        polynomial3.coeffs[i2] = 0;
        int i5 = 0;
        short s3 = 1;
        for (short s4 = 1; i5 < (i2 * 2) - s4; s4 = 1) {
            for (int i6 = i2; i6 > 0; i6--) {
                short[] sArr2 = polynomial4.coeffs;
                sArr2[i6] = sArr2[i6 - 1];
            }
            polynomial4.coeffs[s2] = s2;
            short sMod3 = mod3((byte) (polynomial3.coeffs[s2] * 2 * polynomial2.coeffs[s2]));
            int i7 = -s3;
            short sBothNegativeMask = bothNegativeMask((short) i7, (short) (-polynomial3.coeffs[s2]));
            s3 = (short) (((short) (s3 ^ ((i7 ^ s3) & sBothNegativeMask))) + s4);
            int i8 = s2;
            short s5 = s2;
            while (i8 < length) {
                short[] sArr3 = polynomial2.coeffs;
                short s6 = sArr3[i8];
                short s7 = s5;
                short[] sArr4 = polynomial3.coeffs;
                short s8 = (short) (sBothNegativeMask & (s6 ^ sArr4[i8]));
                sArr3[i8] = (short) (s6 ^ s8);
                sArr4[i8] = (short) (s8 ^ sArr4[i8]);
                short[] sArr5 = polynomial4.coeffs;
                short s9 = sArr5[i8];
                short[] sArr6 = polynomial5.coeffs;
                short s10 = (short) ((sArr6[i8] ^ s9) & sBothNegativeMask);
                sArr5[i8] = (short) (s9 ^ s10);
                sArr6[i8] = (short) (sArr6[i8] ^ s10);
                i8++;
                s5 = s7 == true ? 1 : 0;
            }
            short s11 = s5;
            for (int i9 = s5; i9 < length; i9++) {
                short[] sArr7 = polynomial3.coeffs;
                sArr7[i9] = mod3((byte) ((polynomial2.coeffs[i9] * sMod3) + sArr7[i9]));
            }
            for (int i10 = s11; i10 < length; i10++) {
                short[] sArr8 = polynomial5.coeffs;
                sArr8[i10] = mod3((byte) ((polynomial4.coeffs[i10] * sMod3) + sArr8[i10]));
            }
            int i11 = s11;
            while (i11 < i2) {
                short[] sArr9 = polynomial3.coeffs;
                int i12 = i11 + 1;
                sArr9[i11] = sArr9[i12];
                i11 = i12;
            }
            polynomial3.coeffs[i2] = s11;
            i5++;
            s2 = s11;
        }
        short s12 = s2;
        short s13 = polynomial2.coeffs[s12];
        for (int i13 = s12; i13 < i2; i13++) {
            this.coeffs[i13] = mod3((byte) (polynomial4.coeffs[(length - 2) - i13] * s13));
        }
        this.coeffs[i2] = s12;
    }

    public void s3Mul(Polynomial polynomial, Polynomial polynomial2) {
        rqMul(polynomial, polynomial2);
        mod3PhiN();
    }

    public void s3ToBytes(byte[] bArr, int i2) {
        int iPackDegree = this.params.packDegree();
        int i3 = iPackDegree - 5;
        int i4 = 0;
        while (i4 <= i3) {
            short[] sArr = this.coeffs;
            int i5 = sArr[i4] & 255;
            int i6 = (sArr[i4 + 1] & 255) * 3;
            int i7 = (sArr[i4 + 2] & 255) * 9;
            bArr[i2] = (byte) (i5 + i6 + i7 + ((sArr[i4 + 3] & 255) * 27) + ((sArr[i4 + 4] & 255) * 81));
            i4 += 5;
            i2++;
        }
        if (i4 >= iPackDegree) {
            return;
        }
        int i8 = iPackDegree - 1;
        int i9 = this.coeffs[i8] & 255;
        while (true) {
            i8--;
            if (i8 < i4) {
                bArr[i2] = (byte) i9;
                return;
            }
            i9 = (i9 * 3) + (this.coeffs[i8] & 255);
        }
    }

    public byte[] s3ToBytes(int i2) {
        byte[] bArr = new byte[i2];
        s3ToBytes(bArr, 0);
        return bArr;
    }

    public abstract void sqFromBytes(byte[] bArr);

    public void sqMul(Polynomial polynomial, Polynomial polynomial2) {
        rqMul(polynomial, polynomial2);
        modQPhiN();
    }

    public abstract byte[] sqToBytes(int i2);

    public void trinaryZqToZ3() {
        int length = this.coeffs.length;
        for (int i2 = 0; i2 < length; i2++) {
            short[] sArr = this.coeffs;
            sArr[i2] = (short) modQ(sArr[i2] & 65535, this.params.q());
            short[] sArr2 = this.coeffs;
            short s2 = sArr2[i2];
            sArr2[i2] = (short) ((s2 ^ (s2 >>> (this.params.logQ() - 1))) & 3);
        }
    }

    public void z3ToZq() {
        int length = this.coeffs.length;
        for (int i2 = 0; i2 < length; i2++) {
            short[] sArr = this.coeffs;
            short s2 = sArr[i2];
            sArr[i2] = (short) (s2 | ((-(s2 >>> 1)) & (this.params.q() - 1)));
        }
    }
}
