package com.amazon.texmexconfig.managers;

/* JADX INFO: loaded from: classes18.dex */
public interface LogManager {

    public enum LogLevel {
        INFO,
        WARNING,
        SEVERE
    }

    void log(String str, String str2, LogLevel logLevel);
}
