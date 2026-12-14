package com.google.common.hash;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes12.dex */
public interface Hasher extends PrimitiveSink {
    HashCode hash();

    @Override // com.google.common.hash.PrimitiveSink
    Hasher putByte(byte b2);

    @Override // com.google.common.hash.PrimitiveSink
    Hasher putBytes(int i2, int i3, byte[] bArr);

    @Override // com.google.common.hash.PrimitiveSink
    Hasher putBytes(byte[] bArr);

    @Override // com.google.common.hash.PrimitiveSink
    Hasher putInt(int i2);

    @Override // com.google.common.hash.PrimitiveSink
    Hasher putLong(long j2);

    Hasher putString(CharSequence charSequence, Charset charset);

    @Override // com.google.common.hash.PrimitiveSink
    Hasher putUnencodedChars(CharSequence charSequence);
}
