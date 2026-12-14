package org.apache.commons.compress.utils;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes20.dex */
public final class BitInputStream implements Closeable {
    private static final long[] MASKS = new long[64];
    private static final int MAXIMUM_CACHE_SIZE = 63;
    public long bitsCached;
    public int bitsCachedSize;
    public final ByteOrder byteOrder;
    public final CountingInputStream in;

    static {
        for (int i2 = 1; i2 <= 63; i2++) {
            long[] jArr = MASKS;
            jArr[i2] = (jArr[i2 - 1] << 1) + 1;
        }
    }

    public BitInputStream(InputStream inputStream) {
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        this.in = new CountingInputStream(inputStream);
        this.byteOrder = byteOrder;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.in.close();
    }

    public final long readBits(int i2) throws IOException {
        int i3;
        CountingInputStream countingInputStream;
        ByteOrder byteOrder;
        long j2;
        long j3;
        if (i2 < 0 || i2 > 63) {
            throw new IOException("count must not be negative or greater than 63");
        }
        while (true) {
            i3 = this.bitsCachedSize;
            countingInputStream = this.in;
            byteOrder = this.byteOrder;
            if (i3 >= i2 || i3 >= 57) {
                break;
            }
            long j4 = countingInputStream.read();
            if (j4 < 0) {
                return -1L;
            }
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.bitsCached |= j4 << this.bitsCachedSize;
            } else {
                this.bitsCached = (this.bitsCached << 8) | j4;
            }
            this.bitsCachedSize += 8;
        }
        if (i3 >= i2) {
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                long j5 = this.bitsCached;
                j2 = MASKS[i2] & j5;
                this.bitsCached = j5 >>> i2;
            } else {
                j2 = MASKS[i2] & (this.bitsCached >> (i3 - i2));
            }
            this.bitsCachedSize = i3 - i2;
            return j2;
        }
        int i4 = i2 - i3;
        int i5 = 8 - i4;
        long j6 = countingInputStream.read();
        if (j6 < 0) {
            return j6;
        }
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            long[] jArr = MASKS;
            this.bitsCached = ((jArr[i4] & j6) << this.bitsCachedSize) | this.bitsCached;
            j3 = jArr[i5] & (j6 >>> i4);
        } else {
            long j7 = this.bitsCached << i4;
            this.bitsCached = j7;
            long[] jArr2 = MASKS;
            this.bitsCached = j7 | ((j6 >>> i5) & jArr2[i4]);
            j3 = jArr2[i5] & j6;
        }
        long j8 = this.bitsCached & MASKS[i2];
        this.bitsCached = j3;
        this.bitsCachedSize = i5;
        return j8;
    }
}
