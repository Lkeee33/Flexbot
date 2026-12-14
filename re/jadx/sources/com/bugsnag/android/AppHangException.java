package com.bugsnag.android;

/* JADX INFO: compiled from: AppHangException.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class AppHangException extends RuntimeException {
    public final StackTraceElement[] stackTrace;

    public AppHangException(StackTraceElement[] stackTraceElementArr, String str) {
        super(str);
        this.stackTrace = stackTraceElementArr;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }

    @Override // java.lang.Throwable
    public final StackTraceElement[] getStackTrace() {
        return this.stackTrace;
    }
}
