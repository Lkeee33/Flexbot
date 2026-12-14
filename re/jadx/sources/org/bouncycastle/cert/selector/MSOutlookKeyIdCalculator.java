package org.bouncycastle.cert.selector;

import a.a$$ExternalSyntheticOutline0;
import com.google.common.base.Ascii;
import java.io.IOException;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes20.dex */
class MSOutlookKeyIdCalculator {

    public static abstract class GeneralDigest {
        private static final int BYTE_LENGTH = 64;
        private long byteCount;
        private byte[] xBuf;
        private int xBufOff;

        public GeneralDigest() {
            this.xBuf = new byte[4];
            this.xBufOff = 0;
        }

        public GeneralDigest(GeneralDigest generalDigest) {
            this.xBuf = new byte[generalDigest.xBuf.length];
            copyIn(generalDigest);
        }

        public void copyIn(GeneralDigest generalDigest) {
            byte[] bArr = generalDigest.xBuf;
            System.arraycopy(bArr, 0, this.xBuf, 0, bArr.length);
            this.xBufOff = generalDigest.xBufOff;
            this.byteCount = generalDigest.byteCount;
        }

        public void finish() {
            long j2 = this.byteCount << 3;
            byte b2 = -128;
            while (true) {
                update(b2);
                if (this.xBufOff == 0) {
                    processLength(j2);
                    processBlock();
                    return;
                }
                b2 = 0;
            }
        }

        public abstract void processBlock();

        public abstract void processLength(long j2);

        public abstract void processWord(byte[] bArr, int i2);

        public void reset() {
            this.byteCount = 0L;
            this.xBufOff = 0;
            int i2 = 0;
            while (true) {
                byte[] bArr = this.xBuf;
                if (i2 >= bArr.length) {
                    return;
                }
                bArr[i2] = 0;
                i2++;
            }
        }

        public void update(byte b2) {
            byte[] bArr = this.xBuf;
            int i2 = this.xBufOff;
            int i3 = i2 + 1;
            this.xBufOff = i3;
            bArr[i2] = b2;
            if (i3 == bArr.length) {
                processWord(bArr, 0);
                this.xBufOff = 0;
            }
            this.byteCount++;
        }

        public void update(byte[] bArr, int i2, int i3) {
            while (this.xBufOff != 0 && i3 > 0) {
                update(bArr[i2]);
                i2++;
                i3--;
            }
            while (i3 > this.xBuf.length) {
                processWord(bArr, i2);
                byte[] bArr2 = this.xBuf;
                i2 += bArr2.length;
                i3 -= bArr2.length;
                this.byteCount += (long) bArr2.length;
            }
            while (i3 > 0) {
                update(bArr[i2]);
                i2++;
                i3--;
            }
        }
    }

    public static class SHA1Digest extends GeneralDigest {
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
        private int[] X = new int[80];
        private int xOff;

        public SHA1Digest() {
            reset();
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

        public String getAlgorithmName() {
            return McElieceCCA2KeyGenParameterSpec.SHA1;
        }

        public int getDigestSize() {
            return 20;
        }

        @Override // org.bouncycastle.cert.selector.MSOutlookKeyIdCalculator.GeneralDigest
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

        @Override // org.bouncycastle.cert.selector.MSOutlookKeyIdCalculator.GeneralDigest
        public void processLength(long j2) {
            if (this.xOff > 14) {
                processBlock();
            }
            int[] iArr = this.X;
            iArr[14] = (int) (j2 >>> 32);
            iArr[15] = (int) j2;
        }

        @Override // org.bouncycastle.cert.selector.MSOutlookKeyIdCalculator.GeneralDigest
        public void processWord(byte[] bArr, int i2) {
            int i3 = (bArr[i2 + 3] & 255) | (bArr[i2] << Ascii.CAN) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
            int[] iArr = this.X;
            int i4 = this.xOff;
            iArr[i4] = i3;
            int i5 = i4 + 1;
            this.xOff = i5;
            if (i5 == 16) {
                processBlock();
            }
        }

        @Override // org.bouncycastle.cert.selector.MSOutlookKeyIdCalculator.GeneralDigest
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
    }

    public static byte[] calculateKeyId(SubjectPublicKeyInfo subjectPublicKeyInfo) {
        SHA1Digest sHA1Digest = new SHA1Digest();
        byte[] bArr = new byte[sHA1Digest.getDigestSize()];
        try {
            byte[] encoded = subjectPublicKeyInfo.getEncoded(ASN1Encoding.DER);
            sHA1Digest.update(encoded, 0, encoded.length);
            sHA1Digest.doFinal(bArr, 0);
            return bArr;
        } catch (IOException unused) {
            return new byte[0];
        }
    }
}
