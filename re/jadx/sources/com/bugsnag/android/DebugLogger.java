package com.bugsnag.android;

import android.util.Log;

/* JADX INFO: compiled from: DebugLogger.kt */
/* JADX INFO: loaded from: classes27.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bugsnag/android/DebugLogger;", "Lcom/bugsnag/android/Logger;", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DebugLogger implements Logger {
    public static final DebugLogger INSTANCE = new DebugLogger();
    private static final String TAG = "Bugsnag";

    private DebugLogger() {
    }

    @Override // com.bugsnag.android.Logger
    public final void d(String str) {
    }

    @Override // com.bugsnag.android.Logger
    public final void d(String str, Exception exc) {
    }

    @Override // com.bugsnag.android.Logger
    public final void e(String str) {
        Log.e(TAG, str);
    }

    @Override // com.bugsnag.android.Logger
    public final void e(String str, Throwable th) {
        Log.e(TAG, str, th);
    }

    @Override // com.bugsnag.android.Logger
    public final void i(String str) {
        Log.i(TAG, str);
    }

    @Override // com.bugsnag.android.Logger
    public final void w(String str) {
        Log.w(TAG, str);
    }

    @Override // com.bugsnag.android.Logger
    public final void w(String str, Throwable th) {
        Log.w(TAG, str, th);
    }
}
