package kotlinx.datetime.internal;

import androidx.collection.ArraySet$$ExternalSyntheticOutline0;
import com.amplifyframework.core.model.ModelIdentifier;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: toKotlinCode.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ToKotlinCodeKt {
    public static final String toKotlinCode(char c2) {
        if (c2 == '\'') {
            return "'\\''";
        }
        return "'" + c2 + '\'';
    }

    public static final String toKotlinCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb = new StringBuilder(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\"') {
                sb.append("\\\"");
            } else if (cCharAt == '\\') {
                sb.append("\\\\");
            } else if (cCharAt == '\b') {
                sb.append("\\b");
            } else if (cCharAt == '\t') {
                sb.append("\\t");
            } else if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else {
                sb.append(cCharAt);
            }
        }
        return ArraySet$$ExternalSyntheticOutline0.m('\"', "toString(...)", sb);
    }
}
