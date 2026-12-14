package com.amazon.accesspointdxcore.modules.odin.utils;

import com.amazon.accesspointdx.common.interfaces.LoggingProvider;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes22.dex */
@Singleton
public class LoggerUtil {
    private final ExtendedLogger extendedLogger;
    private final LoggingProvider loggingProvider;

    @Inject
    public LoggerUtil(LoggingProvider loggingProvider, ExtendedLogger extendedLogger) {
        this.loggingProvider = loggingProvider;
        this.extendedLogger = extendedLogger;
    }

    public void debug(String str) {
        if (str == null) {
            throw new NullPointerException("message is marked non-null but is null");
        }
        this.loggingProvider.log(LoggingProvider.LogLevel.DEBUG, str);
    }

    public void error(String str) {
        if (str == null) {
            throw new NullPointerException("message is marked non-null but is null");
        }
        ExtendedLogger extendedLogger = this.extendedLogger;
        LoggingProvider.LogLevel logLevel = LoggingProvider.LogLevel.ERROR;
        extendedLogger.logByMetric(logLevel.name(), str);
        this.loggingProvider.log(logLevel, str);
    }

    public void info(String str) {
        if (str == null) {
            throw new NullPointerException("message is marked non-null but is null");
        }
        this.loggingProvider.log(LoggingProvider.LogLevel.INFO, str);
    }

    public void trace(String str) {
        if (str == null) {
            throw new NullPointerException("message is marked non-null but is null");
        }
        this.loggingProvider.log(LoggingProvider.LogLevel.TRACE, str);
    }

    public void warn(String str) {
        if (str == null) {
            throw new NullPointerException("message is marked non-null but is null");
        }
        this.loggingProvider.log(LoggingProvider.LogLevel.WARN, str);
    }
}
