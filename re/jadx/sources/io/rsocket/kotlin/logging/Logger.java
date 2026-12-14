package io.rsocket.kotlin.logging;

/* JADX INFO: compiled from: Logging.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface Logger {
    boolean isLoggable(LoggingLevel loggingLevel);

    void rawLog(LoggingLevel loggingLevel, Throwable th, String str);
}
