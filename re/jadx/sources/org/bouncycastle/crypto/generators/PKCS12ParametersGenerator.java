package org.bouncycastle.crypto.generators;

import com.google.firebase.messaging.MessagingAnalytics$$ExternalSyntheticLambda0;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.crypto.PBEParametersGenerator;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

/* JADX INFO: loaded from: classes5.dex */
public class PKCS12ParametersGenerator extends PBEParametersGenerator {
    public static final int IV_MATERIAL = 2;
    public static final int KEY_MATERIAL = 1;
    public static final int MAC_MATERIAL = 3;
    private Digest digest;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f9172u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f9173v;

    public PKCS12ParametersGenerator(Digest digest) {
        this.digest = digest;
        if (digest instanceof ExtendedDigest) {
            this.f9172u = digest.getDigestSize();
            this.f9173v = ((ExtendedDigest) digest).getByteLength();
        } else {
            throw new IllegalArgumentException("Digest " + digest.getAlgorithmName() + " unsupported");
        }
    }

    private void adjust(byte[] bArr, int i2, byte[] bArr2) {
        int i3 = (bArr2[bArr2.length - 1] & 255) + (bArr[(bArr2.length + i2) - 1] & 255) + 1;
        bArr[(bArr2.length + i2) - 1] = (byte) i3;
        int i4 = i3 >>> 8;
        for (int length = bArr2.length - 2; length >= 0; length--) {
            int i5 = i2 + length;
            int i6 = (bArr2[length] & 255) + (bArr[i5] & 255) + i4;
            bArr[i5] = (byte) i6;
            i4 = i6 >>> 8;
        }
    }

    private byte[] generateDerivedKey(int i2, int i3) {
        byte[] bArr;
        byte[] bArr2;
        int i4;
        int i5 = this.f9173v;
        byte[] bArr3 = new byte[i5];
        byte[] bArr4 = new byte[i3];
        int i6 = 0;
        for (int i7 = 0; i7 != i5; i7++) {
            bArr3[i7] = (byte) i2;
        }
        byte[] bArr5 = this.salt;
        int i8 = 1;
        if (bArr5 == null || bArr5.length == 0) {
            bArr = new byte[0];
        } else {
            int i9 = this.f9173v;
            int length = (((bArr5.length + i9) - 1) / i9) * i9;
            bArr = new byte[length];
            for (int i10 = 0; i10 != length; i10++) {
                byte[] bArr6 = this.salt;
                bArr[i10] = bArr6[i10 % bArr6.length];
            }
        }
        byte[] bArr7 = this.password;
        if (bArr7 == null || bArr7.length == 0) {
            bArr2 = new byte[0];
        } else {
            int i11 = this.f9173v;
            int length2 = (((bArr7.length + i11) - 1) / i11) * i11;
            bArr2 = new byte[length2];
            for (int i12 = 0; i12 != length2; i12++) {
                byte[] bArr8 = this.password;
                bArr2[i12] = bArr8[i12 % bArr8.length];
            }
        }
        int length3 = bArr.length + bArr2.length;
        byte[] bArr9 = new byte[length3];
        System.arraycopy(bArr, 0, bArr9, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr9, bArr.length, bArr2.length);
        int i13 = this.f9173v;
        byte[] bArr10 = new byte[i13];
        int i14 = this.f9172u;
        int iM = MessagingAnalytics$$ExternalSyntheticLambda0.m(i3, i14, 1, i14);
        byte[] bArr11 = new byte[i14];
        int i15 = 1;
        while (i15 <= iM) {
            this.digest.update(bArr3, i6, i5);
            this.digest.update(bArr9, i6, length3);
            this.digest.doFinal(bArr11, i6);
            for (int i16 = i8; i16 < this.iterationCount; i16++) {
                this.digest.update(bArr11, i6, i14);
                this.digest.doFinal(bArr11, i6);
            }
            for (int i17 = i6; i17 != i13; i17++) {
                bArr10[i17] = bArr11[i17 % i14];
            }
            int i18 = i6;
            while (true) {
                int i19 = this.f9173v;
                if (i18 == length3 / i19) {
                    break;
                }
                adjust(bArr9, i19 * i18, bArr10);
                i18++;
            }
            if (i15 == iM) {
                int i20 = i15 - 1;
                int i21 = this.f9172u;
                int i22 = i20 * i21;
                int i23 = i3 - (i20 * i21);
                i4 = 0;
                System.arraycopy(bArr11, 0, bArr4, i22, i23);
            } else {
                i4 = 0;
                System.arraycopy(bArr11, 0, bArr4, (i15 - 1) * this.f9172u, i14);
            }
            i15++;
            i6 = i4;
            i8 = 1;
        }
        return bArr4;
    }

    @Override // org.bouncycastle.crypto.PBEParametersGenerator
    public CipherParameters generateDerivedMacParameters(int i2) {
        int i3 = i2 / 8;
        return new KeyParameter(generateDerivedKey(3, i3), 0, i3);
    }

    @Override // org.bouncycastle.crypto.PBEParametersGenerator
    public CipherParameters generateDerivedParameters(int i2) {
        int i3 = i2 / 8;
        return new KeyParameter(generateDerivedKey(1, i3), 0, i3);
    }

    @Override // org.bouncycastle.crypto.PBEParametersGenerator
    public CipherParameters generateDerivedParameters(int i2, int i3) {
        int i4 = i2 / 8;
        int i5 = i3 / 8;
        byte[] bArrGenerateDerivedKey = generateDerivedKey(1, i4);
        return new ParametersWithIV(new KeyParameter(bArrGenerateDerivedKey, 0, i4), generateDerivedKey(2, i5), 0, i5);
    }
}
