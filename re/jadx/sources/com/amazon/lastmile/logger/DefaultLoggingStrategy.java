package com.amazon.lastmile.logger;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultLoggingStrategy.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\r"}, d2 = {"Lcom/amazon/lastmile/logger/DefaultLoggingStrategy;", "Lcom/amazon/lastmile/logger/LoggingStrategy;", "<init>", "()V", "logMessage", "", "logLevel", "Lcom/amazon/lastmile/logger/LogLevel;", "tag", "", "message", "throwable", "", "public"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DefaultLoggingStrategy implements LoggingStrategy {
    @Override // com.amazon.lastmile.logger.LoggingStrategy
    public void logMessage(LogLevel logLevel, String tag, String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogWriterKt.writeLog(logLevel, tag, message, throwable);
    }
}
