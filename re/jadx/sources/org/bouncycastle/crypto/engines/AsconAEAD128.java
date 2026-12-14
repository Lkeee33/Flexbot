package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes5.dex */
public class AsconAEAD128 extends AsconBaseEngine {
    public AsconAEAD128() {
        this.BlockSize = 16;
        this.AADBufferSize = 16;
        this.MAC_SIZE = 16;
        this.IV_SIZE = 16;
        this.KEY_SIZE = 16;
        this.ASCON_IV = 17594342703105L;
        this.algorithmName = "Ascon-AEAD128";
        this.nr = 8;
        this.dsep = Long.MIN_VALUE;
        setInnerMembers(AEADBaseEngine.ProcessingBufferType.Immediate, AEADBaseEngine.AADOperatorType.Default, AEADBaseEngine.DataOperatorType.Default);
    }

    private void finishData(AEADBaseEngine.State state) {
        AsconPermutationFriend.AsconPermutation asconPermutation = this.f9136p;
        asconPermutation.x2 ^= this.K0;
        asconPermutation.x3 ^= this.K1;
        asconPermutation.p(12);
        AsconPermutationFriend.AsconPermutation asconPermutation2 = this.f9136p;
        asconPermutation2.x3 ^= this.K0;
        asconPermutation2.x4 ^= this.K1;
        this.m_state = state;
    }

    @Override // org.bouncycastle.crypto.engines.AsconBaseEngine
    public void ascon_aeadinit() {
        this.f9136p.set(this.ASCON_IV, this.K0, this.K1, this.N0, this.N1);
        this.f9136p.p(12);
        AsconPermutationFriend.AsconPermutation asconPermutation = this.f9136p;
        asconPermutation.x3 ^= this.K0;
        asconPermutation.x4 ^= this.K1;
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ int doFinal(byte[] bArr, int i2) throws InvalidCipherTextException, IllegalStateException {
        return super.doFinal(bArr, i2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ String getAlgorithmName() {
        return super.getAlgorithmName();
    }

    @Override // org.bouncycastle.crypto.engines.AsconBaseEngine
    public String getAlgorithmVersion() {
        return "v1.3";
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
        this.K0 = Pack.littleEndianToLong(bArr, 0);
        this.K1 = Pack.littleEndianToLong(bArr, 8);
        this.N0 = Pack.littleEndianToLong(bArr2, 0);
        this.N1 = Pack.littleEndianToLong(bArr2, 8);
    }

    @Override // org.bouncycastle.crypto.engines.AsconBaseEngine
    public long loadBytes(byte[] bArr, int i2) {
        return Pack.littleEndianToLong(bArr, i2);
    }

    @Override // org.bouncycastle.crypto.engines.AsconBaseEngine
    public long pad(int i2) {
        return 1 << (i2 << 3);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ void processAADByte(byte b2) {
        super.processAADByte(b2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ void processAADBytes(byte[] bArr, int i2, int i3) {
        super.processAADBytes(bArr, i2, i3);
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
        if (this.m_aadPos == this.BlockSize) {
            this.f9136p.x0 ^= loadBytes(this.m_aad, 0);
            this.f9136p.x1 ^= loadBytes(this.m_aad, 8);
            this.m_aadPos -= this.BlockSize;
            this.f9136p.p(this.nr);
        }
        Arrays.fill(this.m_aad, this.m_aadPos, this.AADBufferSize, (byte) 0);
        if (this.m_aadPos < 8) {
            this.f9136p.x0 ^= Pack.littleEndianToLong(this.m_aad, 0) ^ pad(this.m_aadPos);
            return;
        }
        this.f9136p.x0 ^= Pack.littleEndianToLong(this.m_aad, 0);
        AsconPermutationFriend.AsconPermutation asconPermutation = this.f9136p;
        asconPermutation.x1 = (Pack.littleEndianToLong(this.m_aad, 8) ^ pad(this.m_aadPos)) ^ asconPermutation.x1;
    }

    @Override // org.bouncycastle.crypto.engines.AsconBaseEngine
    public void processFinalDecrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
        if (i2 >= 8) {
            long jLittleEndianToLong = Pack.littleEndianToLong(bArr, 0);
            int i4 = i2 - 8;
            long jLittleEndianToLong2 = Pack.littleEndianToLong(bArr, 8, i4);
            Pack.longToLittleEndian(this.f9136p.x0 ^ jLittleEndianToLong, bArr2, i3);
            Pack.longToLittleEndian(this.f9136p.x1 ^ jLittleEndianToLong2, bArr2, i3 + 8, i4);
            AsconPermutationFriend.AsconPermutation asconPermutation = this.f9136p;
            asconPermutation.x0 = jLittleEndianToLong;
            long j2 = (asconPermutation.x1 & (-(1 << (i4 << 3)))) | jLittleEndianToLong2;
            asconPermutation.x1 = j2;
            asconPermutation.x1 = j2 ^ pad(i4);
        } else {
            if (i2 != 0) {
                long jLittleEndianToLong3 = Pack.littleEndianToLong(bArr, 0, i2);
                Pack.longToLittleEndian(this.f9136p.x0 ^ jLittleEndianToLong3, bArr2, i3, i2);
                AsconPermutationFriend.AsconPermutation asconPermutation2 = this.f9136p;
                asconPermutation2.x0 = (asconPermutation2.x0 & (-(1 << (i2 << 3)))) | jLittleEndianToLong3;
            }
            this.f9136p.x0 ^= pad(i2);
        }
        finishData(AEADBaseEngine.State.DecFinal);
    }

    @Override // org.bouncycastle.crypto.engines.AsconBaseEngine
    public void processFinalEncrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
        if (i2 >= 8) {
            this.f9136p.x0 ^= Pack.littleEndianToLong(bArr, 0);
            int i4 = i2 - 8;
            this.f9136p.x1 ^= Pack.littleEndianToLong(bArr, 8, i4);
            Pack.longToLittleEndian(this.f9136p.x0, bArr2, i3);
            Pack.longToLittleEndian(this.f9136p.x1, bArr2, i3 + 8);
            this.f9136p.x1 ^= pad(i4);
        } else {
            if (i2 != 0) {
                this.f9136p.x0 ^= Pack.littleEndianToLong(bArr, 0, i2);
                Pack.longToLittleEndian(this.f9136p.x0, bArr2, i3, i2);
            }
            this.f9136p.x0 ^= pad(i2);
        }
        finishData(AEADBaseEngine.State.EncFinal);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ void reset() {
        super.reset();
    }

    @Override // org.bouncycastle.crypto.engines.AsconBaseEngine
    public void setBytes(long j2, byte[] bArr, int i2) {
        Pack.longToLittleEndian(j2, bArr, i2);
    }
}
