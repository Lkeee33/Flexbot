package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.engines.AsconPermutationFriend;

/* JADX INFO: loaded from: classes28.dex */
abstract class AsconBaseDigest extends BufferBaseDigest {
    protected int ASCON_PB_ROUNDS;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    AsconPermutationFriend.AsconPermutation f9121p;

    public static class Friend {
        private static final Friend INSTANCE = new Friend();

        private Friend() {
        }
    }

    public AsconBaseDigest() {
        super(BufferBaseDigest.ProcessingBufferType.Immediate, 8);
        this.ASCON_PB_ROUNDS = 12;
        this.f9121p = AsconPermutationFriend.getAsconPermutation(ISAPDigest.Friend.getFriend(Friend.INSTANCE));
        this.DigestSize = 32;
    }

    public void ensureSufficientOutputBuffer(byte[] bArr, int i2, int i3) {
        if (i2 + i3 > bArr.length) {
            throw new OutputLengthException("output buffer is too short");
        }
    }

    @Override // org.bouncycastle.crypto.digests.BufferBaseDigest
    public void finish(byte[] bArr, int i2) {
        padAndAbsorb();
        squeeze(bArr, i2, this.DigestSize);
    }

    public int hash(byte[] bArr, int i2, int i3) {
        ensureSufficientOutputBuffer(bArr, i2, i3);
        padAndAbsorb();
        squeeze(bArr, i2, i3);
        return i3;
    }

    public abstract long loadBytes(byte[] bArr, int i2);

    public abstract long loadBytes(byte[] bArr, int i2, int i3);

    public abstract long pad(int i2);

    public void padAndAbsorb() {
        this.f9121p.x0 ^= loadBytes(this.m_buf, 0, this.m_bufPos) ^ pad(this.m_bufPos);
        this.f9121p.p(12);
    }

    @Override // org.bouncycastle.crypto.digests.BufferBaseDigest
    public void processBytes(byte[] bArr, int i2) {
        AsconPermutationFriend.AsconPermutation asconPermutation = this.f9121p;
        asconPermutation.x0 = loadBytes(bArr, i2) ^ asconPermutation.x0;
        this.f9121p.p(this.ASCON_PB_ROUNDS);
    }

    public abstract void setBytes(long j2, byte[] bArr, int i2);

    public abstract void setBytes(long j2, byte[] bArr, int i2, int i3);

    public void squeeze(byte[] bArr, int i2, int i3) {
        int i4 = i2;
        int i5 = i3;
        while (i5 > this.BlockSize) {
            setBytes(this.f9121p.x0, bArr, i4);
            this.f9121p.p(this.ASCON_PB_ROUNDS);
            int i6 = this.BlockSize;
            i4 += i6;
            i5 -= i6;
        }
        setBytes(this.f9121p.x0, bArr, i4, i5);
    }
}
