package org.bouncycastle.crypto.engines;

import com.amplifyframework.ui.liveness.ml.FaceDetector;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.digests.XoodyakDigest;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Bytes;
import org.bouncycastle.util.Integers;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes5.dex */
public class XoodyakEngine extends AEADBaseEngine {
    private static final int ModeHash = 1;
    private static final int ModeKeyed = 0;
    private static final int PhaseDown = 1;
    private static final int PhaseUp = 2;
    private static final int[] RC = {88, 56, 960, 208, 288, 20, 96, 44, FaceDetector.NUM_BOXES, 240, 416, 18};
    private static final int f_bPrime_1 = 47;
    private byte[] K;
    private byte aadcd;
    private boolean encrypted;
    private byte[] iv;
    private int mode;
    private int phase;
    private final byte[] state;

    public XoodyakEngine() {
        this.algorithmName = "Xoodyak AEAD";
        this.MAC_SIZE = 16;
        this.IV_SIZE = 16;
        this.KEY_SIZE = 16;
        this.BlockSize = 24;
        this.AADBufferSize = 44;
        this.state = new byte[48];
        setInnerMembers(AEADBaseEngine.ProcessingBufferType.Immediate, AEADBaseEngine.AADOperatorType.Default, AEADBaseEngine.DataOperatorType.Counter);
    }

    private void AbsorbAny(byte[] bArr, int i2, int i3, int i4) {
        if (this.phase != 2) {
            up(this.mode, this.state, 0);
        }
        int i5 = i2;
        int i6 = i4;
        while (true) {
            int iMin = Math.min(i3, this.AADBufferSize);
            byte[] bArr2 = bArr;
            down(this.mode, this.state, bArr2, i5, iMin, i6);
            this.phase = 1;
            i5 += iMin;
            i3 -= iMin;
            if (i3 == 0) {
                return;
            }
            i6 = 0;
            bArr = bArr2;
        }
    }

    private static void down(int i2, byte[] bArr, byte[] bArr2, int i3, int i4, int i5) {
        Bytes.xorTo(i4, bArr2, i3, bArr);
        bArr[i4] = (byte) (bArr[i4] ^ 1);
        int i6 = bArr[47];
        if (i2 == 1) {
            i5 &= 1;
        }
        bArr[47] = (byte) (i6 ^ i5);
    }

    public static void down(XoodyakDigest.Friend friend, int i2, byte[] bArr, byte[] bArr2, int i3, int i4, int i5) {
        if (friend == null) {
            throw new NullPointerException("This method is only for use by XoodyakDigest");
        }
        down(i2, bArr, bArr2, i3, i4, i5);
    }

