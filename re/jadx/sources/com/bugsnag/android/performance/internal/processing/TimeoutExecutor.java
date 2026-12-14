package com.bugsnag.android.performance.internal.processing;

import androidx.annotation.RestrictTo;

/* JADX INFO: compiled from: SpanTaskWorker.kt */
/* JADX INFO: loaded from: classes27.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface TimeoutExecutor {
    void cancelTimeout(Timeout timeout);

    void scheduleTimeout(Timeout timeout);
}
