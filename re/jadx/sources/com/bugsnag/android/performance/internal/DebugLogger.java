package com.bugsnag.android.performance.internal;

import android.util.Log;
import androidx.annotation.RestrictTo;
import com.bugsnag.android.performance.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DebugLogger.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bugsnag/android/performance/internal/DebugLogger;", "Lcom/bugsnag/android/performance/Logger;", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class DebugLogger implements Logger {
    public static final DebugLogger INSTANCE = new DebugLogger();
    private static final String TAG = "Bugsnag";

    private DebugLogger() {
    }

    @Override // com.bugsnag.android.performance.Logger
    public final void d(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.bugsnag.android.performance.Logger
    public final void w(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Log.w(TAG, msg);
    }

    @Override // com.bugsnag.android.performance.Logger
    public final void w(String msg, Throwable throwable) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Log.w(TAG, msg, throwable);
    }
}
