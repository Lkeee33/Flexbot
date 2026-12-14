package org.jmrtd.io;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes21.dex */
public class PositionInputStream extends InputStream {
    private static final Logger LOGGER = Logger.getLogger("org.jmrtd");
    private static final long MARK_NOT_SET = -1;
    private InputStream carrier;
    private long position = 0;
    private long markedPosition = -1;

    public PositionInputStream(InputStream inputStream) {
        this.carrier = inputStream;
    }

    public long getPosition() {
        return this.position;
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i2) {
        this.carrier.mark(i2);
        this.markedPosition = this.position;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.carrier.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i2 = this.carrier.read();
        if (i2 >= 0) {
            this.position++;
        }
        return i2;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = this.carrier.read(bArr, i2, i3);
        this.position += (long) i4;
        return i4;
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.carrier.reset();
        this.position = this.markedPosition;
    }

    @Override // java.io.InputStream
    public long skip(long j2) throws IOException {
        long jSkip = this.carrier.skip(j2);
        if (jSkip <= 0) {
            Logger logger = LOGGER;
            StringBuilder sb = new StringBuilder("Carrier (");
            sb.append(this.carrier.getClass().getCanonicalName());
            sb.append(")'s skip(");
            sb.append(j2);
            FloatFloatMap$$ExternalSyntheticOutline1.m(jSkip, ") only skipped ", ", position = ", sb);
            sb.append(this.position);
            logger.warning(sb.toString());
        }
        this.position += jSkip;
        return jSkip;
    }
}
