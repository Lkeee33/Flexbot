package org.bouncycastle.crypto.threshold;

import com.amazon.rabbit.android.error.ErrorCode;

/* JADX INFO: loaded from: classes10.dex */
class PolynomialNative extends Polynomial {
    private final int IRREDUCIBLE;

    /* JADX INFO: renamed from: org.bouncycastle.crypto.threshold.PolynomialNative$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$bouncycastle$crypto$threshold$ShamirSecretSplitter$Algorithm;

        static {
            int[] iArr = new int[ShamirSecretSplitter.Algorithm.values().length];
            $SwitchMap$org$bouncycastle$crypto$threshold$ShamirSecretSplitter$Algorithm = iArr;
            try {
                iArr[ShamirSecretSplitter.Algorithm.AES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$bouncycastle$crypto$threshold$ShamirSecretSplitter$Algorithm[ShamirSecretSplitter.Algorithm.RSA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public PolynomialNative(ShamirSecretSplitter.Algorithm algorithm) {
        int i2;
        int i3 = AnonymousClass1.$SwitchMap$org$bouncycastle$crypto$threshold$ShamirSecretSplitter$Algorithm[algorithm.ordinal()];
        if (i3 == 1) {
            i2 = ErrorCode.TE_INSTANTOFFER_SCHEDULING_LIMIT_EXCEEDED;
        } else {
            if (i3 != 2) {
                throw new IllegalArgumentException("The algorithm is not correct");
            }
            i2 = 285;
        }
        this.IRREDUCIBLE = i2;
    }

    @Override // org.bouncycastle.crypto.threshold.Polynomial
    public byte gfDiv(int i2, int i3) {
        return gfMul(i2, gfPow((byte) i3, (byte) -2) & 255);
    }

    @Override // org.bouncycastle.crypto.threshold.Polynomial
    public byte gfMul(int i2, int i3) {
        int i4 = 0;
        while (i3 > 0) {
            if ((i3 & 1) != 0) {
                i4 ^= i2;
            }
            i2 <<= 1;
            if ((i2 & 256) != 0) {
                i2 ^= this.IRREDUCIBLE;
            }
            i3 >>= 1;
        }
        while (i4 >= 256) {
            if ((i4 & 256) != 0) {
                i4 ^= this.IRREDUCIBLE;
            }
            i4 <<= 1;
        }
        return (byte) (i4 & 255);
    }
}
