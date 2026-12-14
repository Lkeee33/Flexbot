package aws.smithy.kotlin.runtime.serde.xml.deserialization;

import java.util.List;

/* JADX INFO: compiled from: LexingXmlStreamReader.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class LexingXmlStreamReaderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T getOrNull(List<? extends T> list, int i2) {
        if (i2 < list.size()) {
            return list.get(i2);
        }
        return null;
    }
}
