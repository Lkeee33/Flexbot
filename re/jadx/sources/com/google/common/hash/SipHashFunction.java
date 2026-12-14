package com.google.common.hash;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes12.dex */
public final class SipHashFunction extends AbstractHashFunction implements Serializable {
    static final HashFunction SIP_HASH_24 = new SipHashFunction(506097522914230528L, 1084818905618843912L);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3325d;
    public final long k0;
    public final long k1;

    public static final class SipHasher extends AbstractStreamingHasher {
        private static final int CHUNK_SIZE = 8;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f3326b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3327c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3328d;
        public long finalM;
        public long v0;
        public long v1;
        public long v2;
        public long v3;

        public SipHasher(int i2, int i3, long j2, long j3) {
            super(8);
            this.f3326b = 0L;
            this.finalM = 0L;
            this.f3327c = i2;
            this.f3328d = i3;
            this.v0 = 8317987319222330741L ^ j2;
            this.v1 = 7237128888997146477L ^ j3;
            this.v2 = 7816392313619706465L ^ j2;
            this.v3 = 8387220255154660723L ^ j3;
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        public final HashCode makeHash() {
            long j2 = this.finalM ^ (this.f3326b << 56);
            this.finalM = j2;
            this.v3 ^= j2;
            sipRound(this.f3327c);
            this.v0 = j2 ^ this.v0;
            this.v2 ^= 255;
            sipRound(this.f3328d);
            return HashCode.fromLong(((this.v0 ^ this.v1) ^ this.v2) ^ this.v3);
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        public final void process(ByteBuffer byteBuffer) {
            this.f3326b += 8;
            long j2 = byteBuffer.getLong();
            this.v3 ^= j2;
            sipRound(this.f3327c);
            this.v0 = j2 ^ this.v0;
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        public final void processRemaining(ByteBuffer byteBuffer) {
            this.f3326b += (long) byteBuffer.remaining();
            int i2 = 0;
            while (byteBuffer.hasRemaining()) {
                this.finalM ^= (((long) byteBuffer.get()) & 255) << i2;
                i2 += 8;
            }
        }

        public final void sipRound(int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                long j2 = this.v0;
                long j3 = this.v1;
                this.v0 = j2 + j3;
                this.v2 += this.v3;
                this.v1 = Long.rotateLeft(j3, 13);
                long jRotateLeft = Long.rotateLeft(this.v3, 16);
                long j4 = this.v1;
                long j5 = this.v0;
                this.v1 = j4 ^ j5;
                this.v3 = jRotateLeft ^ this.v2;
                long jRotateLeft2 = Long.rotateLeft(j5, 32);
                long j6 = this.v2;
                long j7 = this.v1;
                this.v2 = j6 + j7;
                this.v0 = jRotateLeft2 + this.v3;
                this.v1 = Long.rotateLeft(j7, 17);
                long jRotateLeft3 = Long.rotateLeft(this.v3, 21);
                long j8 = this.v1;
                long j9 = this.v2;
                this.v1 = j8 ^ j9;
                this.v3 = jRotateLeft3 ^ this.v0;
                this.v2 = Long.rotateLeft(j9, 32);
            }
        }
    }

    public SipHashFunction(long j2, long j3) {
        Preconditions.checkArgument(true, "The number of SipRound iterations (c=%s) during Compression must be positive.", 2);
        Preconditions.checkArgument(true, "The number of SipRound iterations (d=%s) during Finalization must be positive.", 4);
        this.f3324c = 2;
        this.f3325d = 4;
        this.k0 = j2;
        this.k1 = j3;
    }

    @Override // com.google.common.hash.HashFunction
    public final int bits() {
        return 64;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SipHashFunction)) {
            return false;
        }
        SipHashFunction sipHashFunction = (SipHashFunction) obj;
        return this.f3324c == sipHashFunction.f3324c && this.f3325d == sipHashFunction.f3325d && this.k0 == sipHashFunction.k0 && this.k1 == sipHashFunction.k1;
    }

    public final int hashCode() {
        return (int) ((((long) ((SipHashFunction.class.hashCode() ^ this.f3324c) ^ this.f3325d)) ^ this.k0) ^ this.k1);
    }

    @Override // com.google.common.hash.HashFunction
    public final Hasher newHasher() {
        return new SipHasher(this.f3324c, this.f3325d, this.k0, this.k1);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Hashing.sipHash");
        sb.append(this.f3324c);
        sb.append("");
        sb.append(this.f3325d);
        sb.append("(");
        sb.append(this.k0);
        sb.append(", ");
        return PendingValue$$ExternalSyntheticOutline0.m(this.k1, CrashDetailKeys.CLOSED_PARENTHESIS, sb);
    }
}
