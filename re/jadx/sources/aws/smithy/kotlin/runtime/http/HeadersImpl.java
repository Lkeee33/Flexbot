package aws.smithy.kotlin.runtime.http;

import aws.smithy.kotlin.runtime.collections.ValuesMapImpl;

/* JADX INFO: compiled from: Headers.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class HeadersImpl extends ValuesMapImpl<String> implements Headers {
    public final String toString() {
        return "Headers " + this.values.entrySet();
    }
}
