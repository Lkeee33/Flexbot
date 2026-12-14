package org.bouncycastle.crypto.engines;

import java.lang.reflect.Array;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.digests.PhotonBeetleDigest;
import org.bouncycastle.util.Bytes;

/* JADX INFO: loaded from: classes5.dex */
public class PhotonBeetleEngine extends AEADBaseEngine {
    private static final int D = 8;
    private byte[] K;
    private final int LAST_THREE_BITS_OFFSET;
    private byte[] N;
    private final int RATE_INBYTES_HALF;
    private final int STATE_INBYTES;
    private boolean input_empty;
    private byte[] state;
    private static final byte[][] RC = {new byte[]{1, 3, 7, 14, 13, 11, 6, 12, 9, 2, 5, 10}, new byte[]{0, 2, 6, 15, 12, 10, 7, 13, 8, 3, 4, 11}, new byte[]{2, 0, 4, 13, 14, 8, 5, 15, 10, 1, 6, 9}, new byte[]{6, 4, 0, 9, 10, 12, 1, 11, 14, 5, 2, 13}, new byte[]{14, 12, 8, 1, 2, 4, 9, 3, 6, 13, 10, 5}, new byte[]{15, 13, 9, 0, 3, 5, 8, 2, 7, 12, 11, 4}, new byte[]{13, 15, 11, 2, 1, 7, 10, 0, 5, 14, 9, 6}, new byte[]{9, 11, 15, 6, 5, 3, 14, 4, 1, 10, 13, 2}};
    private static final byte[][] MixColMatrix = {new byte[]{2, 4, 2, 11, 2, 8, 5, 6}, new byte[]{12, 9, 8, 13, 7, 7, 5, 2}, new byte[]{4, 4, 13, 13, 9, 4, 13, 9}, new byte[]{1, 6, 5, 1, 12, 13, 15, 14}, new byte[]{15, 12, 9, 13, 14, 5, 14, 13}, new byte[]{9, 14, 5, 15, 4, 12, 9, 6}, new byte[]{12, 2, 2, 10, 3, 1, 1, 14}, new byte[]{15, 1, 13, 10, 5, 10, 2, 3}};
    private static final byte[] sbox = {12, 5, 6, 11, 9, 0, 10, 13, 3, 14, 15, 8, 4, 7, 1, 2};

    public enum PhotonBeetleParameters {
        pb32,
        pb128
    }

    public PhotonBeetleEngine(PhotonBeetleParameters photonBeetleParameters) {
        int i2;
        int i3;
        this.MAC_SIZE = 16;
        this.IV_SIZE = 16;
        this.KEY_SIZE = 16;
        int iOrdinal = photonBeetleParameters.ordinal();
        if (iOrdinal != 0) {
            i2 = iOrdinal != 1 ? 0 : 128;
            i3 = i2;
        } else {
            i2 = 32;
            i3 = 224;
        }
        int i4 = i2 + 7;
        int i5 = i4 >>> 3;
        this.BlockSize = i5;
        this.AADBufferSize = i5;
        this.RATE_INBYTES_HALF = i4 >>> 4;
        int i6 = i2 + i3;
        int i7 = (i6 + 7) >>> 3;
        this.STATE_INBYTES = i7;
        this.LAST_THREE_BITS_OFFSET = (i6 - ((i7 - 1) << 3)) - 3;
        this.algorithmName = "Photon-Beetle AEAD";
        this.state = new byte[i7];
        setInnerMembers(AEADBaseEngine.ProcessingBufferType.Buffered, AEADBaseEngine.AADOperatorType.Counter, AEADBaseEngine.DataOperatorType.Counter);
    }

    public static void photonPermutation(PhotonBeetleDigest.Friend friend, byte[] bArr) {
        if (friend == null) {
            throw new NullPointerException("This method is only for use by PhotonBeetleDigest");
        }
        photonPermutation(bArr);
    }