    private static void up(int i2, byte[] bArr, int i3) {
        if (i2 != 1) {
            bArr[47] = (byte) (bArr[47] ^ i3);
        }
        int iLittleEndianToInt = Pack.littleEndianToInt(bArr, 0);
        int iLittleEndianToInt2 = Pack.littleEndianToInt(bArr, 4);
        int iLittleEndianToInt3 = Pack.littleEndianToInt(bArr, 8);
        int i4 = 12;
        int iLittleEndianToInt4 = Pack.littleEndianToInt(bArr, 12);
        int iLittleEndianToInt5 = Pack.littleEndianToInt(bArr, 16);
        int iLittleEndianToInt6 = Pack.littleEndianToInt(bArr, 20);
        int iLittleEndianToInt7 = Pack.littleEndianToInt(bArr, 24);
        int iLittleEndianToInt8 = Pack.littleEndianToInt(bArr, 28);
        int iLittleEndianToInt9 = Pack.littleEndianToInt(bArr, 32);
        int i5 = 0;
        int i6 = iLittleEndianToInt8;
        int iRotateLeft = iLittleEndianToInt9;
        int iLittleEndianToInt10 = Pack.littleEndianToInt(bArr, 36);
        int iLittleEndianToInt11 = Pack.littleEndianToInt(bArr, 40);
        int iLittleEndianToInt12 = Pack.littleEndianToInt(bArr, 44);
        while (i5 < i4) {
            int i7 = (iLittleEndianToInt ^ iLittleEndianToInt5) ^ iRotateLeft;
            int i8 = (iLittleEndianToInt2 ^ iLittleEndianToInt6) ^ iLittleEndianToInt10;
            int i9 = i5;
            int i10 = (iLittleEndianToInt3 ^ iLittleEndianToInt7) ^ iLittleEndianToInt11;
            int i11 = iLittleEndianToInt12;
            int i12 = (iLittleEndianToInt4 ^ i6) ^ i11;
            int i13 = iLittleEndianToInt11;
            int iRotateLeft2 = Integers.rotateLeft(i12, 5) ^ Integers.rotateLeft(i12, 14);
            int iRotateLeft3 = Integers.rotateLeft(i7, 5) ^ Integers.rotateLeft(i7, 14);
            int iRotateLeft4 = Integers.rotateLeft(i8, 5) ^ Integers.rotateLeft(i8, 14);
            int iRotateLeft5 = Integers.rotateLeft(i10, 5) ^ Integers.rotateLeft(i10, 14);
            int i14 = iLittleEndianToInt ^ iRotateLeft2;
            int i15 = iLittleEndianToInt5 ^ iRotateLeft2;
            int i16 = iRotateLeft ^ iRotateLeft2;
            int i17 = iLittleEndianToInt2 ^ iRotateLeft3;
            int i18 = iLittleEndianToInt6 ^ iRotateLeft3;
            int i19 = iRotateLeft3 ^ iLittleEndianToInt10;
            int i20 = iLittleEndianToInt3 ^ iRotateLeft4;
            int i21 = iLittleEndianToInt7 ^ iRotateLeft4;
            int i22 = iLittleEndianToInt4 ^ iRotateLeft5;
            int i23 = i6 ^ iRotateLeft5;
            int iRotateLeft6 = Integers.rotateLeft(i16, 11);
            int iRotateLeft7 = Integers.rotateLeft(i19, 11);
            int iRotateLeft8 = Integers.rotateLeft(i13 ^ iRotateLeft4, 11);
            int iRotateLeft9 = Integers.rotateLeft(i11 ^ iRotateLeft5, 11);
            int i24 = i14 ^ RC[i9];
            int i25 = ((~i23) & iRotateLeft6) ^ i24;
            int i26 = ((~i15) & iRotateLeft7) ^ i17;
            int i27 = ((~i18) & iRotateLeft8) ^ i20;
            int i28 = ((~i21) & iRotateLeft9) ^ i22;
            int i29 = ((~iRotateLeft6) & i24) ^ i23;
            int i30 = i15 ^ ((~iRotateLeft7) & i17);
            int i31 = ((~iRotateLeft8) & i20) ^ i18;
            int i32 = ((~iRotateLeft9) & i22) ^ i21;
            int i33 = iRotateLeft6 ^ ((~i24) & i23);
            int i34 = iRotateLeft7 ^ ((~i17) & i15);
            int i35 = iRotateLeft8 ^ ((~i20) & i18);
            int i36 = iRotateLeft9 ^ ((~i22) & i21);
            iLittleEndianToInt5 = Integers.rotateLeft(i29, 1);
            int iRotateLeft10 = Integers.rotateLeft(i30, 1);
            int iRotateLeft11 = Integers.rotateLeft(i31, 1);
            int iRotateLeft12 = Integers.rotateLeft(i32, 1);
            iRotateLeft = Integers.rotateLeft(i35, 8);
            iLittleEndianToInt10 = Integers.rotateLeft(i36, 8);
            iLittleEndianToInt11 = Integers.rotateLeft(i33, 8);
            iLittleEndianToInt12 = Integers.rotateLeft(i34, 8);
            iLittleEndianToInt = i25;
            iLittleEndianToInt6 = iRotateLeft10;
            iLittleEndianToInt3 = i27;
            i4 = 12;
            iLittleEndianToInt7 = iRotateLeft11;
            i5 = i9 + 1;
            iLittleEndianToInt2 = i26;
            i6 = iRotateLeft12;
            iLittleEndianToInt4 = i28;
        }
        Pack.intToLittleEndian(iLittleEndianToInt, bArr, 0);
        Pack.intToLittleEndian(iLittleEndianToInt2, bArr, 4);
        Pack.intToLittleEndian(iLittleEndianToInt3, bArr, 8);
        Pack.intToLittleEndian(iLittleEndianToInt4, bArr, 12);
        Pack.intToLittleEndian(iLittleEndianToInt5, bArr, 16);
        Pack.intToLittleEndian(iLittleEndianToInt6, bArr, 20);
        Pack.intToLittleEndian(iLittleEndianToInt7, bArr, 24);
        Pack.intToLittleEndian(i6, bArr, 28);
        Pack.intToLittleEndian(iRotateLeft, bArr, 32);
        Pack.intToLittleEndian(iLittleEndianToInt10, bArr, 36);
        Pack.intToLittleEndian(iLittleEndianToInt11, bArr, 40);
        Pack.intToLittleEndian(iLittleEndianToInt12, bArr, 44);
    }

