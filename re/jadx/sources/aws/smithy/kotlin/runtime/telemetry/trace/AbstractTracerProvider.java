package aws.smithy.kotlin.runtime.telemetry.trace;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractTracerProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/telemetry/trace/AbstractTracerProvider;", "Laws/smithy/kotlin/runtime/telemetry/trace/TracerProvider;", "<init>", "()V", "telemetry-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AbstractTracerProvider implements TracerProvider {
    @Override // aws.smithy.kotlin.runtime.telemetry.trace.TracerProvider
    public final Tracer getOrCreateTracer(String scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Tracer.Companion.getClass();
        return Tracer.Companion.getNone();
    }
}
