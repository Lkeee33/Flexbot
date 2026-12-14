package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.Xof;

/* JADX INFO: loaded from: classes28.dex */
abstract class AsconXofBase extends AsconBaseDigest implements Xof {
    private final byte[] buffer = new byte[this.BlockSize];
    private int bytesInBuffer;
    private boolean m_squeezing;

    private void ensureNoAbsorbWhileSqueezing(boolean z2) {
        if (z2) {
            throw new IllegalStateException("attempt to absorb while squeezing");
        }
    }

    public int doFinal(byte[] bArr, int i2, int i3) {
        int iDoOutput = doOutput(bArr, i2, i3);
        reset();
        return iDoOutput;
    }

    public int doOutput(byte[] bArr, int i2, int i3) {
        int iHash;
        ensureSufficientOutputBuffer(bArr, i2, i3);
        int i4 = this.bytesInBuffer;
        if (i4 != 0) {
            int i5 = this.BlockSize - i4;
            iHash = Math.min(i3, i4);
            System.arraycopy(this.buffer, i5, bArr, i2, iHash);
            this.bytesInBuffer -= iHash;
        } else {
            iHash = 0;
        }
        int i6 = i3 - iHash;
        int i7 = this.BlockSize;
        if (i6 >= i7) {
            iHash += hash(bArr, i2 + iHash, i6 - (i6 % i7));
        }
        if (iHash >= i3) {
            return iHash;
        }
        hash(this.buffer, 0, this.BlockSize);
        int i8 = i3 - iHash;
        System.arraycopy(this.buffer, 0, bArr, i2 + iHash, i8);
        this.bytesInBuffer = this.buffer.length - i8;
        return iHash + i8;
    }

    @Override // org.bouncycastle.crypto.digests.AsconBaseDigest
    public void padAndAbsorb() {
        if (this.m_squeezing) {
            this.f9121p.p(this.ASCON_PB_ROUNDS);
        } else {
            this.m_squeezing = true;
            super.padAndAbsorb();
        }
    }

    @Override // org.bouncycastle.crypto.digests.BufferBaseDigest, org.bouncycastle.crypto.Digest
    public void reset() {
        this.m_squeezing = false;
        this.bytesInBuffer = 0;
        super.reset();
    }

    @Override // org.bouncycastle.crypto.digests.BufferBaseDigest, org.bouncycastle.crypto.Digest
    public void update(byte b2) {
        ensureNoAbsorbWhileSqueezing(this.m_squeezing);
        super.update(b2);
    }

    @Override // org.bouncycastle.crypto.digests.BufferBaseDigest, org.bouncycastle.crypto.Digest
    public void update(byte[] bArr, int i2, int i3) {
        ensureNoAbsorbWhileSqueezing(this.m_squeezing);
        super.update(bArr, i2, i3);
    }
}
