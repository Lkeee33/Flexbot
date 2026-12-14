package org.bouncycastle.crypto.threshold;

/* JADX INFO: loaded from: classes10.dex */
abstract class Polynomial {
    public static Polynomial newInstance(ShamirSecretSplitter.Algorithm algorithm, ShamirSecretSplitter.Mode mode) {
        return mode == ShamirSecretSplitter.Mode.Native ? new PolynomialNative(algorithm) : new PolynomialTable(algorithm);
    }

    public abstract byte gfDiv(int i2, int i3);

    public abstract byte gfMul(int i2, int i3);

    public byte gfPow(int i2, byte b2) {
        byte bGfMul = 1;
        for (int i3 = 0; i3 < 8; i3++) {
            if (((1 << i3) & b2) != 0) {
                bGfMul = gfMul(bGfMul & 255, i2 & 255);
            }
            int i4 = i2 & 255;
            i2 = gfMul(i4, i4);
        }
        return bGfMul;
    }

    public byte[] gfVecMul(byte[] bArr, byte[][] bArr2) {
        byte[] bArr3 = new byte[bArr2[0].length];
        for (int i2 = 0; i2 < bArr2[0].length; i2++) {
            int iGfMul = 0;
            for (int i3 = 0; i3 < bArr.length; i3++) {
                iGfMul ^= gfMul(bArr[i3] & 255, bArr2[i3][i2] & 255);
            }
            bArr3[i2] = (byte) iGfMul;
        }
        return bArr3;
    }
}
