package aws.smithy.kotlin.runtime.telemetry.trace;

import aws.smithy.kotlin.runtime.collections.Attributes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractTracer.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/telemetry/trace/AbstractTracer;", "Laws/smithy/kotlin/runtime/telemetry/trace/Tracer;", "<init>", "()V", "telemetry-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AbstractTracer implements Tracer {
    @Override // aws.smithy.kotlin.runtime.telemetry.trace.Tracer
    public final TraceSpan createSpan(String name, Attributes initialAttributes, SpanKind spanKind) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(initialAttributes, "initialAttributes");
        Intrinsics.checkNotNullParameter(spanKind, "spanKind");
        TraceSpan.Companion.getClass();
        return TraceSpan.Companion.getNone();
    }
}
