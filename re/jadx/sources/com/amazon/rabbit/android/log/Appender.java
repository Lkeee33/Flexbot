package com.amazon.rabbit.android.log;

/* JADX INFO: loaded from: classes28.dex */
public interface Appender {
    void log(String str, String str2);

    void log(String str, String str2, Throwable th);

    void log(String str, Throwable th);
}
