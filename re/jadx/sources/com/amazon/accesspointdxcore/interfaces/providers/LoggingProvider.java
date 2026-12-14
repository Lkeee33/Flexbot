package com.amazon.accesspointdxcore.interfaces.providers;

/* JADX INFO: loaded from: classes22.dex */
public interface LoggingProvider {

    public enum LogLevel {
        TRACE,
        DEBUG,
        INFO,
        WARN,
        ERROR
    }

    void log(LogLevel logLevel, String str);
}
