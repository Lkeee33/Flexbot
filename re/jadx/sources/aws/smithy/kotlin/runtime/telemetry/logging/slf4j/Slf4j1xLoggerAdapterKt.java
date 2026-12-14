package aws.smithy.kotlin.runtime.telemetry.logging.slf4j;

import aws.smithy.kotlin.runtime.telemetry.logging.LogLevel;
import aws.smithy.kotlin.runtime.telemetry.logging.LogRecordBuilder;
import aws.smithy.kotlin.runtime.telemetry.logging.LoggerProvider;

/* JADX INFO: compiled from: Slf4j1xLoggerAdapter.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Slf4j1xLoggerAdapterKt {
    private static final LogRecordBuilder noOpLogRecordBuilder;

    static {
        LoggerProvider.Companion.getClass();
        noOpLogRecordBuilder = LoggerProvider.Companion.getNone().getOrCreateLogger("NoOpLogger").atLevel(LogLevel.Error);
    }
}
