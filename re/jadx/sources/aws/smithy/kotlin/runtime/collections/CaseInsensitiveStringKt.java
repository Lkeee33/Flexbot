package aws.smithy.kotlin.runtime.collections;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CaseInsensitiveString.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class CaseInsensitiveStringKt {
    public static final CaseInsensitiveString toInsensitive(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new CaseInsensitiveString(str);
    }
}
