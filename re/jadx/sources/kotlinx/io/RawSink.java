package kotlinx.io;

import java.io.Flushable;

/* JADX INFO: compiled from: RawSink.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface RawSink extends AutoCloseable, Flushable {
    @Override // java.lang.AutoCloseable
    void close();

    void flush();

    void write(Buffer buffer, long j2);
}
