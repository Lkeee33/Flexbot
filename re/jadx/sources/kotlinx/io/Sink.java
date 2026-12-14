package kotlinx.io;

/* JADX INFO: compiled from: Sink.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface Sink extends RawSink {
    static /* synthetic */ void getBuffer$annotations() {
    }

    static /* synthetic */ void write$default(Sink sink, byte[] bArr, int i2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: write");
        }
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = bArr.length;
        }
        sink.write(bArr, i2, i3);
    }

    Buffer getBuffer();

    void hintEmit();

    void write(byte[] bArr, int i2, int i3);

    void writeByte(byte b2);

    void writeInt(int i2);

    void writeLong(long j2);

    void writeShort(short s2);
}
