package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes12.dex */
public final class MacHashFunction extends AbstractHashFunction {
    public final int bits;
    public final Key key;
    public final Mac prototype;
    public final boolean supportsClone;
    public final String toString;

    public static final class MacHasher extends AbstractByteHasher {
        public boolean done;
        public final Mac mac;

        public MacHasher(Mac mac) {
            this.mac = mac;
        }

        @Override // com.google.common.hash.Hasher
        public final HashCode hash() {
            Preconditions.checkState(!this.done, "Cannot re-use a Hasher after calling hash() on it");
            this.done = true;
            return HashCode.fromBytesNoCopy(this.mac.doFinal());
        }

        @Override // com.google.common.hash.AbstractByteHasher
        public final void update(byte b2) {
            Preconditions.checkState(!this.done, "Cannot re-use a Hasher after calling hash() on it");
            this.mac.update(b2);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        public final void update(byte[] bArr) {
            Preconditions.checkState(!this.done, "Cannot re-use a Hasher after calling hash() on it");
            this.mac.update(bArr);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        public final void update(byte[] bArr, int i2, int i3) {
            Preconditions.checkState(!this.done, "Cannot re-use a Hasher after calling hash() on it");
            this.mac.update(bArr, i2, i3);
        }
    }

    public MacHashFunction(String str, Key key, String str2) {
        Mac mac = getMac(str, key);
        this.prototype = mac;
        this.key = (Key) Preconditions.checkNotNull(key);
        this.toString = (String) Preconditions.checkNotNull(str2);
        this.bits = mac.getMacLength() * 8;
        this.supportsClone = supportsClone(mac);
    }

    private static Mac getMac(String str, Key key) {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(key);
            return mac;
        } catch (InvalidKeyException e2) {
            throw new IllegalArgumentException(e2);
        } catch (NoSuchAlgorithmException e3) {
            throw new IllegalStateException(e3);
        }
    }

    private static boolean supportsClone(Mac mac) {
        try {
            mac.clone();
            return true;
        } catch (CloneNotSupportedException unused) {
            return false;
        }
    }

    @Override // com.google.common.hash.HashFunction
    public final int bits() {
        return this.bits;
    }

    @Override // com.google.common.hash.HashFunction
    public final Hasher newHasher() {
        boolean z2 = this.supportsClone;
        Mac mac = this.prototype;
        if (z2) {
            try {
                return new MacHasher((Mac) mac.clone());
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new MacHasher(getMac(mac.getAlgorithm(), this.key));
    }

    public final String toString() {
        return this.toString;
    }
}