    private static void photonPermutation(byte[] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 8, 8);
        for (int i2 = 0; i2 < 64; i2++) {
            bArr2[i2 >>> 3][i2 & 7] = (byte) (((bArr[i2 >> 1] & 255) >>> ((i2 & 1) * 4)) & 15);
        }
        for (int i3 = 0; i3 < 12; i3++) {
            for (int i4 = 0; i4 < 8; i4++) {
                byte[] bArr3 = bArr2[i4];
                bArr3[0] = (byte) (bArr3[0] ^ RC[i4][i3]);
            }
            for (int i5 = 0; i5 < 8; i5++) {
                for (int i6 = 0; i6 < 8; i6++) {
                    byte[] bArr4 = bArr2[i5];
                    bArr4[i6] = sbox[bArr4[i6]];
                }
            }
            for (int i7 = 1; i7 < 8; i7++) {
                System.arraycopy(bArr2[i7], 0, bArr, 0, 8);
                int i8 = 8 - i7;
                System.arraycopy(bArr, i7, bArr2[i7], 0, i8);
                System.arraycopy(bArr, 0, bArr2[i7], i8, i7);
            }
            for (int i9 = 0; i9 < 8; i9++) {
                for (int i10 = 0; i10 < 8; i10++) {
                    int i11 = 0;
                    for (int i12 = 0; i12 < 8; i12++) {
                        byte b2 = MixColMatrix[i10][i12];
                        byte b3 = bArr2[i12][i9];
                        i11 = (((i11 ^ ((b3 & 1) * b2)) ^ ((b3 & 2) * b2)) ^ ((b3 & 4) * b2)) ^ (b2 * (b3 & 8));
                    }
                    int i13 = i11 >>> 4;
                    int i14 = (i13 << 1) ^ ((i11 & 15) ^ i13);
                    int i15 = i14 >>> 4;
                    bArr[i10] = (byte) (((i14 & 15) ^ i15) ^ (i15 << 1));
                }
                for (int i16 = 0; i16 < 8; i16++) {
                    bArr2[i16][i9] = bArr[i16];
                }
            }
        }
        for (int i17 = 0; i17 < 64; i17 += 2) {
            byte[] bArr5 = bArr2[i17 >>> 3];
            bArr[i17 >>> 1] = (byte) (((bArr5[(i17 + 1) & 7] & 15) << 4) | (bArr5[i17 & 7] & 15));
        }
    }

    private void rhoohr(byte[] bArr, int i2, byte[] bArr2, int i3, int i4) {
        photonPermutation(this.state);
        byte[] bArr3 = new byte[8];
        int iMin = Math.min(i4, this.RATE_INBYTES_HALF);
        int i5 = 0;
        while (true) {
            int i6 = this.RATE_INBYTES_HALF;
            if (i5 >= i6 - 1) {
                byte[] bArr4 = this.state;
                bArr3[i6 - 1] = (byte) (((bArr4[0] & 1) << 7) | ((bArr4[i5] & 255) >>> 1));
                Bytes.xor(iMin, bArr4, i6, bArr2, i3, bArr, i2);
                Bytes.xor(i4 - iMin, bArr3, iMin - this.RATE_INBYTES_HALF, bArr2, i3 + iMin, bArr, i2 + iMin);
                return;
            }
            byte[] bArr5 = this.state;
            int i7 = i5 + 1;
            bArr3[i5] = (byte) (((bArr5[i7] & 1) << 7) | ((bArr5[i5] & 255) >>> 1));
            i5 = i7;
        }
    }

    private byte select(boolean z2, boolean z3, byte b2, byte b3) {
        if (z2 && z3) {
            return (byte) 1;
        }
        if (z2) {
            return (byte) 2;
        }
        return z3 ? b2 : b3;
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ int doFinal(byte[] bArr, int i2) throws InvalidCipherTextException, IllegalStateException {
        return super.doFinal(bArr, i2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void finishAAD(AEADBaseEngine.State state, boolean z2) {
        finishAAD3(state, z2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ String getAlgorithmName() {
        return super.getAlgorithmName();
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public /* bridge */ /* synthetic */ int getIVBytesSize() {
        return super.getIVBytesSize();
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public /* bridge */ /* synthetic */ int getKeyBytesSize() {
        return super.getKeyBytesSize();
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ byte[] getMac() {
        return super.getMac();
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ int getOutputSize(int i2) {
        return super.getOutputSize(i2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ int getUpdateOutputSize(int i2) {
        return super.getUpdateOutputSize(i2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ void init(boolean z2, CipherParameters cipherParameters) {
        super.init(z2, cipherParameters);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void init(byte[] bArr, byte[] bArr2) throws IllegalArgumentException {
        this.K = bArr;
        this.N = bArr2;
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ void processAADByte(byte b2) {
        super.processAADByte(b2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ void processAADBytes(byte[] bArr, int i2, int i3) {
        super.processAADBytes(bArr, i2, i3);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processBufferAAD(byte[] bArr, int i2) {
        photonPermutation(this.state);
        Bytes.xorTo(this.BlockSize, bArr, i2, this.state);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processBufferDecrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
        rhoohr(bArr2, i3, bArr, i2, this.BlockSize);
        Bytes.xorTo(this.BlockSize, bArr2, i3, this.state);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processBufferEncrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
        rhoohr(bArr2, i3, bArr, i2, this.BlockSize);
        Bytes.xorTo(this.BlockSize, bArr, i2, this.state);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ int processByte(byte b2, byte[] bArr, int i2) throws DataLengthException {
        return super.processByte(b2, bArr, i2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ int processBytes(byte[] bArr, int i2, int i3, byte[] bArr2, int i4) throws DataLengthException {
        return super.processBytes(bArr, i2, i3, bArr2, i4);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processFinalAAD() {
        int len = this.aadOperator.getLen();
        if (len != 0) {
            if (this.m_aadPos != 0) {
                photonPermutation(this.state);
                Bytes.xorTo(this.m_aadPos, this.m_aad, this.state);
                int i2 = this.m_aadPos;
                if (i2 < this.BlockSize) {
                    byte[] bArr = this.state;
                    bArr[i2] = (byte) (bArr[i2] ^ 1);
                }
            }
            byte[] bArr2 = this.state;
            int i3 = this.STATE_INBYTES - 1;
            bArr2[i3] = (byte) ((select(this.dataOperator.getLen() - (this.forEncryption ? 0 : this.MAC_SIZE) > 0, len % this.BlockSize == 0, (byte) 3, (byte) 4) << this.LAST_THREE_BITS_OFFSET) ^ bArr2[i3]);
        }
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processFinalBlock(byte[] bArr, int i2) {
        PhotonBeetleEngine photonBeetleEngine;
        int len = this.dataOperator.getLen() - (this.forEncryption ? 0 : this.MAC_SIZE);
        int i3 = this.m_bufPos;
        int len2 = this.aadOperator.getLen();
        if (len2 != 0 || len != 0) {
            this.input_empty = false;
        }
        byte bSelect = select(len2 != 0, len % this.BlockSize == 0, (byte) 5, (byte) 6);
        if (len != 0) {
            if (i3 != 0) {
                photonBeetleEngine = this;
                photonBeetleEngine.rhoohr(bArr, i2, this.m_buf, 0, i3);
                if (photonBeetleEngine.forEncryption) {
                    Bytes.xorTo(i3, photonBeetleEngine.m_buf, photonBeetleEngine.state);
                } else {
                    Bytes.xorTo(i3, bArr, i2, photonBeetleEngine.state);
                }
                if (i3 < photonBeetleEngine.BlockSize) {
                    byte[] bArr2 = photonBeetleEngine.state;
                    bArr2[i3] = (byte) (bArr2[i3] ^ 1);
                }
            } else {
                photonBeetleEngine = this;
            }
            byte[] bArr3 = photonBeetleEngine.state;
            int i4 = photonBeetleEngine.STATE_INBYTES - 1;
            bArr3[i4] = (byte) (bArr3[i4] ^ (bSelect << photonBeetleEngine.LAST_THREE_BITS_OFFSET));
        } else {
            photonBeetleEngine = this;
            if (photonBeetleEngine.input_empty) {
                byte[] bArr4 = photonBeetleEngine.state;
                int i5 = photonBeetleEngine.STATE_INBYTES - 1;
                bArr4[i5] = (byte) (bArr4[i5] ^ (1 << photonBeetleEngine.LAST_THREE_BITS_OFFSET));
            }
        }
        photonPermutation(photonBeetleEngine.state);
        System.arraycopy(photonBeetleEngine.state, 0, photonBeetleEngine.mac, 0, photonBeetleEngine.MAC_SIZE);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ void reset() {
        super.reset();
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void reset(boolean z2) {
        super.reset(z2);
        this.input_empty = true;
        byte[] bArr = this.K;
        System.arraycopy(bArr, 0, this.state, 0, bArr.length);
        byte[] bArr2 = this.N;
        System.arraycopy(bArr2, 0, this.state, this.K.length, bArr2.length);
    }
}
