package com.bugsnag.android.performance.internal.processing;

import androidx.annotation.RestrictTo;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpanTaskWorker.kt */
/* JADX INFO: loaded from: classes27.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface ScheduledAction extends Delayed, Runnable {

    /* JADX INFO: compiled from: SpanTaskWorker.kt */
    public static final class DefaultImpls {
        public static int compareTo(ScheduledAction scheduledAction, Delayed other) {
            Intrinsics.checkNotNullParameter(other, "other");
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long delay = scheduledAction.getDelay(timeUnit);
            long delay2 = other.getDelay(timeUnit);
            if (delay < delay2) {
                return -1;
            }
            return delay > delay2 ? 1 : 0;
        }
    }
}
