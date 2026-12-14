package com.bugsnag.android.performance.internal;

import androidx.annotation.RestrictTo;
import com.bugsnag.android.performance.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoopLogger.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/bugsnag/android/performance/internal/NoopLogger;", "Lcom/bugsnag/android/performance/Logger;", "<init>", "()V", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class NoopLogger implements Logger {
    public static final NoopLogger INSTANCE = new NoopLogger();

    private NoopLogger() {
    }

    @Override // com.bugsnag.android.performance.Logger
    public final void d(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.bugsnag.android.performance.Logger
    public final void w(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.bugsnag.android.performance.Logger
    public final void w(String msg, Throwable throwable) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }
}