    public static void up(XoodyakDigest.Friend friend, int i2, byte[] bArr, int i3) {
        if (friend == null) {
            throw new NullPointerException("This method is only for use by XoodyakDigest");
        }
        up(i2, bArr, i3);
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
        this.iv = bArr2;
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
        AbsorbAny(bArr, i2, this.AADBufferSize, this.aadcd);
        this.aadcd = (byte) 0;
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processBufferDecrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
        up(this.mode, this.state, this.encrypted ? 0 : 128);
        Bytes.xor(this.BlockSize, this.state, bArr, i2, bArr2, i3);
        down(this.mode, this.state, bArr2, i3, this.BlockSize, 0);
        this.phase = 1;
        this.encrypted = true;
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processBufferEncrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
        up(this.mode, this.state, this.encrypted ? 0 : 128);
        Bytes.xor(this.BlockSize, this.state, bArr, i2, bArr2, i3);
        down(this.mode, this.state, bArr, i2, this.BlockSize, 0);
        this.phase = 1;
        this.encrypted = true;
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
        AbsorbAny(this.m_aad, 0, this.m_aadPos, this.aadcd);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processFinalBlock(byte[] bArr, int i2) {
        if (this.m_bufPos != 0 || !this.encrypted) {
            up(this.mode, this.state, this.encrypted ? 0 : 128);
            Bytes.xor(this.m_bufPos, this.state, this.m_buf, 0, bArr, i2);
            if (this.forEncryption) {
                down(this.mode, this.state, this.m_buf, 0, this.m_bufPos, 0);
            } else {
                down(this.mode, this.state, bArr, i2, this.m_bufPos, 0);
            }
            this.phase = 1;
        }
        up(this.mode, this.state, 64);
        System.arraycopy(this.state, 0, this.mac, 0, this.MAC_SIZE);
        this.phase = 2;
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ void reset() {
        super.reset();
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void reset(boolean z2) {
        super.reset(z2);
        Arrays.fill(this.state, (byte) 0);
        this.encrypted = false;
        this.phase = 2;
        this.aadcd = (byte) 3;
        byte[] bArr = this.K;
        int length = bArr.length;
        int length2 = this.iv.length;
        byte[] bArr2 = new byte[this.AADBufferSize];
        this.mode = 0;
        System.arraycopy(bArr, 0, bArr2, 0, length);
        System.arraycopy(this.iv, 0, bArr2, length, length2);
        int i2 = length + length2;
        bArr2[i2] = (byte) length2;
        AbsorbAny(bArr2, 0, i2 + 1, 2);
    }
}
