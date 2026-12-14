package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Composers.kt */
/* JADX INFO: loaded from: classes20.dex */
public class Composer {
    public final InternalJsonWriter writer;
    public boolean writingFirst;

    public Composer(InternalJsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.writer = writer;
        this.writingFirst = true;
    }

    public void nextItem() {
        this.writingFirst = false;
    }

    public void print(byte b2) {
        this.writer.writeLong(b2);
    }

    public final void print(char c2) {
        this.writer.writeChar(c2);
    }

    public void print(int i2) {
        this.writer.writeLong(i2);
    }

    public void print(long j2) {
        this.writer.writeLong(j2);
    }

    public final void print(String v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        this.writer.write(v2);
    }

    public void print(short s2) {
        this.writer.writeLong(s2);
    }

    public void printQuoted(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.writer.writeQuoted(value);
    }

    public void space() {
    }

    public void unIndent() {
    }
}
