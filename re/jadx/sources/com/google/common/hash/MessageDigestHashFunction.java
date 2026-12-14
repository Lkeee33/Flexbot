package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
public final class MessageDigestHashFunction extends AbstractHashFunction implements Serializable {
    public final int bytes;
    public final MessageDigest prototype;
    public final boolean supportsClone;
    public final String toString;

    public static final class MessageDigestHasher extends AbstractByteHasher {
        public final int bytes;
        public final MessageDigest digest;
        public boolean done;

        public MessageDigestHasher(MessageDigest messageDigest, int i2) {
            this.digest = messageDigest;
            this.bytes = i2;
        }

        @Override // com.google.common.hash.Hasher
        public final HashCode hash() {
            Preconditions.checkState(!this.done, "Cannot re-use a Hasher after calling hash() on it");
            this.done = true;
            MessageDigest messageDigest = this.digest;
            int digestLength = messageDigest.getDigestLength();
            int i2 = this.bytes;
            return i2 == digestLength ? HashCode.fromBytesNoCopy(messageDigest.digest()) : HashCode.fromBytesNoCopy(Arrays.copyOf(messageDigest.digest(), i2));
        }

        @Override // com.google.common.hash.AbstractByteHasher
        public final void update(byte b2) {
            Preconditions.checkState(!this.done, "Cannot re-use a Hasher after calling hash() on it");
            this.digest.update(b2);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        public final void update(byte[] bArr, int i2, int i3) {
            Preconditions.checkState(!this.done, "Cannot re-use a Hasher after calling hash() on it");
            this.digest.update(bArr, i2, i3);
        }
    }

    public MessageDigestHashFunction(String str, String str2) {
        MessageDigest messageDigest = getMessageDigest(str);
        this.prototype = messageDigest;
        this.bytes = messageDigest.getDigestLength();
        this.toString = (String) Preconditions.checkNotNull(str2);
        this.supportsClone = supportsClone(messageDigest);
    }

    private static MessageDigest getMessageDigest(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    private static boolean supportsClone(MessageDigest messageDigest) {
        try {
            messageDigest.clone();
            return true;
        } catch (CloneNotSupportedException unused) {
            return false;
        }
    }

    @Override // com.google.common.hash.HashFunction
    public final int bits() {
        return this.bytes * 8;
    }

    @Override // com.google.common.hash.HashFunction
    public final Hasher newHasher() {
        boolean z2 = this.supportsClone;
        int i2 = this.bytes;
        MessageDigest messageDigest = this.prototype;
        if (z2) {
            try {
                return new MessageDigestHasher((MessageDigest) messageDigest.clone(), i2);
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new MessageDigestHasher(getMessageDigest(messageDigest.getAlgorithm()), i2);
    }

    public final String toString() {
        return this.toString;
    }
}
