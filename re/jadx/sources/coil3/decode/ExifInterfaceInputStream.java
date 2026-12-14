package coil3.decode;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ExifUtils.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ExifInterfaceInputStream extends InputStream {
    public int availableBytes = 1073741824;
    public final InputStream delegate;

    public ExifInterfaceInputStream(InputStream inputStream) {
        this.delegate = inputStream;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.availableBytes;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.delegate.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i2 = this.delegate.read();
        if (i2 == -1) {
            this.availableBytes = 0;
        }
        return i2;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        int i2 = this.delegate.read(bArr);
        if (i2 == -1) {
            this.availableBytes = 0;
        }
        return i2;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = this.delegate.read(bArr, i2, i3);
        if (i4 == -1) {
            this.availableBytes = 0;
        }
        return i4;
    }

    @Override // java.io.InputStream
    public final long skip(long j2) {
        return this.delegate.skip(j2);
    }
}
