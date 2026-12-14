package com.birbit.android.jobqueue.log;

/* JADX INFO: loaded from: classes26.dex */
public interface CustomLogger {
    void d(String str, Object... objArr);

    void e(String str, Object... objArr);

    void e(Throwable th, String str, Object... objArr);

    boolean isDebugEnabled();

    void v(String str, Object... objArr);
}
