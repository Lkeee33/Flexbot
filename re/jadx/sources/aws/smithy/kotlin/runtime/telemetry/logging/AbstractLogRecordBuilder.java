package aws.smithy.kotlin.runtime.telemetry.logging;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractLogRecordBuilder.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/telemetry/logging/AbstractLogRecordBuilder;", "Laws/smithy/kotlin/runtime/telemetry/logging/LogRecordBuilder;", "<init>", "()V", "telemetry-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AbstractLogRecordBuilder implements LogRecordBuilder {
    @Override // aws.smithy.kotlin.runtime.telemetry.logging.LogRecordBuilder
    public final void emit() {
    }

    @Override // aws.smithy.kotlin.runtime.telemetry.logging.LogRecordBuilder
    public final void setCause(Throwable ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
    }

    @Override // aws.smithy.kotlin.runtime.telemetry.logging.LogRecordBuilder
    public final void setKeyValuePair(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // aws.smithy.kotlin.runtime.telemetry.logging.LogRecordBuilder
    public final void setMessage(Function0<String> message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
