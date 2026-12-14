package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes5.dex */
public class AsconEngine extends AsconBaseEngine {
    private long K2;
    private final AsconParameters asconParameters;

    public enum AsconParameters {
        ascon80pq,
        ascon128a,
        ascon128
    }

    public AsconEngine(AsconParameters asconParameters) {
        String str;
        this.asconParameters = asconParameters;
        this.MAC_SIZE = 16;
        this.IV_SIZE = 16;
        int iOrdinal = asconParameters.ordinal();
        if (iOrdinal == 0) {
            this.KEY_SIZE = 20;
            this.BlockSize = 8;
            this.ASCON_IV = -6899501409222262784L;
            str = "Ascon-80pq AEAD";
        } else if (iOrdinal == 1) {
            this.KEY_SIZE = 16;
            this.BlockSize = 16;
            this.ASCON_IV = -9187330011336540160L;
            str = "Ascon-128a AEAD";
        } else {
            if (iOrdinal != 2) {
                throw new IllegalArgumentException("invalid parameter setting for ASCON AEAD");
            }
            this.KEY_SIZE = 16;
            this.BlockSize = 8;
            this.ASCON_IV = -9205344418435956736L;
            str = "Ascon-128 AEAD";
        }
        this.algorithmName = str;
        int i2 = this.BlockSize;
        this.nr = i2 == 8 ? 6 : 8;
        this.AADBufferSize = i2;
        this.dsep = 1L;
        setInnerMembers(AEADBaseEngine.ProcessingBufferType.Immediate, AEADBaseEngine.AADOperatorType.Default, AEADBaseEngine.DataOperatorType.Default);
    }

    @Override // org.bouncycastle.crypto.engines.AsconBaseEngine
    public void ascon_aeadinit() {
        this.f9136p.set(this.ASCON_IV, this.K1, this.K2, this.N0, this.N1);
        if (this.KEY_SIZE == 20) {
            this.f9136p.x0 ^= this.K0;
        }
        this.f9136p.p(12);
        if (this.KEY_SIZE == 20) {
            this.f9136p.x2 ^= this.K0;
        }
        AsconPermutationFriend.AsconPermutation asconPermutation = this.f9136p;
        asconPermutation.x3 ^= this.K1;
        asconPermutation.x4 ^= this.K2;
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ int doFinal(byte[] bArr, int i2) throws InvalidCipherTextException, IllegalStateException {
        return super.doFinal(bArr, i2);
    }

    public void finishData(AEADBaseEngine.State state) {
        AsconPermutationFriend.AsconPermutation asconPermutation;
        long j2;
        long j3;
        int iOrdinal = this.asconParameters.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                asconPermutation = this.f9136p;
                asconPermutation.x2 ^= this.K1;
                j2 = asconPermutation.x3;
                j3 = this.K2;
            } else {
                if (iOrdinal != 2) {
                    throw new IllegalStateException();
                }
                AsconPermutationFriend.AsconPermutation asconPermutation2 = this.f9136p;
                asconPermutation2.x1 ^= this.K1;
                asconPermutation2.x2 ^= this.K2;
            }
            this.f9136p.p(12);
            AsconPermutationFriend.AsconPermutation asconPermutation3 = this.f9136p;
            asconPermutation3.x3 ^= this.K1;
            asconPermutation3.x4 ^= this.K2;
            this.m_state = state;
        }
        asconPermutation = this.f9136p;
        long j4 = asconPermutation.x1;
        long j5 = this.K0 << 32;
        long j6 = this.K1;
        asconPermutation.x1 = j4 ^ (j5 | (j6 >> 32));
        long j7 = asconPermutation.x2;
        long j8 = j6 << 32;
        long j9 = this.K2;
        asconPermutation.x2 = j7 ^ (j8 | (j9 >> 32));
        j2 = asconPermutation.x3;
        j3 = j9 << 32;
        asconPermutation.x3 = j2 ^ j3;
        this.f9136p.p(12);
        AsconPermutationFriend.AsconPermutation asconPermutation4 = this.f9136p;
        asconPermutation4.x3 ^= this.K1;
        asconPermutation4.x4 ^= this.K2;
        this.m_state = state;
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ String getAlgorithmName() {
        return super.getAlgorithmName();
    }

    @Override // org.bouncycastle.crypto.engines.AsconBaseEngine
    public String getAlgorithmVersion() {
        return "v1.2";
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
        long jBigEndianToLong;
        this.N0 = Pack.bigEndianToLong(bArr2, 0);
        this.N1 = Pack.bigEndianToLong(bArr2, 8);
        int i2 = this.KEY_SIZE;
        if (i2 == 16) {
            this.K1 = Pack.bigEndianToLong(bArr, 0);
            jBigEndianToLong = Pack.bigEndianToLong(bArr, 8);
        } else {
            if (i2 != 20) {
                throw new IllegalStateException();
            }
            this.K0 = Pack.bigEndianToInt(bArr, 0);
            this.K1 = Pack.bigEndianToLong(bArr, 4);
            jBigEndianToLong = Pack.bigEndianToLong(bArr, 12);
        }
        this.K2 = jBigEndianToLong;
    }

