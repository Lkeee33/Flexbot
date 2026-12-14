package com.google.common.hash;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes12.dex */
public interface HashFunction {
    int bits();

    HashCode hashBytes(int i2, byte[] bArr);

    HashCode hashString(String str, Charset charset);

    Hasher newHasher();

    Hasher newHasher(int i2);
}
