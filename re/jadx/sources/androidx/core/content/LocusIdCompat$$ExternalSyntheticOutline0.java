package androidx.core.content;

import aws.smithy.kotlin.runtime.time.Instant;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class LocusIdCompat$$ExternalSyntheticOutline0 {
    public static String m(int i2, String str) {
        return i2 + str;
    }

    public static StringBuilder m(StringBuilder sb, Instant instant, char c2, StringBuilder sb2, String str) {
        sb.append(instant);
        sb.append(c2);
        sb2.append(sb.toString());
        return new StringBuilder(str);
    }
}
