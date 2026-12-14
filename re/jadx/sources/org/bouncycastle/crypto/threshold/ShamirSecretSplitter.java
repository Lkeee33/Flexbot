package org.bouncycastle.crypto.threshold;

import java.io.IOException;
import java.lang.reflect.Array;
import java.security.SecureRandom;
import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public class ShamirSecretSplitter implements SecretSplitter {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected int f9253l;
    private final Polynomial poly;
    protected SecureRandom random;

    public enum Algorithm {
        AES,
        RSA
    }

    public enum Mode {
        Native,
        Table
    }

    public ShamirSecretSplitter(Algorithm algorithm, Mode mode, int i2, SecureRandom secureRandom) {
        if (i2 < 0 || i2 > 65534) {
            throw new IllegalArgumentException("Invalid input: l ranges from 0 to 65534 (2^16-2) bytes.");
        }
        this.poly = Polynomial.newInstance(algorithm, mode);
        this.f9253l = i2;
        this.random = secureRandom;
    }

    private byte[][] initP(int i2, int i3) {
        if (i2 < 1 || i2 > 255) {
            throw new IllegalArgumentException("Invalid input: m must be less than 256 and positive.");
        }
        if (i3 < i2 || i3 > 255) {
            throw new IllegalArgumentException("Invalid input: n must be less than 256 and greater than or equal to n.");
        }
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i3, i2);
        for (int i4 = 0; i4 < i3; i4++) {
            for (int i5 = 0; i5 < i2; i5++) {
                bArr[i4][i5] = this.poly.gfPow((byte) (i4 + 1), (byte) i5);
            }
        }
        return bArr;
    }

    @Override // org.bouncycastle.crypto.threshold.SecretSplitter
    public ShamirSplitSecret resplit(byte[] bArr, int i2, int i3) {
        byte[][] bArrInitP = initP(i2, i3);
        int i4 = 0;
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i2, this.f9253l);
        ShamirSplitSecretShare[] shamirSplitSecretShareArr = new ShamirSplitSecretShare[this.f9253l];
        bArr2[0] = Arrays.clone(bArr);
        for (int i5 = 1; i5 < i2; i5++) {
            this.random.nextBytes(bArr2[i5]);
        }
        while (i4 < bArrInitP.length) {
            int i6 = i4 + 1;
            shamirSplitSecretShareArr[i4] = new ShamirSplitSecretShare(this.poly.gfVecMul(bArrInitP[i4], bArr2), i6);
            i4 = i6;
        }
        return new ShamirSplitSecret(this.poly, shamirSplitSecretShareArr);
    }

    @Override // org.bouncycastle.crypto.threshold.SecretSplitter
    public ShamirSplitSecret split(int i2, int i3) {
        byte[][] bArrInitP = initP(i2, i3);
        int i4 = 0;
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i2, this.f9253l);
        ShamirSplitSecretShare[] shamirSplitSecretShareArr = new ShamirSplitSecretShare[this.f9253l];
        for (int i5 = 0; i5 < i2; i5++) {
            this.random.nextBytes(bArr[i5]);
        }
        while (i4 < bArrInitP.length) {
            int i6 = i4 + 1;
            shamirSplitSecretShareArr[i4] = new ShamirSplitSecretShare(this.poly.gfVecMul(bArrInitP[i4], bArr), i6);
            i4 = i6;
        }
        return new ShamirSplitSecret(this.poly, shamirSplitSecretShareArr);
    }

    @Override // org.bouncycastle.crypto.threshold.SecretSplitter
    public ShamirSplitSecret splitAround(SecretShare secretShare, int i2, int i3) throws IOException {
        byte[][] bArrInitP = initP(i2, i3);
        int i4 = 1;
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i2, this.f9253l);
        ShamirSplitSecretShare[] shamirSplitSecretShareArr = new ShamirSplitSecretShare[this.f9253l];
        byte[] encoded = secretShare.getEncoded();
        shamirSplitSecretShareArr[0] = new ShamirSplitSecretShare(encoded, 1);
        for (int i5 = 0; i5 < i2; i5++) {
            this.random.nextBytes(bArr[i5]);
        }
        for (int i6 = 0; i6 < this.f9253l; i6++) {
            byte b2 = bArr[1][i6];
            for (int i7 = 2; i7 < i2; i7++) {
                b2 = (byte) (b2 ^ bArr[i7][i6]);
            }
            bArr[0][i6] = (byte) (b2 ^ encoded[i6]);
        }
        while (i4 < bArrInitP.length) {
            int i8 = i4 + 1;
            shamirSplitSecretShareArr[i4] = new ShamirSplitSecretShare(this.poly.gfVecMul(bArrInitP[i4], bArr), i8);
            i4 = i8;
        }
        return new ShamirSplitSecret(this.poly, shamirSplitSecretShareArr);
    }
}
