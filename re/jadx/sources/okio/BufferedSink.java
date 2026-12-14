package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import kotlin.Deprecated;

/* JADX INFO: compiled from: BufferedSink.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface BufferedSink extends Sink, WritableByteChannel {
    @Deprecated
    Buffer buffer();

    BufferedSink emit() throws IOException;

    BufferedSink emitCompleteSegments() throws IOException;

    @Override // okio.Sink, java.io.Flushable
    void flush() throws IOException;

    Buffer getBuffer();

    OutputStream outputStream();

    BufferedSink write(int i2, int i3, byte[] bArr) throws IOException;

    BufferedSink write(ByteString byteString) throws IOException;

    BufferedSink write(byte[] bArr) throws IOException;

    long writeAll(Source source) throws IOException;

    BufferedSink writeByte(int i2) throws IOException;

    BufferedSink writeDecimalLong(long j2) throws IOException;

    BufferedSink writeHexadecimalUnsignedLong(long j2) throws IOException;

    BufferedSink writeInt(int i2) throws IOException;

    BufferedSink writeShort(int i2) throws IOException;

    BufferedSink writeUtf8(int i2, int i3, String str) throws IOException;

    BufferedSink writeUtf8(String str) throws IOException;
}
