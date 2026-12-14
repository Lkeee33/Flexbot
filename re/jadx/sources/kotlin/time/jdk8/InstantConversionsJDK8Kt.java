package kotlin.time.jdk8;

import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InstantConversions.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class InstantConversionsJDK8Kt {
    public static final Instant toJavaInstant(kotlin.time.Instant instant) {
        Intrinsics.checkNotNullParameter(instant, "<this>");
        Instant instantOfEpochSecond = Instant.ofEpochSecond(instant.epochSeconds, instant.nanosecondsOfSecond);
        Intrinsics.checkNotNullExpressionValue(instantOfEpochSecond, "ofEpochSecond(...)");
        return instantOfEpochSecond;
    }

    public static final kotlin.time.Instant toKotlinInstant(Instant instant) {
        Intrinsics.checkNotNullParameter(instant, "<this>");
        kotlin.time.Instant.Companion companion = kotlin.time.Instant.Companion;
        long epochSecond = instant.getEpochSecond();
        long nano = instant.getNano();
        companion.getClass();
        return kotlin.time.Instant.Companion.fromEpochSeconds(epochSecond, nano);
    }
}
