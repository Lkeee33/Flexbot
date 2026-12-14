package aws.smithy.kotlin.runtime.io.internal;

import aws.smithy.kotlin.runtime.io.HashingSource;
import aws.smithy.kotlin.runtime.io.SdkBuffer;
import aws.smithy.kotlin.runtime.io.SdkSource;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.internal._BufferKt;

/* JADX INFO: compiled from: Observers.kt */
/* JADX INFO: loaded from: classes22.dex */
public abstract class SdkSourceObserver implements SdkSource {
    public final Buffer.UnsafeCursor cursor;
    public final SdkSource delegate;

    public SdkSourceObserver(SdkSource delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
        this.cursor = new Buffer.UnsafeCursor();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.delegate.close();
    }

    @Override // aws.smithy.kotlin.runtime.io.SdkSource
    public final long read(long j2, SdkBuffer sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Buffer okio2 = ConvertKt.toOkio(sink);
        long j3 = this.delegate.read(j2, sink);
        if (j3 <= 0) {
            return j3;
        }
        okio2.getClass();
        Buffer.UnsafeCursor unsafeCursor = this.cursor;
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        _BufferKt.commonReadUnsafe(okio2, unsafeCursor);
        try {
            long j4 = j3;
            for (int iSeek = unsafeCursor.seek(sink.inner.size - j3); j4 > 0 && iSeek > 0; iSeek = unsafeCursor.next()) {
                int iMin = Math.min(iSeek, (int) j4);
                byte[] data = unsafeCursor.data;
                if (data == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                int i2 = unsafeCursor.start;
                Intrinsics.checkNotNullParameter(data, "data");
                ((HashingSource) this).hash.update(data, i2, iMin);
                j4 -= (long) iMin;
            }
            unsafeCursor.close();
            return j3;
        } catch (Throwable th) {
            unsafeCursor.close();
            throw th;
        }
    }
}
