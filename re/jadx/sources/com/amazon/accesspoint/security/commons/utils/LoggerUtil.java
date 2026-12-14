package com.amazon.accesspoint.security.commons.utils;

import com.amazon.accesspointdx.common.interfaces.LoggingProvider;

/* JADX INFO: loaded from: classes22.dex */
public final class LoggerUtil {
    private static final Object LOCK = new Object();
    private static LoggerUtil instance;
    private LoggingProvider loggingProvider;

    private LoggerUtil(LoggingProvider loggingProvider) {
        if (loggingProvider == null) {
            throw new NullPointerException("inputLoggingProvider is marked non-null but is null");
        }
        this.loggingProvider = loggingProvider;
    }

    public static LoggerUtil getInstance() {
        return instance;
    }

    public static void init(LoggingProvider loggingProvider) {
        if (loggingProvider == null) {
            throw new NullPointerException("loggingProvider is marked non-null but is null");
        }
        if (instance == null) {
            synchronized (LOCK) {
                try {
                    if (instance == null) {
                        instance = new LoggerUtil(loggingProvider);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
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
        this.loggingProvider.log(LoggingProvider.LogLevel.ERROR, str);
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
