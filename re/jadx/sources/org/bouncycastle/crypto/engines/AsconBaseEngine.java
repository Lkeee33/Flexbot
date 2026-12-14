package org.bouncycastle.crypto.engines;

/* JADX INFO: loaded from: classes5.dex */
abstract class AsconBaseEngine extends AEADBaseEngine {
    protected long ASCON_IV;
    protected long K0;
    protected long K1;
    protected long N0;
    protected long N1;
    protected long dsep;
    protected int nr;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    AsconPermutationFriend.AsconPermutation f9136p = new AsconPermutationFriend.AsconPermutation();

    public abstract void ascon_aeadinit();

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void finishAAD(AEADBaseEngine.State state, boolean z2) {
        int i2 = this.m_state.ord;
        if (i2 == 2 || i2 == 6) {
            processFinalAAD();
            this.f9136p.p(this.nr);
        }
        this.f9136p.x4 ^= this.dsep;
        this.m_aadPos = 0;
        this.m_state = state;
    }

    public abstract String getAlgorithmVersion();

    public abstract long loadBytes(byte[] bArr, int i2);

    public abstract long pad(int i2);

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processBufferAAD(byte[] bArr, int i2) {
        this.f9136p.x0 ^= loadBytes(bArr, i2);
        if (this.BlockSize == 16) {
            AsconPermutationFriend.AsconPermutation asconPermutation = this.f9136p;
            asconPermutation.x1 = loadBytes(bArr, i2 + 8) ^ asconPermutation.x1;
        }
        this.f9136p.p(this.nr);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processBufferDecrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
        long jLoadBytes = loadBytes(bArr, i2);
        setBytes(this.f9136p.x0 ^ jLoadBytes, bArr2, i3);
        this.f9136p.x0 = jLoadBytes;
        if (this.BlockSize == 16) {
            long jLoadBytes2 = loadBytes(bArr, i2 + 8);
            setBytes(this.f9136p.x1 ^ jLoadBytes2, bArr2, i3 + 8);
            this.f9136p.x1 = jLoadBytes2;
        }
        this.f9136p.p(this.nr);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processBufferEncrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
        this.f9136p.x0 ^= loadBytes(bArr, i2);
        setBytes(this.f9136p.x0, bArr2, i3);
        if (this.BlockSize == 16) {
            AsconPermutationFriend.AsconPermutation asconPermutation = this.f9136p;
            asconPermutation.x1 = loadBytes(bArr, i2 + 8) ^ asconPermutation.x1;
            setBytes(this.f9136p.x1, bArr2, i3 + 8);
        }
        this.f9136p.p(this.nr);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processFinalBlock(byte[] bArr, int i2) {
        if (this.forEncryption) {
            processFinalEncrypt(this.m_buf, this.m_bufPos, bArr, i2);
        } else {
            processFinalDecrypt(this.m_buf, this.m_bufPos, bArr, i2);
        }
        setBytes(this.f9136p.x3, this.mac, 0);
        setBytes(this.f9136p.x4, this.mac, 8);
    }

    public abstract void processFinalDecrypt(byte[] bArr, int i2, byte[] bArr2, int i3);

    public abstract void processFinalEncrypt(byte[] bArr, int i2, byte[] bArr2, int i3);

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void reset(boolean z2) {
        super.reset(z2);
        ascon_aeadinit();
    }

    public abstract void setBytes(long j2, byte[] bArr, int i2);
}
