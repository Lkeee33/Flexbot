package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractCompositeHashFunction extends AbstractHashFunction {
    private static final long serialVersionUID = 0;
    public final HashFunction[] functions;

    /* JADX INFO: renamed from: com.google.common.hash.AbstractCompositeHashFunction$1, reason: invalid class name */
    public final class AnonymousClass1 implements Hasher {
        public final /* synthetic */ AbstractCompositeHashFunction this$0;
        public final /* synthetic */ Hasher[] val$hashers;

        public AnonymousClass1(AbstractCompositeHashFunction abstractCompositeHashFunction, Hasher[] hasherArr) {
            this.val$hashers = hasherArr;
            this.this$0 = abstractCompositeHashFunction;
        }

        @Override // com.google.common.hash.Hasher
        public final HashCode hash() {
            return this.this$0.makeHash(this.val$hashers);
        }

        @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        public final Hasher putByte(byte b2) {
            for (Hasher hasher : this.val$hashers) {
                hasher.putByte(b2);
            }
            return this;
        }

        @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        public final /* bridge */ /* synthetic */ PrimitiveSink putByte(byte b2) {
            putByte(b2);
            return this;
        }

        @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        public final Hasher putBytes(int i2, int i3, byte[] bArr) {
            for (Hasher hasher : this.val$hashers) {
                hasher.putBytes(i2, i3, bArr);
            }
            return this;
        }

        @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        public final Hasher putBytes(byte[] bArr) {
            for (Hasher hasher : this.val$hashers) {
                hasher.putBytes(bArr);
            }
            return this;
        }

        @Override // com.google.common.hash.PrimitiveSink
        public final /* bridge */ /* synthetic */ PrimitiveSink putBytes(int i2, int i3, byte[] bArr) {
            putBytes(i2, i3, bArr);
            return this;
        }

        @Override // com.google.common.hash.PrimitiveSink
        public final /* bridge */ /* synthetic */ PrimitiveSink putBytes(byte[] bArr) {
            putBytes(bArr);
            return this;
        }

        @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        public final Hasher putInt(int i2) {
            for (Hasher hasher : this.val$hashers) {
                hasher.putInt(i2);
            }
            return this;
        }

        @Override // com.google.common.hash.PrimitiveSink
        public final /* bridge */ /* synthetic */ PrimitiveSink putInt(int i2) {
            putInt(i2);
            return this;
        }

        @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        public final Hasher putLong(long j2) {
            for (Hasher hasher : this.val$hashers) {
                hasher.putLong(j2);
            }
            return this;
        }

        @Override // com.google.common.hash.PrimitiveSink
        public final /* bridge */ /* synthetic */ PrimitiveSink putLong(long j2) {
            putLong(j2);
            return this;
        }

        @Override // com.google.common.hash.Hasher
        public final Hasher putString(CharSequence charSequence, Charset charset) {
            for (Hasher hasher : this.val$hashers) {
                hasher.putString(charSequence, charset);
            }
            return this;
        }

        @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        public final Hasher putUnencodedChars(CharSequence charSequence) {
            for (Hasher hasher : this.val$hashers) {
                hasher.putUnencodedChars(charSequence);
            }
            return this;
        }

        @Override // com.google.common.hash.PrimitiveSink
        public final /* bridge */ /* synthetic */ PrimitiveSink putUnencodedChars(CharSequence charSequence) {
            putUnencodedChars(charSequence);
            return this;
        }
    }

    public AbstractCompositeHashFunction(HashFunction... hashFunctionArr) {
        for (HashFunction hashFunction : hashFunctionArr) {
            Preconditions.checkNotNull(hashFunction);
        }
        this.functions = hashFunctionArr;
    }

    public abstract HashCode makeHash(Hasher[] hasherArr);

    @Override // com.google.common.hash.HashFunction
    public final Hasher newHasher() {
        HashFunction[] hashFunctionArr = this.functions;
        int length = hashFunctionArr.length;
        Hasher[] hasherArr = new Hasher[length];
        for (int i2 = 0; i2 < length; i2++) {
            hasherArr[i2] = hashFunctionArr[i2].newHasher();
        }
        return new AnonymousClass1(this, hasherArr);
    }

    @Override // com.google.common.hash.AbstractHashFunction, com.google.common.hash.HashFunction
    public final Hasher newHasher(int i2) {
        Preconditions.checkArgument(i2 >= 0);
        HashFunction[] hashFunctionArr = this.functions;
        int length = hashFunctionArr.length;
        Hasher[] hasherArr = new Hasher[length];
        for (int i3 = 0; i3 < length; i3++) {
            hasherArr[i3] = hashFunctionArr[i3].newHasher(i2);
        }
        return new AnonymousClass1(this, hasherArr);
    }
}
