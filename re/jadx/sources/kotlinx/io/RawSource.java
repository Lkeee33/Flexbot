package kotlinx.io;

/* JADX INFO: compiled from: RawSource.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface RawSource extends AutoCloseable {
    long readAtMostTo(Buffer buffer, long j2);
}
