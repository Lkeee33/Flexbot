package okio;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: compiled from: Source.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface Source extends Closeable {
    long read(Buffer buffer, long j2) throws IOException;

    Timeout timeout();
}
