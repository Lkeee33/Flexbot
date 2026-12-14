package aws.smithy.kotlin.runtime.serde.json;

/* JADX INFO: compiled from: JsonStreamReader.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface JsonStreamReader {
    JsonToken nextToken();

    JsonToken peek();

    void skipNext();
}
