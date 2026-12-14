package aws.smithy.kotlin.runtime.telemetry.trace;

import aws.smithy.kotlin.runtime.collections.Attributes;
import aws.smithy.kotlin.runtime.collections.AttributesKt;
import aws.smithy.kotlin.runtime.telemetry.context.Context;
import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import kotlin.Metadata;

/* JADX INFO: compiled from: Tracer.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface Tracer {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Tracer.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/smithy/kotlin/runtime/telemetry/trace/Tracer$Companion;", "", "<init>", "()V", StandardDeliveryMetrics.NONE, "Laws/smithy/kotlin/runtime/telemetry/trace/Tracer;", "getNone", "()Laws/smithy/kotlin/runtime/telemetry/trace/Tracer;", "telemetry-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Tracer None = new AbstractTracer() { // from class: aws.smithy.kotlin.runtime.telemetry.trace.Tracer$Companion$None$1
        };

        private Companion() {
        }

        public static Tracer getNone() {
            return None;
        }
    }

    static /* synthetic */ TraceSpan createSpan$default(Tracer tracer, String str, Attributes attributes, SpanKind spanKind, Context context, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createSpan");
        }
        if ((i2 & 2) != 0) {
            attributes = AttributesKt.emptyAttributes();
        }
        if ((i2 & 4) != 0) {
            spanKind = SpanKind.INTERNAL;
        }
        return tracer.createSpan(str, attributes, spanKind);
    }

    TraceSpan createSpan(String str, Attributes attributes, SpanKind spanKind);
}
