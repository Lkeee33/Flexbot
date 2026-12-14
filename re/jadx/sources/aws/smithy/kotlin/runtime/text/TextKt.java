package aws.smithy.kotlin.runtime.text;

import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: Text.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class TextKt {
    public static final String ensurePrefix(String str, String prefix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return StringsKt__StringsJVMKt.startsWith$default(str, prefix, false, 2, null) ? str : JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(prefix, str);
    }

    public static final String ensureSuffix(String str, String suffix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return StringsKt__StringsJVMKt.endsWith$default(str, suffix, false, 2, null) ? str : JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, suffix);
    }
}
