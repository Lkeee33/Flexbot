package net.sf.scuba.tlv;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes20.dex */
public class TLVInputStream extends InputStream {
    private static final Logger LOGGER = Logger.getLogger("net.sf.scuba.tlv");
    private static final int MAX_BUFFER_LENGTH = 65535;
    private int bufferSize;
    private DataInputStream inputStream;
    private TLVInputState markedState;
    private final InputStream originalInputStream;
    private TLVInputState state;

    public TLVInputStream(InputStream inputStream) {
        this.bufferSize = 0;
        try {
            if ((inputStream instanceof BufferedInputStream) || (inputStream instanceof ByteArrayInputStream)) {
                this.bufferSize = inputStream.available();
            }
        } catch (IOException e2) {
            LOGGER.log(Level.WARNING, "Exception reading from stream", (Throwable) e2);
        }
        this.originalInputStream = inputStream;
        this.inputStream = inputStream instanceof DataInputStream ? (DataInputStream) inputStream : new DataInputStream(inputStream);
        this.state = new TLVInputState();
        this.markedState = null;
    }

    private long skipValue() throws IOException {
        if (this.state.isAtStartOfTag() || this.state.isAtStartOfLength()) {
            return 0L;
        }
        return skip(this.state.getValueBytesLeft());
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.inputStream.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.inputStream.close();
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i2) {
        this.inputStream.mark(i2);
        this.markedState = new TLVInputState(this.state);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.inputStream.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i2 = this.inputStream.read();
        if (i2 < 0) {
            return -1;
        }
        this.state.updateValueBytesProcessed(1);
        return i2;
    }

    public int readLength() throws IOException {
        if (!this.state.isAtStartOfLength()) {
            throw new IllegalStateException("Not at start of length");
        }
        int unsignedByte = this.inputStream.readUnsignedByte();
        int i2 = 1;
        if ((unsignedByte & 128) != 0) {
            int i3 = unsignedByte & 127;
            int unsignedByte2 = 0;
            int i4 = 1;
            for (int i5 = 0; i5 < i3; i5++) {
                i4++;
                unsignedByte2 = (unsignedByte2 << 8) | this.inputStream.readUnsignedByte();
            }
            unsignedByte = unsignedByte2;
            i2 = i4;
        }
        this.state.setLengthProcessed(unsignedByte, i2);
        return unsignedByte;
    }

    public int readTag() throws IOException {
        if (!this.state.isAtStartOfTag() && !this.state.isProcessingValue()) {
            throw new IllegalStateException("Not at start of tag");
        }
        int unsignedByte = this.inputStream.readUnsignedByte();
        int i2 = 1;
        while (true) {
            if (unsignedByte != 0 && unsignedByte != 255) {
                break;
            }
            unsignedByte = this.inputStream.readUnsignedByte();
            i2++;
        }
        if ((unsignedByte & 31) == 31) {
            int unsignedByte2 = this.inputStream.readUnsignedByte();
            while (true) {
                i2++;
                if ((unsignedByte2 & 128) != 128) {
                    break;
                }
                unsignedByte = (unsignedByte << 8) | (unsignedByte2 & 127);
                unsignedByte2 = this.inputStream.readUnsignedByte();
            }
            unsignedByte = (unsignedByte << 8) | (unsignedByte2 & 127);
        }
        this.state.setTagProcessed(unsignedByte, i2);
        return unsignedByte;
    }

    public byte[] readValue() throws IOException {
        if (!this.state.isProcessingValue()) {
            throw new IllegalStateException("Not yet processing value!");
        }
        int length = this.state.getLength();
        byte[] bArr = new byte[length];
        this.inputStream.readFully(bArr);
        this.state.updateValueBytesProcessed(length);
        return bArr;
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        if (!markSupported()) {
            throw new IOException("mark/reset not supported");
        }
        this.inputStream.reset();
        this.state = this.markedState;
        this.markedState = null;
    }

    @Override // java.io.InputStream
    public long skip(long j2) throws IOException {
        if (j2 <= 0) {
            return 0L;
        }
        long jSkip = this.inputStream.skip(j2);
        this.state.updateValueBytesProcessed((int) jSkip);
        return jSkip;
    }

    public void skipToTag(int i2) throws IOException {
        while (true) {
            if (!this.state.isAtStartOfTag()) {
                if (this.state.isAtStartOfLength()) {
                    readLength();
                    if (TLVUtil.isPrimitive(this.state.getTag())) {
                        skipValue();
                    }
                } else if (TLVUtil.isPrimitive(this.state.getTag())) {
                    skipValue();
                }
            }
            int tag = readTag();
            if (tag == i2) {
                return;
            }
            if (TLVUtil.isPrimitive(tag)) {
                if (((int) skipValue()) < readLength()) {
                    return;
                }
            }
        }
    }

    public String toString() {
        return this.state.toString();
    }
}
