package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractHashFunction implements HashFunction {
    @Override // com.google.common.hash.HashFunction
    public HashCode hashBytes(int i2, byte[] bArr) {
        Preconditions.checkPositionIndexes(0, i2, bArr.length);
        return newHasher(i2).putBytes(0, i2, bArr).hash();
    }

    @Override // com.google.common.hash.HashFunction
    public HashCode hashString(String str, Charset charset) {
        return newHasher().putString(str, charset).hash();
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher newHasher(int i2) {
        Preconditions.checkArgument(i2 >= 0, "expectedInputSize must be >= 0 but was %s", i2);
        return newHasher();
    }
}
