package kotlinx.io;

import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Core.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/io/DiscardingSink;", "Lkotlinx/io/RawSink;", "<init>", "()V", "kotlinx-io-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiscardingSink implements RawSink {
    @Override // kotlinx.io.RawSink, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // kotlinx.io.RawSink, java.io.Flushable
    public final void flush() {
    }

    @Override // kotlinx.io.RawSink
    public final void write(Buffer source, long j2) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "source");
        source.skip(j2);
    }
}
