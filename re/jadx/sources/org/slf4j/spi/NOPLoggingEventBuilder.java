package org.slf4j.spi;

import aws.smithy.kotlin.runtime.telemetry.logging.slf4j.Slf4j2xLogRecordBuilderAdapter$$ExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes21.dex */
public class NOPLoggingEventBuilder implements LoggingEventBuilder {
    static final NOPLoggingEventBuilder SINGLETON = new NOPLoggingEventBuilder();

    private NOPLoggingEventBuilder() {
    }

    public static LoggingEventBuilder singleton() {
        return SINGLETON;
    }

    @Override // org.slf4j.spi.LoggingEventBuilder
    public final LoggingEventBuilder addKeyValue(Object obj, String str) {
        return singleton();
    }

    @Override // org.slf4j.spi.LoggingEventBuilder
    public final void log() {
    }

    @Override // org.slf4j.spi.LoggingEventBuilder
    public final LoggingEventBuilder setCause(Throwable th) {
        return singleton();
    }

    @Override // org.slf4j.spi.LoggingEventBuilder
    public final LoggingEventBuilder setMessage(Slf4j2xLogRecordBuilderAdapter$$ExternalSyntheticLambda0 slf4j2xLogRecordBuilderAdapter$$ExternalSyntheticLambda0) {
        return this;
    }
}
