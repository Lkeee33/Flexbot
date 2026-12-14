package aws.smithy.kotlin.runtime.telemetry.trace;

import kotlin.Metadata;

/* JADX INFO: compiled from: SpanContext.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0096D¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u000b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Laws/smithy/kotlin/runtime/telemetry/trace/InvalidSpanContext;", "Laws/smithy/kotlin/runtime/telemetry/trace/SpanContext;", "<init>", "()V", "", "traceId", "Ljava/lang/String;", "getTraceId", "()Ljava/lang/String;", "spanId", "getSpanId", "", "isRemote", "Z", "()Z", "isValid", "telemetry-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InvalidSpanContext implements SpanContext {
    private static final boolean isRemote = false;
    private static final boolean isValid = false;
    public static final InvalidSpanContext INSTANCE = new InvalidSpanContext();
    private static final String traceId = "00000000000000000000000000000000";
    private static final String spanId = "0000000000000000";

    private InvalidSpanContext() {
    }

    @Override // aws.smithy.kotlin.runtime.telemetry.trace.SpanContext
    public final String getSpanId() {
        return spanId;
    }

    @Override // aws.smithy.kotlin.runtime.telemetry.trace.SpanContext
    public final String getTraceId() {
        return traceId;
    }

    @Override // aws.smithy.kotlin.runtime.telemetry.trace.SpanContext
    public final boolean isValid() {
        return isValid;
    }
}
