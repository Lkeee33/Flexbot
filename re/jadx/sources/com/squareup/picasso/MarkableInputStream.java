package com.squareup.picasso;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes19.dex */
public final class MarkableInputStream extends InputStream {
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    public long defaultMark = -1;
    public final InputStream in;
    public long limit;
    public long offset;
    public long reset;

    public MarkableInputStream(InputStream inputStream) {
        this.in = inputStream.markSupported() ? inputStream : new BufferedInputStream(inputStream, 4096);
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        return this.in.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.in.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i2) {
        this.defaultMark = savePosition(i2);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.in.markSupported();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i2 = this.in.read();
        if (i2 != -1) {
            this.offset++;
        }
        return i2;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        int i2 = this.in.read(bArr);
        if (i2 != -1) {
            this.offset += (long) i2;
        }
        return i2;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = this.in.read(bArr, i2, i3);
        if (i4 != -1) {
            this.offset += (long) i4;
        }
        return i4;
    }

    @Override // java.io.InputStream
    public final void reset() throws IOException {
        reset(this.defaultMark);
    }

    public final void reset(long j2) throws IOException {
        if (this.offset > this.limit || j2 < this.reset) {
            throw new IOException("Cannot reset");
        }
        this.in.reset();
        skip(this.reset, j2);
        this.offset = j2;
    }

    public final long savePosition(int i2) {
        long j2 = this.offset;
        long j3 = ((long) i2) + j2;
        long j4 = this.limit;
        if (j4 < j3) {
            try {
                long j5 = this.reset;
                InputStream inputStream = this.in;
                if (j5 >= j2 || j2 > j4) {
                    this.reset = j2;
                    inputStream.mark((int) (j3 - j2));
                } else {
                    inputStream.reset();
                    inputStream.mark((int) (j3 - this.reset));
                    skip(this.reset, this.offset);
                }
                this.limit = j3;
            } catch (IOException e2) {
                throw new IllegalStateException(ExifInterface$$ExternalSyntheticOutline0.m("Unable to mark: ", e2));
            }
        }
        return this.offset;
    }

    @Override // java.io.InputStream
    public final long skip(long j2) throws IOException {
        long jSkip = this.in.skip(j2);
        this.offset += jSkip;
        return jSkip;
    }

    public final void skip(long j2, long j3) throws IOException {
        while (j2 < j3) {
            long jSkip = this.in.skip(j3 - j2);
            if (jSkip == 0) {
                if (read() == -1) {
                    return;
                } else {
                    jSkip = 1;
                }
            }
            j2 += jSkip;
        }
    }
}
