package com.bugsnag.android.performance.internal;

import android.app.Application;
import androidx.annotation.RestrictTo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InternalDebug.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\"\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\nR\u0014\u0010\u0018\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/bugsnag/android/performance/internal/InternalDebug;", "", "<init>", "()V", "", "spanBatchSizeSendTriggerPoint", "I", "getSpanBatchSizeSendTriggerPoint", "()I", "setSpanBatchSizeSendTriggerPoint", "(I)V", "", "workerSleepMs", "J", "getWorkerSleepMs", "()J", "setWorkerSleepMs", "(J)V", "dropSpansOlderThanMs", "getDropSpansOlderThanMs", "setDropSpansOlderThanMs", "pValueExpireAfterMs", "getPValueExpireAfterMs", "setPValueExpireAfterMs", "DEVELOPMENT_WORKER_WAIT_TIME", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class InternalDebug {
    private static final long DEVELOPMENT_WORKER_WAIT_TIME = 5000;
    public static final InternalDebug INSTANCE = new InternalDebug();
    private static int spanBatchSizeSendTriggerPoint = 100;
    private static long workerSleepMs = 30000;
    private static long dropSpansOlderThanMs = 86400000;
    private static int pValueExpireAfterMs = 86400000;

    private InternalDebug() {
    }

    public static void configure$bugsnag_android_performance_impl_release(Application context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(ContextExtensionsKt.isDebuggable(context), Boolean.TRUE)) {
            workerSleepMs = 5000L;
        }
    }

    public static long getDropSpansOlderThanMs() {
        return dropSpansOlderThanMs;
    }

    public static int getPValueExpireAfterMs() {
        return pValueExpireAfterMs;
    }

    public static int getSpanBatchSizeSendTriggerPoint() {
        return spanBatchSizeSendTriggerPoint;
    }

    public static long getWorkerSleepMs() {
        return workerSleepMs;
    }
}
