package aws.smithy.kotlin.runtime.telemetry.trace;

import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoroutineContextTraceExt.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class TraceSpanContext extends AbstractCoroutineContextElement {
    public static final Key Key = new Key(0);
    public final TraceSpan traceSpan;

    /* JADX INFO: compiled from: CoroutineContextTraceExt.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Laws/smithy/kotlin/runtime/telemetry/trace/TraceSpanContext$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Laws/smithy/kotlin/runtime/telemetry/trace/TraceSpanContext;", "<init>", "()V", "telemetry-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Key implements CoroutineContext.Key<TraceSpanContext> {
        private Key() {
        }

        public /* synthetic */ Key(int i2) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TraceSpanContext(TraceSpan traceSpan) {
        super(Key);
        Intrinsics.checkNotNullParameter(traceSpan, "traceSpan");
        this.traceSpan = traceSpan;
    }

    public static TraceSpanContext copy$default(TraceSpanContext traceSpanContext, TraceSpan traceSpan, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            traceSpan = traceSpanContext.traceSpan;
        }
        traceSpanContext.getClass();
        Intrinsics.checkNotNullParameter(traceSpan, "traceSpan");
        return new TraceSpanContext(traceSpan);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TraceSpanContext) && Intrinsics.areEqual(this.traceSpan, ((TraceSpanContext) obj).traceSpan);
    }

    public final int hashCode() {
        return this.traceSpan.hashCode();
    }

    public final String toString() {
        return "TraceSpanContextElement(" + this.traceSpan + ')';
    }
}
