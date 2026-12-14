package okio.internal;

/* JADX INFO: compiled from: zip.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class EocdRecord {
    public final long centralDirectoryOffset;
    public final int commentByteCount;
    public final long entryCount;

    public EocdRecord(long j2, long j3, int i2) {
        this.entryCount = j2;
        this.centralDirectoryOffset = j3;
        this.commentByteCount = i2;
    }
}
