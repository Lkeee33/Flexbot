package aws.smithy.kotlin.runtime.io;

import aws.smithy.kotlin.runtime.io.internal.ConvertKt;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;

/* JADX INFO: compiled from: SdkBufferJVM.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Laws/smithy/kotlin/runtime/io/SdkBuffer;", "Laws/smithy/kotlin/runtime/io/SdkBufferedSource;", "Laws/smithy/kotlin/runtime/io/SdkBufferedSink;", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SdkBuffer implements SdkBufferedSource, SdkBufferedSink {
    public final Buffer inner;

    public SdkBuffer() {
        this(new Buffer());
    }

    public SdkBuffer(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.inner = buffer;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        this.inner.getClass();
    }

    @Override // aws.smithy.kotlin.runtime.io.SdkBufferedSink
    public final void emit() {
        this.inner.getClass();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SdkBuffer)) {
            return false;
        }
        return Intrinsics.areEqual(this.inner, ((SdkBuffer) obj).inner);
    }

    @Override // aws.smithy.kotlin.runtime.io.SdkBufferedSource
    public final boolean exhausted() {
        return this.inner.exhausted();
    }

    @Override // aws.smithy.kotlin.runtime.io.SdkSink
    public final void flush() {
        this.inner.getClass();
    }

    @Override // aws.smithy.kotlin.runtime.io.SdkBufferedSink
    public final SdkBuffer getBuffer() {
        return this;
    }

    public final int hashCode() {
        return this.inner.hashCode();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        this.inner.getClass();
        return true;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer dst) {
        Intrinsics.checkNotNullParameter(dst, "dst");
        return this.inner.read(dst);
    }

    @Override // aws.smithy.kotlin.runtime.io.SdkBufferedSource
    public final int read(byte[] sink, int i2, int i3) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return this.inner.read(sink, i2, i3);
    }

    @Override // aws.smithy.kotlin.runtime.io.SdkSource
    public final long read(long j2, SdkBuffer sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return this.inner.read(sink.inner, j2);
    }

    @Override // aws.smithy.kotlin.runtime.io.SdkBufferedSource
    public final byte[] readByteArray() {
        Buffer buffer = this.inner;
        return buffer.readByteArray(buffer.size);
    }

    public final String toString() {
        return this.inner.toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer src) {
        Intrinsics.checkNotNullParameter(src, "src");
        return this.inner.write(src);
    }

    @Override // aws.smithy.kotlin.runtime.io.SdkSink
    public final void write(long j2, SdkBuffer source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.inner.write(ConvertKt.toOkio(source), j2);
    }

    @Override // aws.smithy.kotlin.runtime.io.SdkBufferedSink
    public final void write(byte[] source, int i2, int i3) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.inner.write(source, i2, i3);
    }

    @Override // aws.smithy.kotlin.runtime.io.SdkBufferedSink
    public final long writeAll(SdkSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return this.inner.writeAll(ConvertKt.toOkio(source));
    }

    @Override // aws.smithy.kotlin.runtime.io.SdkBufferedSink
    public final void writeUtf8(int i2, int i3, String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.inner.m23048writeUtf8(i2, i3, string);
    }
}
