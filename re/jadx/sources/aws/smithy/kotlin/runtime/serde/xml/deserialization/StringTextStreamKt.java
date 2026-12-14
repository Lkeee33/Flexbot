package aws.smithy.kotlin.runtime.serde.xml.deserialization;

import kotlin.text.Regex;

/* JADX INFO: compiled from: StringTextStream.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class StringTextStreamKt {
    private static final Regex nonAscii = new Regex("[^\\x20-\\x7E]");
}
