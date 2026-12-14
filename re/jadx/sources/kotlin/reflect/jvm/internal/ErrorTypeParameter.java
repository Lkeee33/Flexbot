package kotlin.reflect.jvm.internal;

import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import kotlin.reflect.KClassifier;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ConvertFromMetadata.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ErrorTypeParameter implements KClassifier {
    public final int id;

    public ErrorTypeParameter(int i2) {
        this.id = i2;
    }

    public final String toString() {
        return SieveCache$$ExternalSyntheticOutline0.m(new StringBuilder("[Error type parameter "), this.id, AbstractJsonLexerKt.END_LIST);
    }
}
