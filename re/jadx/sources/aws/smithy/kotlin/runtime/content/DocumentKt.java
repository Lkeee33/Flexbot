package aws.smithy.kotlin.runtime.content;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Document.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DocumentKt {
    public static final Document Document(Number value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new Document.Number(value);
    }

    public static final Document Document(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new Document.String(value);
    }

    public static final Document Document(List<? extends Document> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new Document.List(value);
    }

    public static final Document Document(Map<String, ? extends Document> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new Document.Map(value);
    }

    public static final Document Document(boolean z2) {
        return new Document.Boolean(z2);
    }
}
