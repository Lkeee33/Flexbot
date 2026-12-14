package kotlinx.io;

/* JADX INFO: compiled from: Source.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface Source extends RawSource {
    static /* synthetic */ void getBuffer$annotations() {
    }

    static /* synthetic */ int readAtMostTo$default(Source source, byte[] bArr, int i2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readAtMostTo");
        }
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = bArr.length;
        }
        return source.readAtMostTo(i2, i3, bArr);
    }

    boolean exhausted();

    Buffer getBuffer();

    int readAtMostTo(int i2, int i3, byte[] bArr);

    byte readByte();

    int readInt();

    long readLong();

    short readShort();

    boolean request(long j2);

    void require(long j2);

    void skip(long j2);

    long transferTo(Sink sink);
}
