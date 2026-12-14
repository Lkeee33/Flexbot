package aws.smithy.kotlin.runtime.telemetry.context;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TelemetryContextElement.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class TelemetryContextElementKt {
    public static final Context getTelemetryContext(CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(coroutineContext, "<this>");
        TelemetryContextElement telemetryContextElement = (TelemetryContextElement) coroutineContext.get(TelemetryContextElement.Key);
        if (telemetryContextElement != null) {
            return telemetryContextElement.context;
        }
        return null;
    }

    public static /* synthetic */ void getTelemetryContext$annotations(CoroutineContext coroutineContext) {
    }
}
