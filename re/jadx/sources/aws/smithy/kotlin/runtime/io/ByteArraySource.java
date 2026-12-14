package aws.smithy.kotlin.runtime.io;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SdkIo.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ByteArraySource implements SdkSource {
    public final byte[] data;
    public int offset;

    public ByteArraySource(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // aws.smithy.kotlin.runtime.io.SdkSource
    public final long read(long j2, SdkBuffer sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        int i2 = this.offset;
        byte[] bArr = this.data;
        if (i2 >= bArr.length) {
            return -1L;
        }
        long jMin = Math.min(j2, ((long) bArr.length) - ((long) i2));
        int i3 = (int) jMin;
        sink.write(bArr, this.offset, i3);
        this.offset += i3;
        return jMin;
    }
}
