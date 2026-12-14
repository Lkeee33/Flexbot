package org.bouncycastle.crypto.digests;

import a.a$$ExternalSyntheticOutline0;
import org.bouncycastle.crypto.CryptoServiceProperties;
import org.bouncycastle.crypto.CryptoServicePurpose;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes28.dex */
public class SHA1Digest extends GeneralDigest implements EncodableDigest {
    private static final int DIGEST_LENGTH = 20;
    private static final int Y1 = 1518500249;
    private static final int Y2 = 1859775393;
    private static final int Y3 = -1894007588;
    private static final int Y4 = -899497514;
    private int H1;
    private int H2;
    private int H3;
    private int H4;
    private int H5;
    private int[] X;
    private int xOff;

    public SHA1Digest() {
        this(CryptoServicePurpose.ANY);
    }

    public SHA1Digest(CryptoServicePurpose cryptoServicePurpose) {
        super(cryptoServicePurpose);
        this.X = new int[80];
        CryptoServicesRegistrar.checkConstraints(cryptoServiceProperties());
        reset();
    }

    public SHA1Digest(SHA1Digest sHA1Digest) {
        super(sHA1Digest);
        this.X = new int[80];
        CryptoServicesRegistrar.checkConstraints(cryptoServiceProperties());
        copyIn(sHA1Digest);
    }

    public SHA1Digest(byte[] bArr) {
        super(bArr);
        this.X = new int[80];
        CryptoServicesRegistrar.checkConstraints(cryptoServiceProperties());
        this.H1 = Pack.bigEndianToInt(bArr, 16);
        this.H2 = Pack.bigEndianToInt(bArr, 20);
        this.H3 = Pack.bigEndianToInt(bArr, 24);
        this.H4 = Pack.bigEndianToInt(bArr, 28);
        this.H5 = Pack.bigEndianToInt(bArr, 32);
        this.xOff = Pack.bigEndianToInt(bArr, 36);
        for (int i2 = 0; i2 != this.xOff; i2++) {
            this.X[i2] = Pack.bigEndianToInt(bArr, (i2 * 4) + 40);
        }
    }

    private void copyIn(SHA1Digest sHA1Digest) {
        this.H1 = sHA1Digest.H1;
        this.H2 = sHA1Digest.H2;
        this.H3 = sHA1Digest.H3;
        this.H4 = sHA1Digest.H4;
        this.H5 = sHA1Digest.H5;
        int[] iArr = sHA1Digest.X;
        System.arraycopy(iArr, 0, this.X, 0, iArr.length);
        this.xOff = sHA1Digest.xOff;
    }

    private int f(int i2, int i3, int i4) {
        return (i2 & i3) | ((~i2) & i4);
    }

    private int g(int i2, int i3, int i4) {
        return ((i3 | i4) & i2) | (i3 & i4);
    }

