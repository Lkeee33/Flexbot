package com.amazon.device.utils.det;

import android.util.Log;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.ByteBuffer;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes23.dex */
public class MfbsInputStream extends InputStream {
    private static final String NEW_LINE = "\n";
    private ByteBuffer body;
    private UnsafeByteArrayOutputStream byteStream;
    private OutputStream compressedByteStream;
    private ByteBuffer header;
    private Writer logFileWriter;
    private BufferedReader mBufferedReader;

    public static class UnsafeByteArrayOutputStream extends ByteArrayOutputStream {
        private UnsafeByteArrayOutputStream() {
        }

        public byte[] getBuf() {
            return ((ByteArrayOutputStream) this).buf;
        }

        public int getCount() {
            return ((ByteArrayOutputStream) this).count;
        }
    }

    private MfbsInputStream() throws IOException {
        this.byteStream = new UnsafeByteArrayOutputStream();
        this.compressedByteStream = new GZIPOutputStream(this.byteStream);
        this.logFileWriter = new BufferedWriter(new OutputStreamWriter(this.compressedByteStream));
    }

    public MfbsInputStream(BufferedReader bufferedReader) throws IOException {
        this();
        this.mBufferedReader = bufferedReader;
    }

    private static ByteBuffer headerBuffer(int i2, String str) {
        return ByteBuffer.wrap(("\nFiles: messages.0\n------------------\nMFBS/1.0 1\n\nContent-Type: text/plain\nContent-Encoding: " + str + "\nContent-Length: " + i2 + "\nContent-Name: Content\n\n").getBytes());
    }

    @Override // java.io.InputStream
    public int available() {
        return this.body.remaining() + this.header.remaining();
    }

    public Writer getLogFileWriter() {
        return this.logFileWriter;
    }

    public void pump() throws IOException {
        ByteBuffer byteBufferWrap;
        while (true) {
            try {
                try {
                    String line = this.mBufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    this.logFileWriter.write(line + "\n");
                } catch (IOException e2) {
                    Log.e("pump", "Error while writing to log/crash file. File with partial information would be uploaded", e2);
                    this.logFileWriter.flush();
                    this.compressedByteStream.close();
                    this.header = headerBuffer(this.byteStream.getCount(), "GZIP");
                    byteBufferWrap = ByteBuffer.wrap(this.byteStream.getBuf(), 0, this.byteStream.getCount());
                }
            } catch (Throwable th) {
                this.logFileWriter.flush();
                this.compressedByteStream.close();
                this.header = headerBuffer(this.byteStream.getCount(), "GZIP");
                this.body = ByteBuffer.wrap(this.byteStream.getBuf(), 0, this.byteStream.getCount());
                this.header.mark();
                this.body.mark();
                throw th;
            }
        }
        this.logFileWriter.flush();
        this.compressedByteStream.close();
        this.header = headerBuffer(this.byteStream.getCount(), "GZIP");
        byteBufferWrap = ByteBuffer.wrap(this.byteStream.getBuf(), 0, this.byteStream.getCount());
        this.body = byteBufferWrap;
        this.header.mark();
        this.body.mark();
    }

    @Override // java.io.InputStream
    public int read() {
        byte b2;
        if (this.header.hasRemaining()) {
            b2 = this.header.get();
        } else {
            if (!this.body.hasRemaining()) {
                return -1;
            }
            b2 = this.body.get();
        }
        return b2 & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) {
        int iMin = Math.min(i3, this.header.remaining());
        if (iMin > 0) {
            this.header.get(bArr, i2, iMin);
        }
        int iMin2 = Math.min(i3 - iMin, this.body.remaining());
        if (iMin2 > 0) {
            this.body.get(bArr, i2 + iMin, iMin2);
        }
        int i4 = iMin + iMin2;
        if (i4 > 0) {
            return i4;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.header.reset();
        this.body.reset();
    }
}
