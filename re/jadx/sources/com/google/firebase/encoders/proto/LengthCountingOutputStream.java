package com.google.firebase.encoders.proto;

import androidx.annotation.NonNull;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes14.dex */
public final class LengthCountingOutputStream extends OutputStream {
    public long length = 0;

    @Override // java.io.OutputStream
    public final void write(int i2) {
        this.length++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.length += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(@NonNull byte[] bArr, int i2, int i3) {
        int i4;
        if (i2 < 0 || i2 > bArr.length || i3 < 0 || (i4 = i2 + i3) > bArr.length || i4 < 0) {
            throw new IndexOutOfBoundsException();
        }
        this.length += (long) i3;
    }
}
