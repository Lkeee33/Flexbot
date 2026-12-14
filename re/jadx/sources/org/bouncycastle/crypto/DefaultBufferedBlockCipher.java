package org.bouncycastle.crypto;

import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: classes24.dex */
public class DefaultBufferedBlockCipher extends BufferedBlockCipher {
    protected byte[] buf;
    protected int bufOff;
    protected BlockCipher cipher;
    protected boolean forEncryption;
    protected MultiBlockCipher mbCipher;
    protected boolean partialBlockOkay;
    protected boolean pgpCFB;

    public DefaultBufferedBlockCipher() {
    }

    public DefaultBufferedBlockCipher(BlockCipher blockCipher) {
        this.cipher = blockCipher;
        if (blockCipher instanceof MultiBlockCipher) {
            MultiBlockCipher multiBlockCipher = (MultiBlockCipher) blockCipher;
            this.mbCipher = multiBlockCipher;
            this.buf = new byte[multiBlockCipher.getMultiBlockSize()];
        } else {
            this.mbCipher = null;
            this.buf = new byte[blockCipher.getBlockSize()];
        }
        boolean z2 = false;
        this.bufOff = 0;
        String algorithmName = blockCipher.getAlgorithmName();
        int iIndexOf = algorithmName.indexOf(47) + 1;
        boolean z3 = iIndexOf > 0 && algorithmName.startsWith("PGP", iIndexOf);
        this.pgpCFB = z3;
        if (z3 || (blockCipher instanceof StreamCipher)) {
            this.partialBlockOkay = true;
            return;
        }
        if (iIndexOf > 0 && algorithmName.startsWith("OpenPGP", iIndexOf)) {
            z2 = true;
        }
        this.partialBlockOkay = z2;
    }

    @Override // org.bouncycastle.crypto.BufferedBlockCipher
    public int doFinal(byte[] bArr, int i2) throws InvalidCipherTextException, IllegalStateException, DataLengthException {
        try {
            int i3 = this.bufOff;
            if (i2 + i3 > bArr.length) {
                throw new OutputLengthException("output buffer too short for doFinal()");
            }
            int i4 = 0;
            if (i3 != 0) {
                if (!this.partialBlockOkay) {
                    throw new DataLengthException("data not block size aligned");
                }
                BlockCipher blockCipher = this.cipher;
                byte[] bArr2 = this.buf;
                blockCipher.processBlock(bArr2, 0, bArr2, 0);
                int i5 = this.bufOff;
                this.bufOff = 0;
                System.arraycopy(this.buf, 0, bArr, i2, i5);
                i4 = i5;
            }
            reset();
            return i4;
        } catch (Throwable th) {
            reset();
            throw th;
        }
    }

    @Override // org.bouncycastle.crypto.BufferedBlockCipher
    public int getBlockSize() {
        return this.cipher.getBlockSize();
    }

    @Override // org.bouncycastle.crypto.BufferedBlockCipher
    public int getOutputSize(int i2) {
        if (!this.pgpCFB || !this.forEncryption) {
            return i2 + this.bufOff;
        }
        return this.cipher.getBlockSize() + 2 + i2 + this.bufOff;
    }

    @Override // org.bouncycastle.crypto.BufferedBlockCipher
    public BlockCipher getUnderlyingCipher() {
        return this.cipher;
    }

    @Override // org.bouncycastle.crypto.BufferedBlockCipher
    public int getUpdateOutputSize(int i2) {
        int length;
        int i3 = i2 + this.bufOff;
        if (this.pgpCFB && this.forEncryption) {
            length = (i3 % this.buf.length) - (this.cipher.getBlockSize() + 2);
        } else {
            int length2 = this.buf.length;
            length = i3 % length2;
        }
        return i3 - length;
    }

    @Override // org.bouncycastle.crypto.BufferedBlockCipher
    public void init(boolean z2, CipherParameters cipherParameters) throws IllegalArgumentException {
        this.forEncryption = z2;
        reset();
        this.cipher.init(z2, cipherParameters);
    }

    @Override // org.bouncycastle.crypto.BufferedBlockCipher
    public int processByte(byte b2, byte[] bArr, int i2) throws IllegalStateException, DataLengthException {
        byte[] bArr2 = this.buf;
        int i3 = this.bufOff;
        int i4 = i3 + 1;
        this.bufOff = i4;
        bArr2[i3] = b2;
        if (i4 != bArr2.length) {
            return 0;
        }
        int iProcessBlock = this.cipher.processBlock(bArr2, 0, bArr, i2);
        this.bufOff = 0;
        return iProcessBlock;
    }

    @Override // org.bouncycastle.crypto.BufferedBlockCipher
    public int processBytes(byte[] bArr, int i2, int i3, byte[] bArr2, int i4) throws IllegalStateException, DataLengthException {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        if (i3 < 0) {
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
        int blockSize = getBlockSize();
        int updateOutputSize = getUpdateOutputSize(i3);
        if (updateOutputSize > 0 && i4 + updateOutputSize > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        byte[] bArr3 = this.buf;
        int length = bArr3.length;
        int i10 = this.bufOff;
        int i11 = length - i10;
        if (i3 > i11) {
            System.arraycopy(bArr, i2, bArr3, i10, i11);
            int i12 = i2 + i11;
            int i13 = i3 - i11;
            if (bArr == bArr2 && Arrays.segmentsOverlap(i12, i13, i4, updateOutputSize)) {
                bArr = new byte[i13];
                System.arraycopy(bArr2, i12, bArr, 0, i13);
                i8 = 0;
            } else {
                i8 = i12;
            }
            byte[] bArr4 = bArr;
            int iProcessBlock = this.cipher.processBlock(this.buf, 0, bArr2, i4);
            this.bufOff = 0;
            MultiBlockCipher multiBlockCipher = this.mbCipher;
            if (multiBlockCipher != null) {
                int multiBlockSize = i13 / multiBlockCipher.getMultiBlockSize();
                if (multiBlockSize > 0) {
                    iProcessBlock += this.mbCipher.processBlocks(bArr4, i8, multiBlockSize, bArr2, i4 + iProcessBlock);
                    int multiBlockSize2 = this.mbCipher.getMultiBlockSize() * multiBlockSize;
                    i13 -= multiBlockSize2;
                    i8 += multiBlockSize2;
                }
                i9 = i8;
            } else {
                i9 = i8;
                while (i13 > this.buf.length) {
                    iProcessBlock += this.cipher.processBlock(bArr4, i9, bArr2, i4 + iProcessBlock);
                    i13 -= blockSize;
                    i9 += blockSize;
                }
            }
            i5 = i13;
            i6 = i9;
            i7 = iProcessBlock;
            bArr = bArr4;
        } else {
            i5 = i3;
            i6 = i2;
            i7 = 0;
        }
        System.arraycopy(bArr, i6, this.buf, this.bufOff, i5);
        int i14 = this.bufOff + i5;
        this.bufOff = i14;
        byte[] bArr5 = this.buf;
        if (i14 != bArr5.length) {
            return i7;
        }
        int iProcessBlock2 = this.cipher.processBlock(bArr5, 0, bArr2, i4 + i7) + i7;
        this.bufOff = 0;
        return iProcessBlock2;
    }

    @Override // org.bouncycastle.crypto.BufferedBlockCipher
    public void reset() {
        int i2 = 0;
        while (true) {
            byte[] bArr = this.buf;
            if (i2 >= bArr.length) {
                this.bufOff = 0;
                this.cipher.reset();
                return;
            } else {
                bArr[i2] = 0;
                i2++;
            }
        }
    }
}