    private int h(int i2, int i3, int i4) {
        return (i2 ^ i3) ^ i4;
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new SHA1Digest(this);
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public CryptoServiceProperties cryptoServiceProperties() {
        return Utils.getDefaultProperties(this, 128, this.purpose);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i2) {
        finish();
        Pack.intToBigEndian(this.H1, bArr, i2);
        Pack.intToBigEndian(this.H2, bArr, i2 + 4);
        Pack.intToBigEndian(this.H3, bArr, i2 + 8);
        Pack.intToBigEndian(this.H4, bArr, i2 + 12);
        Pack.intToBigEndian(this.H5, bArr, i2 + 16);
        reset();
        return 20;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return McElieceCCA2KeyGenParameterSpec.SHA1;
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 20;
    }

    @Override // org.bouncycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
        int i2 = this.xOff * 4;
        byte[] bArr = new byte[i2 + 41];
        super.populateState(bArr);
        Pack.intToBigEndian(this.H1, bArr, 16);
        Pack.intToBigEndian(this.H2, bArr, 20);
        Pack.intToBigEndian(this.H3, bArr, 24);
        Pack.intToBigEndian(this.H4, bArr, 28);
        Pack.intToBigEndian(this.H5, bArr, 32);
        Pack.intToBigEndian(this.xOff, bArr, 36);
        for (int i3 = 0; i3 != this.xOff; i3++) {
            Pack.intToBigEndian(this.X[i3], bArr, (i3 * 4) + 40);
        }
        bArr[i2 + 40] = (byte) this.purpose.ordinal();
        return bArr;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processBlock() {
        for (int i2 = 16; i2 < 80; i2++) {
            int[] iArr = this.X;
            int i3 = ((iArr[i2 - 3] ^ iArr[i2 - 8]) ^ iArr[i2 - 14]) ^ iArr[i2 - 16];
            iArr[i2] = (i3 >>> 31) | (i3 << 1);
        }
        int iM = this.H1;
        int iM2 = this.H2;
        int i4 = this.H3;
        int i5 = this.H4;
        int i6 = this.H5;
        int i7 = 0;
        for (int i8 = 0; i8 < 4; i8++) {
            int iM3 = a$$ExternalSyntheticOutline0.m(((iM << 5) | (iM >>> 27)) + f(iM2, i4, i5), this.X[i7], Y1, i6);
            int i9 = (iM2 >>> 2) | (iM2 << 30);
            int iM4 = a$$ExternalSyntheticOutline0.m(((iM3 << 5) | (iM3 >>> 27)) + f(iM, i9, i4), this.X[i7 + 1], Y1, i5);
            int i10 = (iM >>> 2) | (iM << 30);
            int iM5 = a$$ExternalSyntheticOutline0.m(((iM4 << 5) | (iM4 >>> 27)) + f(iM3, i10, i9), this.X[i7 + 2], Y1, i4);
            i6 = (iM3 >>> 2) | (iM3 << 30);
            int i11 = i7 + 4;
            iM2 = a$$ExternalSyntheticOutline0.m(((iM5 << 5) | (iM5 >>> 27)) + f(iM4, i6, i10), this.X[i7 + 3], Y1, i9);
            i5 = (iM4 >>> 2) | (iM4 << 30);
            i7 += 5;
            iM = a$$ExternalSyntheticOutline0.m(((iM2 << 5) | (iM2 >>> 27)) + f(iM5, i5, i6), this.X[i11], Y1, i10);
            i4 = (iM5 >>> 2) | (iM5 << 30);
        }
        for (int i12 = 0; i12 < 4; i12++) {
            int iM6 = a$$ExternalSyntheticOutline0.m(((iM << 5) | (iM >>> 27)) + h(iM2, i4, i5), this.X[i7], Y2, i6);
            int i13 = (iM2 >>> 2) | (iM2 << 30);
            int iM7 = a$$ExternalSyntheticOutline0.m(((iM6 << 5) | (iM6 >>> 27)) + h(iM, i13, i4), this.X[i7 + 1], Y2, i5);
            int i14 = (iM >>> 2) | (iM << 30);
            int iM8 = a$$ExternalSyntheticOutline0.m(((iM7 << 5) | (iM7 >>> 27)) + h(iM6, i14, i13), this.X[i7 + 2], Y2, i4);
            i6 = (iM6 >>> 2) | (iM6 << 30);
            int i15 = i7 + 4;
            iM2 = a$$ExternalSyntheticOutline0.m(((iM8 << 5) | (iM8 >>> 27)) + h(iM7, i6, i14), this.X[i7 + 3], Y2, i13);
            i5 = (iM7 >>> 2) | (iM7 << 30);
            i7 += 5;
            iM = a$$ExternalSyntheticOutline0.m(((iM2 << 5) | (iM2 >>> 27)) + h(iM8, i5, i6), this.X[i15], Y2, i14);
            i4 = (iM8 >>> 2) | (iM8 << 30);
        }
        for (int i16 = 0; i16 < 4; i16++) {
            int iM9 = a$$ExternalSyntheticOutline0.m(((iM << 5) | (iM >>> 27)) + g(iM2, i4, i5), this.X[i7], Y3, i6);
            int i17 = (iM2 >>> 2) | (iM2 << 30);
            int iM10 = a$$ExternalSyntheticOutline0.m(((iM9 << 5) | (iM9 >>> 27)) + g(iM, i17, i4), this.X[i7 + 1], Y3, i5);
            int i18 = (iM >>> 2) | (iM << 30);
            int iM11 = a$$ExternalSyntheticOutline0.m(((iM10 << 5) | (iM10 >>> 27)) + g(iM9, i18, i17), this.X[i7 + 2], Y3, i4);
            i6 = (iM9 >>> 2) | (iM9 << 30);
            int i19 = i7 + 4;
            iM2 = a$$ExternalSyntheticOutline0.m(((iM11 << 5) | (iM11 >>> 27)) + g(iM10, i6, i18), this.X[i7 + 3], Y3, i17);
            i5 = (iM10 >>> 2) | (iM10 << 30);
            i7 += 5;
            iM = a$$ExternalSyntheticOutline0.m(((iM2 << 5) | (iM2 >>> 27)) + g(iM11, i5, i6), this.X[i19], Y3, i18);
            i4 = (iM11 >>> 2) | (iM11 << 30);
        }
        for (int i20 = 0; i20 <= 3; i20++) {
            int iM12 = a$$ExternalSyntheticOutline0.m(((iM << 5) | (iM >>> 27)) + h(iM2, i4, i5), this.X[i7], Y4, i6);
            int i21 = (iM2 >>> 2) | (iM2 << 30);
            int iM13 = a$$ExternalSyntheticOutline0.m(((iM12 << 5) | (iM12 >>> 27)) + h(iM, i21, i4), this.X[i7 + 1], Y4, i5);
            int i22 = (iM >>> 2) | (iM << 30);
            int iM14 = a$$ExternalSyntheticOutline0.m(((iM13 << 5) | (iM13 >>> 27)) + h(iM12, i22, i21), this.X[i7 + 2], Y4, i4);
            i6 = (iM12 >>> 2) | (iM12 << 30);
            int i23 = i7 + 4;
            iM2 = a$$ExternalSyntheticOutline0.m(((iM14 << 5) | (iM14 >>> 27)) + h(iM13, i6, i22), this.X[i7 + 3], Y4, i21);
            i5 = (iM13 >>> 2) | (iM13 << 30);
            i7 += 5;
            iM = a$$ExternalSyntheticOutline0.m(((iM2 << 5) | (iM2 >>> 27)) + h(iM14, i5, i6), this.X[i23], Y4, i22);
            i4 = (iM14 >>> 2) | (iM14 << 30);
        }
        this.H1 += iM;
        this.H2 += iM2;
        this.H3 += i4;
        this.H4 += i5;
        this.H5 += i6;
        this.xOff = 0;
        for (int i24 = 0; i24 < 16; i24++) {
            this.X[i24] = 0;
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processLength(long j2) {
        if (this.xOff > 14) {
            processBlock();
        }
        int[] iArr = this.X;
        iArr[14] = (int) (j2 >>> 32);
        iArr[15] = (int) j2;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processWord(byte[] bArr, int i2) {
        this.X[this.xOff] = Pack.bigEndianToInt(bArr, i2);
        int i3 = this.xOff + 1;
        this.xOff = i3;
        if (i3 == 16) {
            processBlock();
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest, org.bouncycastle.crypto.Digest
    public void reset() {
        super.reset();
        this.H1 = 1732584193;
        this.H2 = -271733879;
        this.H3 = -1732584194;
        this.H4 = 271733878;
        this.H5 = -1009589776;
        this.xOff = 0;
        int i2 = 0;
        while (true) {
            int[] iArr = this.X;
            if (i2 == iArr.length) {
                return;
            }
            iArr[i2] = 0;
            i2++;
        }
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        SHA1Digest sHA1Digest = (SHA1Digest) memoable;
        super.copyIn((GeneralDigest) sHA1Digest);
        copyIn(sHA1Digest);
    }
}
