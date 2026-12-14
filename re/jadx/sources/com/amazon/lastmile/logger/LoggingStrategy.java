package com.amazon.lastmile.logger;

import kotlin.Metadata;

/* JADX INFO: compiled from: LoggingStrategy.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/logger/LoggingStrategy;", "", "logMessage", "", "logLevel", "Lcom/amazon/lastmile/logger/LogLevel;", "tag", "", "message", "throwable", "", "public"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LoggingStrategy {

    /* JADX INFO: compiled from: LoggingStrategy.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void logMessage$default(LoggingStrategy loggingStrategy, LogLevel logLevel, String str, String str2, Throwable th, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logMessage");
        }
        if ((i2 & 8) != 0) {
            th = null;
        }
        loggingStrategy.logMessage(logLevel, str, str2, th);
    }

    void logMessage(LogLevel logLevel, String tag, String message, Throwable throwable);
}
