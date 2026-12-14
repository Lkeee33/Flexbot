package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.Wrapper;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class RFC3394WrapEngine implements Wrapper {
    private static final byte[] DEFAULT_IV = {-90, -90, -90, -90, -90, -90, -90, -90};
    private final BlockCipher engine;
    private boolean forWrapping;
    private final byte[] iv;
    private KeyParameter param;
    private final boolean wrapCipherMode;

    public RFC3394WrapEngine(BlockCipher blockCipher) {
        this(blockCipher, false);
    }

    public RFC3394WrapEngine(BlockCipher blockCipher, boolean z2) {
        this.iv = new byte[8];
        this.param = null;
        this.forWrapping = true;
        this.engine = blockCipher;
        this.wrapCipherMode = !z2;
    }

    @Override // org.bouncycastle.crypto.Wrapper
    public String getAlgorithmName() {
        return this.engine.getAlgorithmName();
    }

    @Override // org.bouncycastle.crypto.Wrapper
    public void init(boolean z2, CipherParameters cipherParameters) {
        this.forWrapping = z2;
        if (cipherParameters instanceof ParametersWithRandom) {
            cipherParameters = ((ParametersWithRandom) cipherParameters).getParameters();
        }
        if (cipherParameters instanceof KeyParameter) {
            this.param = (KeyParameter) cipherParameters;
            System.arraycopy(DEFAULT_IV, 0, this.iv, 0, 8);
        } else if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            byte[] iv = parametersWithIV.getIV();
            if (iv.length != 8) {
                throw new IllegalArgumentException("IV not equal to 8");
            }
            this.param = (KeyParameter) parametersWithIV.getParameters();
            System.arraycopy(iv, 0, this.iv, 0, 8);
        }
    }

    @Override // org.bouncycastle.crypto.Wrapper
    public byte[] unwrap(byte[] bArr, int i2, int i3) throws InvalidCipherTextException {
        if (this.forWrapping) {
            throw new IllegalStateException("not set for unwrapping");
        }
        if (i3 < 16) {
            throw new InvalidCipherTextException("unwrap data too short");
        }
        int i4 = i3 / 8;
        if (i4 * 8 != i3) {
            throw new InvalidCipherTextException("unwrap data must be a multiple of 8 bytes");
        }
        int i5 = 1;
        this.engine.init(!this.wrapCipherMode, this.param);
        byte[] bArr2 = this.iv;
        byte[] bArr3 = new byte[i3 - bArr2.length];
        byte[] bArr4 = new byte[bArr2.length];
        byte[] bArr5 = new byte[bArr2.length + 8];
        int i6 = i4 - 1;
        if (i6 == 1) {
            this.engine.processBlock(bArr, i2, bArr5, 0);
            System.arraycopy(bArr5, 0, bArr4, 0, this.iv.length);
            System.arraycopy(bArr5, this.iv.length, bArr3, 0, 8);
        } else {
            System.arraycopy(bArr, i2, bArr4, 0, bArr2.length);
            byte[] bArr6 = this.iv;
            System.arraycopy(bArr, bArr6.length + i2, bArr3, 0, i3 - bArr6.length);
            for (int i7 = 5; i7 >= 0; i7--) {
                int i8 = i6;
                while (i8 >= i5) {
                    System.arraycopy(bArr4, 0, bArr5, 0, this.iv.length);
                    int i9 = (i8 - 1) * 8;
                    System.arraycopy(bArr3, i9, bArr5, this.iv.length, 8);
                    int i10 = (i6 * i7) + i8;
                    int i11 = i5;
                    while (i10 != 0) {
                        int i12 = i5;
                        int length = this.iv.length - i11;
                        bArr5[length] = (byte) (bArr5[length] ^ ((byte) i10));
                        i10 >>>= 8;
                        i11++;
                        i5 = i12;
                    }
                    this.engine.processBlock(bArr5, 0, bArr5, 0);
                    System.arraycopy(bArr5, 0, bArr4, 0, 8);
                    System.arraycopy(bArr5, 8, bArr3, i9, 8);
                    i8--;
                    i5 = i5;
                }
            }
        }
        if (i6 != i5) {
            if (!Arrays.constantTimeAreEqual(bArr4, this.iv)) {
                throw new InvalidCipherTextException("checksum failed");
            }
        } else if (!Arrays.constantTimeAreEqual(bArr4, this.iv)) {
            System.arraycopy(bArr, i2, bArr4, 0, this.iv.length);
            byte[] bArr7 = this.iv;
            System.arraycopy(bArr, i2 + bArr7.length, bArr3, 0, i3 - bArr7.length);
            for (int i13 = 5; i13 >= 0; i13--) {
                System.arraycopy(bArr4, 0, bArr5, 0, this.iv.length);
                System.arraycopy(bArr3, 0, bArr5, this.iv.length, 8);
                int i14 = (i6 * i13) + 1;
                int i15 = 1;
                while (i14 != 0) {
                    int length2 = this.iv.length - i15;
                    bArr5[length2] = (byte) (((byte) i14) ^ bArr5[length2]);
                    i14 >>>= 8;
                    i15++;
                }
                this.engine.processBlock(bArr5, 0, bArr5, 0);
                System.arraycopy(bArr5, 0, bArr4, 0, 8);
                System.arraycopy(bArr5, 8, bArr3, 0, 8);
            }
            if (!Arrays.constantTimeAreEqual(bArr4, this.iv)) {
                throw new InvalidCipherTextException("checksum failed");
            }
        }
        return bArr3;
    }

    @Override // org.bouncycastle.crypto.Wrapper
    public byte[] wrap(byte[] bArr, int i2, int i3) {
        if (!this.forWrapping) {
            throw new IllegalStateException("not set for wrapping");
        }
        if (i3 < 8) {
            throw new DataLengthException("wrap data must be at least 8 bytes");
        }
        int i4 = i3 / 8;
        if (i4 * 8 != i3) {
            throw new DataLengthException("wrap data must be a multiple of 8 bytes");
        }
        this.engine.init(this.wrapCipherMode, this.param);
        byte[] bArr2 = this.iv;
        byte[] bArr3 = new byte[bArr2.length + i3];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i2, bArr3, this.iv.length, i3);
        if (i4 == 1) {
            this.engine.processBlock(bArr3, 0, bArr3, 0);
            return bArr3;
        }
        byte[] bArr4 = new byte[this.iv.length + 8];
        for (int i5 = 0; i5 != 6; i5++) {
            for (int i6 = 1; i6 <= i4; i6++) {
                System.arraycopy(bArr3, 0, bArr4, 0, this.iv.length);
                int i7 = i6 * 8;
                System.arraycopy(bArr3, i7, bArr4, this.iv.length, 8);
                this.engine.processBlock(bArr4, 0, bArr4, 0);
                int i8 = (i4 * i5) + i6;
                int i9 = 1;
                while (i8 != 0) {
                    int length = this.iv.length - i9;
                    bArr4[length] = (byte) (((byte) i8) ^ bArr4[length]);
                    i8 >>>= 8;
                    i9++;
                }
                System.arraycopy(bArr4, 0, bArr3, 0, 8);
                System.arraycopy(bArr4, 8, bArr3, i7, 8);
            }
        }
        return bArr3;
    }
}
