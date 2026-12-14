package org.bouncycastle.pqc.crypto.mldsa;

import org.bouncycastle.crypto.digests.SHAKEDigest;

/* JADX INFO: loaded from: classes21.dex */
abstract class Symmetric {
    final int stream128BlockBytes;
    final int stream256BlockBytes;

    public static class ShakeSymmetric extends Symmetric {
        private final SHAKEDigest digest128;
        private final SHAKEDigest digest256;

        public ShakeSymmetric() {
            super(168, 136);
            this.digest128 = new SHAKEDigest(128);
            this.digest256 = new SHAKEDigest(256);
        }

        private void streamInit(SHAKEDigest sHAKEDigest, byte[] bArr, short s2) {
            sHAKEDigest.reset();
            sHAKEDigest.update(bArr, 0, bArr.length);
            sHAKEDigest.update(new byte[]{(byte) s2, (byte) (s2 >> 8)}, 0, 2);
        }

        @Override // org.bouncycastle.pqc.crypto.mldsa.Symmetric
        public void stream128init(byte[] bArr, short s2) {
            streamInit(this.digest128, bArr, s2);
        }

        @Override // org.bouncycastle.pqc.crypto.mldsa.Symmetric
        public void stream128squeezeBlocks(byte[] bArr, int i2, int i3) {
            this.digest128.doOutput(bArr, i2, i3);
        }

        @Override // org.bouncycastle.pqc.crypto.mldsa.Symmetric
        public void stream256init(byte[] bArr, short s2) {
            streamInit(this.digest256, bArr, s2);
        }

        @Override // org.bouncycastle.pqc.crypto.mldsa.Symmetric
        public void stream256squeezeBlocks(byte[] bArr, int i2, int i3) {
            this.digest256.doOutput(bArr, i2, i3);
        }
    }

    public Symmetric(int i2, int i3) {
        this.stream128BlockBytes = i2;
        this.stream256BlockBytes = i3;
    }

    public abstract void stream128init(byte[] bArr, short s2);

    public abstract void stream128squeezeBlocks(byte[] bArr, int i2, int i3);

    public abstract void stream256init(byte[] bArr, short s2);

    public abstract void stream256squeezeBlocks(byte[] bArr, int i2, int i3);
}
