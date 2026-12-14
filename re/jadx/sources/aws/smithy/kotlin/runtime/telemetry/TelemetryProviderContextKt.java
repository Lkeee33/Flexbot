package aws.smithy.kotlin.runtime.telemetry;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TelemetryProviderContext.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class TelemetryProviderContextKt {
    public static final TelemetryProvider getTelemetryProvider(CoroutineContext coroutineContext) {
        TelemetryProvider telemetryProvider;
        Intrinsics.checkNotNullParameter(coroutineContext, "<this>");
        TelemetryProviderContext telemetryProviderContext = (TelemetryProviderContext) coroutineContext.get(TelemetryProviderContext.Key);
        if (telemetryProviderContext != null && (telemetryProvider = telemetryProviderContext.provider) != null) {
            return telemetryProvider;
        }
        TelemetryProvider.Companion.getClass();
        return TelemetryProvider.Companion.getNone();
    }

    public static /* synthetic */ void getTelemetryProvider$annotations(CoroutineContext coroutineContext) {
    }
}
