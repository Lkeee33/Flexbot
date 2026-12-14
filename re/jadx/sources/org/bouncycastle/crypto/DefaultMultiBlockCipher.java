package org.bouncycastle.crypto;

import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: classes24.dex */
public abstract class DefaultMultiBlockCipher implements MultiBlockCipher {
    @Override // org.bouncycastle.crypto.MultiBlockCipher
    public int getMultiBlockSize() {
        return getBlockSize();
    }

    @Override // org.bouncycastle.crypto.MultiBlockCipher
    public int processBlocks(byte[] bArr, int i2, int i3, byte[] bArr2, int i4) throws IllegalStateException, DataLengthException {
        int multiBlockSize = getMultiBlockSize();
        int i5 = i3 * multiBlockSize;
        if (bArr == bArr2 && Arrays.segmentsOverlap(i2, i5, i4, i5)) {
            bArr = new byte[i5];
            System.arraycopy(bArr2, i2, bArr, 0, i5);
            i2 = 0;
        }
        int iProcessBlock = 0;
        for (int i6 = 0; i6 != i3; i6++) {
            iProcessBlock += processBlock(bArr, i2, bArr2, i4 + iProcessBlock);
            i2 += multiBlockSize;
        }
        return iProcessBlock;
    }
}
