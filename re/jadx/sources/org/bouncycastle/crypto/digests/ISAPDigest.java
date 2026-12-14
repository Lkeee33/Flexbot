package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.engines.AsconPermutationFriend;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes28.dex */
public class ISAPDigest extends BufferBaseDigest {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AsconPermutationFriend.AsconPermutation f9125p;

    public static class Friend {
        private static final Friend INSTANCE = new Friend();

        private Friend() {
        }

        public static Friend getFriend(AsconBaseDigest.Friend friend) {
            if (friend != null) {
                return INSTANCE;
            }
            throw new NullPointerException("This method is only for use by AsconBaseDigest");
        }
    }

    public ISAPDigest() {
        super(BufferBaseDigest.ProcessingBufferType.Immediate, 8);
        this.f9125p = AsconPermutationFriend.getAsconPermutation(Friend.INSTANCE);
        this.DigestSize = 32;
        this.algorithmName = "ISAP Hash";
        reset();
    }

    @Override // org.bouncycastle.crypto.digests.BufferBaseDigest, org.bouncycastle.crypto.Digest
    public /* bridge */ /* synthetic */ int doFinal(byte[] bArr, int i2) {
        return super.doFinal(bArr, i2);
    }

    @Override // org.bouncycastle.crypto.digests.BufferBaseDigest
    public void finish(byte[] bArr, int i2) {
        this.f9125p.x0 ^= 128 << ((7 - this.m_bufPos) << 3);
        while (true) {
            int i3 = this.m_bufPos;
            if (i3 <= 0) {
                break;
            }
            AsconPermutationFriend.AsconPermutation asconPermutation = this.f9125p;
            long j2 = asconPermutation.x0;
            byte[] bArr2 = this.m_buf;
            int i4 = i3 - 1;
            this.m_bufPos = i4;
            asconPermutation.x0 = j2 ^ ((((long) bArr2[i4]) & 255) << ((7 - i4) << 3));
        }
        for (int i5 = 0; i5 < 4; i5++) {
            this.f9125p.p(12);
            Pack.longToBigEndian(this.f9125p.x0, bArr, i2);
            i2 += 8;
        }
    }

    @Override // org.bouncycastle.crypto.digests.BufferBaseDigest, org.bouncycastle.crypto.Digest
    public /* bridge */ /* synthetic */ String getAlgorithmName() {
        return super.getAlgorithmName();
    }

    @Override // org.bouncycastle.crypto.digests.BufferBaseDigest, org.bouncycastle.crypto.ExtendedDigest
    public /* bridge */ /* synthetic */ int getByteLength() {
        return super.getByteLength();
    }

    @Override // org.bouncycastle.crypto.digests.BufferBaseDigest, org.bouncycastle.crypto.Digest
    public /* bridge */ /* synthetic */ int getDigestSize() {
        return super.getDigestSize();
    }

    @Override // org.bouncycastle.crypto.digests.BufferBaseDigest
    public void processBytes(byte[] bArr, int i2) {
        AsconPermutationFriend.AsconPermutation asconPermutation = this.f9125p;
        asconPermutation.x0 = Pack.bigEndianToLong(bArr, i2) ^ asconPermutation.x0;
        this.f9125p.p(12);
    }

    @Override // org.bouncycastle.crypto.digests.BufferBaseDigest, org.bouncycastle.crypto.Digest
    public void reset() {
        super.reset();
        this.f9125p.set(-1255492011513352131L, -8380609354527731710L, -5437372128236807582L, 4834782570098516968L, 3787428097924915520L);
    }

    @Override // org.bouncycastle.crypto.digests.BufferBaseDigest, org.bouncycastle.crypto.Digest
    public /* bridge */ /* synthetic */ void update(byte b2) {
        super.update(b2);
    }

    @Override // org.bouncycastle.crypto.digests.BufferBaseDigest, org.bouncycastle.crypto.Digest
    public /* bridge */ /* synthetic */ void update(byte[] bArr, int i2, int i3) {
        super.update(bArr, i2, i3);
    }
}
