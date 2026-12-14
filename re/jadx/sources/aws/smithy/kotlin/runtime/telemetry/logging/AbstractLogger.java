package aws.smithy.kotlin.runtime.telemetry.logging;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractLogger.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/telemetry/logging/AbstractLogger;", "Laws/smithy/kotlin/runtime/telemetry/logging/Logger;", "<init>", "()V", "telemetry-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AbstractLogger implements Logger {
    @Override // aws.smithy.kotlin.runtime.telemetry.logging.Logger
    public final LogRecordBuilder atLevel(LogLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        LogRecordBuilder.Companion.getClass();
        return LogRecordBuilder.Companion.getNone();
    }

    @Override // aws.smithy.kotlin.runtime.telemetry.logging.Logger
    public final void debug(Throwable th, Function0<String> msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        isEnabledFor(LogLevel.Debug);
    }

    @Override // aws.smithy.kotlin.runtime.telemetry.logging.Logger
    public final void error(Throwable th, Function0<String> msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        isEnabledFor(LogLevel.Error);
    }

    @Override // aws.smithy.kotlin.runtime.telemetry.logging.Logger
    public final void info(Throwable th, Function0<String> msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        isEnabledFor(LogLevel.Info);
    }

    @Override // aws.smithy.kotlin.runtime.telemetry.logging.Logger
    public final boolean isEnabledFor(LogLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        return false;
    }

    @Override // aws.smithy.kotlin.runtime.telemetry.logging.Logger
    public final void trace(Throwable th, Function0<String> msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        isEnabledFor(LogLevel.Trace);
    }

    @Override // aws.smithy.kotlin.runtime.telemetry.logging.Logger
    public final void warn(Throwable th, Function0<String> msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        isEnabledFor(LogLevel.Warning);
    }
}
