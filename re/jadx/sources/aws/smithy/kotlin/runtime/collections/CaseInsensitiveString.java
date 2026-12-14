package aws.smithy.kotlin.runtime.collections;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CaseInsensitiveString.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class CaseInsensitiveString {
    public final String normalized;
    public final String original;

    public CaseInsensitiveString(String original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.original = original;
        String lowerCase = original.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.normalized = lowerCase;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CaseInsensitiveString) {
            return Intrinsics.areEqual(this.normalized, ((CaseInsensitiveString) obj).normalized);
        }
        return false;
    }

    public final int hashCode() {
        return this.normalized.hashCode();
    }

    public final String toString() {
        return this.original;
    }
}
