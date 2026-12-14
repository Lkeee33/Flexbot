package aws.smithy.kotlin.runtime.serde.json;

/* JADX INFO: compiled from: JsonStreamWriter.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class JsonStreamWriterKt {
    public static final JsonStreamWriter jsonStreamWriter(boolean z2) {
        return new JsonEncoder(z2);
    }

    public static /* synthetic */ JsonStreamWriter jsonStreamWriter$default(boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        return jsonStreamWriter(z2);
    }
}
