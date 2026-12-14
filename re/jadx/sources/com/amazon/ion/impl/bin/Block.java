package com.amazon.ion.impl.bin;

import java.io.Closeable;

/* JADX INFO: loaded from: classes24.dex */
abstract class Block implements Closeable {
    public final byte[] data;
    public int limit = 0;

    public Block(byte[] bArr) {
        this.data = bArr;
    }

    public final int capacity() {
        return this.data.length;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public final int remaining() {
        return this.data.length - this.limit;
    }

    public final void reset() {
        this.limit = 0;
    }
}
