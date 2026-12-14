package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes5.dex */
public class Grain128AEADEngine extends AEADBaseEngine {
    private static final int STATE_SIZE = 4;
    private final int[] authAcc;
    private final int[] authSr;
    private final int[] lfsr;
    private final int[] nfsr;
    private byte[] workingIV;
    private byte[] workingKey;

    public Grain128AEADEngine() {
        this.algorithmName = "Grain-128 AEAD";
        this.KEY_SIZE = 16;
        this.IV_SIZE = 12;
        this.MAC_SIZE = 8;
        this.lfsr = new int[4];
        this.nfsr = new int[4];
        this.authAcc = new int[2];
        this.authSr = new int[2];
        setInnerMembers(AEADBaseEngine.ProcessingBufferType.Immediate, AEADBaseEngine.AADOperatorType.Stream, AEADBaseEngine.DataOperatorType.StreamCipher);
    }

    private void absorbAadData(byte[] bArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            byte b2 = bArr[i2 + i4];
            for (int i5 = 0; i5 < 8; i5++) {
                shift();
                updateInternalState((b2 >> i5) & 1);
            }
        }
    }

    private int getByteKeyStream() {
        int output = getOutput();
        shift();
        return output;
    }

    private int getOutput() {
        int[] iArr = this.nfsr;
        int i2 = iArr[0];
        int i3 = i2 >>> 12;
        int i4 = iArr[1];
        int i5 = iArr[2];
        int i6 = i5 >>> 31;
        int[] iArr2 = this.lfsr;
        int i7 = iArr2[0];
        int i8 = iArr2[1];
        int i9 = iArr2[2];
        int i10 = (i7 >>> 20) & (i7 >>> 13);
        return (((((((((((i9 >>> 30) & (i3 & i6)) ^ (((i10 ^ ((i7 >>> 8) & i3)) ^ (i6 & (i8 >>> 10))) ^ ((i9 >>> 15) & (i8 >>> 28)))) ^ (i9 >>> 29)) ^ (i2 >>> 2)) ^ (i2 >>> 15)) ^ (i4 >>> 4)) ^ (i4 >>> 13)) ^ i5) ^ (i5 >>> 9)) ^ (i5 >>> 25)) & 1;
    }

    private int getOutputLFSR() {
        int[] iArr = this.lfsr;
        int i2 = iArr[0];
        int i3 = iArr[1] >>> 6;
        int i4 = iArr[2];
        return (iArr[3] ^ ((((i2 ^ (i2 >>> 7)) ^ i3) ^ (i4 >>> 6)) ^ (i4 >>> 17))) & 1;
    }

    private int getOutputNFSR() {
        int[] iArr = this.nfsr;
        int i2 = iArr[0];
        int i3 = i2 >>> 25;
        int i4 = iArr[1];
        int i5 = iArr[2];
        int i6 = ((i2 >>> 26) ^ i2) ^ (i4 >>> 24);
        return (((((((((((iArr[3] ^ (i6 ^ (i5 >>> 27))) ^ ((i2 & i5) >>> 3)) ^ ((i2 >>> 11) & (i2 >>> 13))) ^ ((i2 >>> 17) & (i2 >>> 18))) ^ ((i2 & i4) >>> 27)) ^ ((i4 >>> 8) & (i4 >>> 16))) ^ ((i4 >>> 29) & (i5 >>> 1))) ^ ((i5 >>> 4) & (i5 >>> 20))) ^ (((i2 >>> 22) & (i2 >>> 24)) & i3)) ^ (((i5 >>> 6) & (i5 >>> 14)) & (i5 >>> 18))) ^ ((((i5 >>> 24) & (i5 >>> 28)) & (i5 >>> 29)) & (i5 >>> 31))) & 1;
    }

    private void initGrain(int[] iArr) {
        for (int i2 = 0; i2 < 2; i2++) {
            for (int i3 = 0; i3 < 32; i3++) {
                iArr[i2] = iArr[i2] | (getByteKeyStream() << i3);
            }
        }
    }

    private void shift() {
        shift(this.nfsr, (getOutputNFSR() ^ this.lfsr[0]) & 1);
        shift(this.lfsr, getOutputLFSR() & 1);
    }

    private void shift(int[] iArr, int i2) {
        int i3 = iArr[0] >>> 1;
        int i4 = iArr[1];
        iArr[0] = i3 | (i4 << 31);
        int i5 = i4 >>> 1;
        int i6 = iArr[2];
        iArr[1] = i5 | (i6 << 31);
        int i7 = iArr[3];
        iArr[2] = (i6 >>> 1) | (i7 << 31);
        iArr[3] = (i7 >>> 1) | (i2 << 31);
    }

    private void updateInternalState(int i2) {
        int i3 = -i2;
        int[] iArr = this.authAcc;
        int i4 = iArr[0];
        int[] iArr2 = this.authSr;
        iArr[0] = i4 ^ (iArr2[0] & i3);
        iArr[1] = (i3 & iArr2[1]) ^ iArr[1];
        int byteKeyStream = getByteKeyStream();
        int[] iArr3 = this.authSr;
        int i5 = iArr3[0] >>> 1;
        int i6 = iArr3[1];
        iArr3[0] = i5 | (i6 << 31);
        iArr3[1] = (byteKeyStream << 31) | (i6 >>> 1);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ int doFinal(byte[] bArr, int i2) throws InvalidCipherTextException, IllegalStateException {
        return super.doFinal(bArr, i2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void finishAAD(AEADBaseEngine.State state, boolean z2) {
        finishAAD1(state);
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
    public int getUpdateOutputSize(int i2) {
        return getTotalBytesForUpdate(i2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ void init(boolean z2, CipherParameters cipherParameters) {
        super.init(z2, cipherParameters);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void init(byte[] bArr, byte[] bArr2) throws IllegalArgumentException {
        byte[] bArr3 = new byte[16];
        this.workingIV = bArr3;
        this.workingKey = bArr;
        System.arraycopy(bArr2, 0, bArr3, 0, this.IV_SIZE);
        byte[] bArr4 = this.workingIV;
        bArr4[12] = -1;
        bArr4[13] = -1;
        bArr4[14] = -1;
        bArr4[15] = 127;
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
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processBufferDecrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
        int len = this.dataOperator.getLen();
        for (int i4 = 0; i4 < len; i4++) {
            byte b2 = bArr[i2 + i4];
            byte byteKeyStream = 0;
            for (int i5 = 0; i5 < 8; i5++) {
                byteKeyStream = (byte) (byteKeyStream | ((((b2 >> i5) & 1) ^ getByteKeyStream()) << i5));
                updateInternalState((byteKeyStream >> i5) & 1);
            }
            bArr2[i3 + i4] = byteKeyStream;
        }
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processBufferEncrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
        int len = this.dataOperator.getLen();
        for (int i4 = 0; i4 < len; i4++) {
            byte b2 = bArr[i2 + i4];
            byte byteKeyStream = 0;
            for (int i5 = 0; i5 < 8; i5++) {
                int i6 = (b2 >> i5) & 1;
                byteKeyStream = (byte) (byteKeyStream | ((getByteKeyStream() ^ i6) << i5));
                updateInternalState(i6);
            }
            bArr2[i3 + i4] = byteKeyStream;
        }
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
        int i2;
        int i3;
        int len = this.aadOperator.getLen();
        byte[] bytes = ((AEADBaseEngine.StreamAADOperator) this.aadOperator).getBytes();
        byte[] bArr = new byte[5];
        if (len < 128) {
            i3 = 4;
            bArr[4] = (byte) len;
        } else {
            int i4 = len;
            int i5 = 5;
            while (true) {
                i2 = i5 - 1;
                bArr[i2] = (byte) i4;
                i4 >>>= 8;
                if (i4 == 0) {
                    break;
                } else {
                    i5 = i2;
                }
            }
            int i6 = i5 - 2;
            bArr[i6] = (byte) ((5 - i2) | 128);
            i3 = i6;
        }
        absorbAadData(bArr, i3, 5 - i3);
        absorbAadData(bytes, 0, len);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processFinalBlock(byte[] bArr, int i2) {
        int[] iArr = this.authAcc;
        int i3 = iArr[0];
        int[] iArr2 = this.authSr;
        iArr[0] = i3 ^ iArr2[0];
        iArr[1] = iArr2[1] ^ iArr[1];
        Pack.intToLittleEndian(iArr, this.mac, 0);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ void reset() {
        super.reset();
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void reset(boolean z2) {
        super.reset(z2);
        Pack.littleEndianToInt(this.workingKey, 0, this.nfsr);
        Pack.littleEndianToInt(this.workingIV, 0, this.lfsr);
        Arrays.clear(this.authAcc);
        Arrays.clear(this.authSr);
        for (int i2 = 0; i2 < 320; i2++) {
            int output = getOutput();
            shift(this.nfsr, ((getOutputNFSR() ^ this.lfsr[0]) ^ output) & 1);
            shift(this.lfsr, (output ^ getOutputLFSR()) & 1);
        }
        for (int i3 = 0; i3 < 8; i3++) {
            for (int i4 = 0; i4 < 8; i4++) {
                int output2 = getOutput();
                shift(this.nfsr, (((getOutputNFSR() ^ this.lfsr[0]) ^ output2) ^ (this.workingKey[i3] >> i4)) & 1);
                shift(this.lfsr, ((output2 ^ getOutputLFSR()) ^ (this.workingKey[i3 + 8] >> i4)) & 1);
            }
        }
        initGrain(this.authAcc);
        initGrain(this.authSr);
    }
}
