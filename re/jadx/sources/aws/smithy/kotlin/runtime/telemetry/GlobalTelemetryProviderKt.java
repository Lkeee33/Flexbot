package aws.smithy.kotlin.runtime.telemetry;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GlobalTelemetryProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class GlobalTelemetryProviderKt {
    public static final TelemetryProvider getGlobal(TelemetryProvider.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        GlobalTelemetryProvider.INSTANCE.getClass();
        return GlobalTelemetryProvider.getInstance();
    }
}
