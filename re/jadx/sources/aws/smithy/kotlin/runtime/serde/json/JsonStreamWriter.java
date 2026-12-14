package aws.smithy.kotlin.runtime.serde.json;

/* JADX INFO: compiled from: JsonStreamWriter.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface JsonStreamWriter {
    void beginArray();

    void beginObject();

    void endArray();

    void endObject();

    byte[] getBytes();

    void writeName(String str);

    void writeNull();

    void writeValue(double d2);

    void writeValue(float f2);

    void writeValue(int i2);

    void writeValue(long j2);

    void writeValue(String str);

    void writeValue(boolean z2);
}
