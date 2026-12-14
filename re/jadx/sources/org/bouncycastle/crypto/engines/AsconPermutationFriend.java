package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.digests.ISAPDigest;
import org.bouncycastle.util.Longs;

/* JADX INFO: loaded from: classes5.dex */
public class AsconPermutationFriend {

    public static class AsconPermutation {
        public long x0;
        public long x1;
        public long x2;
        public long x3;
        public long x4;

        public void p(int i2) {
            if (i2 == 12) {
                round(240L);
                round(225L);
                round(210L);
                round(195L);
            }
            if (i2 >= 8) {
                round(180L);
                round(165L);
            }
            round(150L);
            round(135L);
            round(120L);
            round(105L);
            round(90L);
            round(75L);
        }

        public void round(long j2) {
            long j3 = this.x2 ^ j2;
            this.x2 = j3;
            long j4 = this.x0;
            long j5 = this.x4;
            long j6 = j4 ^ j5;
            long j7 = this.x1;
            long j8 = j7 ^ j3;
            long j9 = j7 | j3;
            long j10 = this.x3;
            long j11 = ((j10 ^ j9) ^ j4) ^ (j7 & j6);
            long j12 = (j6 ^ (j9 | j10)) ^ ((j7 & j3) & j10);
            long j13 = ((~j10) & j5) ^ j8;
            long j14 = j8 ^ (j4 | (j10 ^ j5));
            long j15 = (j10 ^ (j5 | j7)) ^ (j4 & j7);
            this.x0 = Longs.rotateRight(j11, 28) ^ (Longs.rotateRight(j11, 19) ^ j11);
            this.x1 = (Longs.rotateRight(j12, 39) ^ j12) ^ Longs.rotateRight(j12, 61);
            this.x2 = ~((Longs.rotateRight(j13, 1) ^ j13) ^ Longs.rotateRight(j13, 6));
            this.x3 = (Longs.rotateRight(j14, 10) ^ j14) ^ Longs.rotateRight(j14, 17);
            this.x4 = Longs.rotateRight(j15, 41) ^ (Longs.rotateRight(j15, 7) ^ j15);
        }

        public void set(long j2, long j3, long j4, long j5, long j6) {
            this.x0 = j2;
            this.x1 = j3;
            this.x2 = j4;
            this.x3 = j5;
            this.x4 = j6;
        }
    }

    public static AsconPermutation getAsconPermutation(ISAPDigest.Friend friend) {
        if (friend != null) {
            return new AsconPermutation();
        }
        throw new NullPointerException("This method is only for use by ISAPDigest or Ascon Digest");
    }
}
