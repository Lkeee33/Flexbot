package org.bouncycastle.pqc.crypto.lms;

import org.bouncycastle.crypto.Digest;

/* JADX INFO: loaded from: classes21.dex */
class SeedDerive {
    private final byte[] I;
    private final Digest digest;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9470j;
    private final byte[] masterSeed;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f9471q;

    public SeedDerive(byte[] bArr, byte[] bArr2, Digest digest) {
        this.I = bArr;
        this.masterSeed = bArr2;
        this.digest = digest;
    }

    public void deriveSeed(byte[] bArr, boolean z2) {
        deriveSeed(bArr, z2, 0);
    }

    public void deriveSeed(byte[] bArr, boolean z2, int i2) {
        deriveSeed(bArr, i2);
        if (z2) {
            this.f9470j++;
        }
    }

    public byte[] deriveSeed(byte[] bArr, int i2) {
        if (bArr.length - i2 < this.digest.getDigestSize()) {
            throw new IllegalArgumentException("target length is less than digest size.");
        }
        Digest digest = this.digest;
        byte[] bArr2 = this.I;
        digest.update(bArr2, 0, bArr2.length);
        this.digest.update((byte) (this.f9471q >>> 24));
        this.digest.update((byte) (this.f9471q >>> 16));
        this.digest.update((byte) (this.f9471q >>> 8));
        this.digest.update((byte) this.f9471q);
        this.digest.update((byte) (this.f9470j >>> 8));
        this.digest.update((byte) this.f9470j);
        this.digest.update((byte) -1);
        Digest digest2 = this.digest;
        byte[] bArr3 = this.masterSeed;
        digest2.update(bArr3, 0, bArr3.length);
        this.digest.doFinal(bArr, i2);
        return bArr;
    }

    public byte[] getI() {
        return this.I;
    }

    public int getJ() {
        return this.f9470j;
    }

    public byte[] getMasterSeed() {
        return this.masterSeed;
    }

    public int getQ() {
        return this.f9471q;
    }

    public void setJ(int i2) {
        this.f9470j = i2;
    }

    public void setQ(int i2) {
        this.f9471q = i2;
    }
}