    @Override // org.bouncycastle.crypto.engines.AsconBaseEngine
    public long loadBytes(byte[] bArr, int i2) {
        return Pack.bigEndianToLong(bArr, i2);
    }

    @Override // org.bouncycastle.crypto.engines.AsconBaseEngine
    public long pad(int i2) {
        return 128 << (56 - (i2 << 3));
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
        byte[] bArr = this.m_aad;
        int i2 = this.m_aadPos;
        bArr[i2] = -128;
        if (i2 < 8) {
            AsconPermutationFriend.AsconPermutation asconPermutation = this.f9136p;
            asconPermutation.x0 = (((-1) << (56 - (this.m_aadPos << 3))) & Pack.bigEndianToLong(bArr, 0)) ^ asconPermutation.x0;
            return;
        }
        this.f9136p.x0 ^= Pack.bigEndianToLong(bArr, 0);
        AsconPermutationFriend.AsconPermutation asconPermutation2 = this.f9136p;
        asconPermutation2.x1 = (((-1) << (56 - ((this.m_aadPos - 8) << 3))) & Pack.bigEndianToLong(this.m_aad, 8)) ^ asconPermutation2.x1;
    }

    @Override // org.bouncycastle.crypto.engines.AsconBaseEngine
    public void processFinalDecrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
        if (i2 >= 8) {
            long jBigEndianToLong = Pack.bigEndianToLong(bArr, 0);
            AsconPermutationFriend.AsconPermutation asconPermutation = this.f9136p;
            long j2 = asconPermutation.x0 ^ jBigEndianToLong;
            asconPermutation.x0 = j2;
            Pack.longToBigEndian(j2, bArr2, i3);
            AsconPermutationFriend.AsconPermutation asconPermutation2 = this.f9136p;
            asconPermutation2.x0 = jBigEndianToLong;
            int i4 = i3 + 8;
            int i5 = i2 - 8;
            asconPermutation2.x1 ^= pad(i5);
            if (i5 != 0) {
                long jLittleEndianToLong_High = Pack.littleEndianToLong_High(bArr, 8, i5);
                AsconPermutationFriend.AsconPermutation asconPermutation3 = this.f9136p;
                long j3 = asconPermutation3.x1 ^ jLittleEndianToLong_High;
                asconPermutation3.x1 = j3;
                Pack.longToLittleEndian_High(j3, bArr2, i4, i5);
                AsconPermutationFriend.AsconPermutation asconPermutation4 = this.f9136p;
                asconPermutation4.x1 = (asconPermutation4.x1 & ((-1) >>> (i5 << 3))) ^ jLittleEndianToLong_High;
            }
        } else {
            this.f9136p.x0 ^= pad(i2);
            if (i2 != 0) {
                long jLittleEndianToLong_High2 = Pack.littleEndianToLong_High(bArr, 0, i2);
                AsconPermutationFriend.AsconPermutation asconPermutation5 = this.f9136p;
                long j4 = asconPermutation5.x0 ^ jLittleEndianToLong_High2;
                asconPermutation5.x0 = j4;
                Pack.longToLittleEndian_High(j4, bArr2, i3, i2);
                AsconPermutationFriend.AsconPermutation asconPermutation6 = this.f9136p;
                asconPermutation6.x0 = (asconPermutation6.x0 & ((-1) >>> (i2 << 3))) ^ jLittleEndianToLong_High2;
            }
        }
        finishData(AEADBaseEngine.State.DecFinal);
    }

    @Override // org.bouncycastle.crypto.engines.AsconBaseEngine
    public void processFinalEncrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
        long j2;
        if (i2 >= 8) {
            this.f9136p.x0 ^= Pack.bigEndianToLong(bArr, 0);
            Pack.longToBigEndian(this.f9136p.x0, bArr2, i3);
            i3 += 8;
            i2 -= 8;
            this.f9136p.x1 ^= pad(i2);
            if (i2 != 0) {
                this.f9136p.x1 ^= Pack.littleEndianToLong_High(bArr, 8, i2);
                j2 = this.f9136p.x1;
                Pack.longToLittleEndian_High(j2, bArr2, i3, i2);
            }
        } else {
            this.f9136p.x0 ^= pad(i2);
            if (i2 != 0) {
                this.f9136p.x0 ^= Pack.littleEndianToLong_High(bArr, 0, i2);
                j2 = this.f9136p.x0;
                Pack.longToLittleEndian_High(j2, bArr2, i3, i2);
            }
        }
        finishData(AEADBaseEngine.State.EncFinal);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ void reset() {
        super.reset();
    }

    @Override // org.bouncycastle.crypto.engines.AsconBaseEngine
    public void setBytes(long j2, byte[] bArr, int i2) {
        Pack.longToBigEndian(j2, bArr, i2);
    }
}
