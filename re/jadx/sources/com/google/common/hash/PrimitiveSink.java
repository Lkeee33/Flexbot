package com.google.common.hash;

/* JADX INFO: loaded from: classes12.dex */
public interface PrimitiveSink {
    PrimitiveSink putByte(byte b2);

    PrimitiveSink putBytes(int i2, int i3, byte[] bArr);

    PrimitiveSink putBytes(byte[] bArr);

    PrimitiveSink putInt(int i2);

    PrimitiveSink putLong(long j2);

    PrimitiveSink putUnencodedChars(CharSequence charSequence);
}
