package aws.smithy.kotlin.runtime.time;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Converters.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ConvertersKt {
    public static final java.time.Instant toJvmInstant(Instant instant) {
        Intrinsics.checkNotNullParameter(instant, "<this>");
        return instant.value;
    }

    public static final Instant toSdkInstant(java.time.Instant instant) {
        Intrinsics.checkNotNullParameter(instant, "<this>");
        return new Instant(instant);
    }
}
