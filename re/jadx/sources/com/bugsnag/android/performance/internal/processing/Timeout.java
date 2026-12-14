package com.bugsnag.android.performance.internal.processing;

import android.os.SystemClock;
import androidx.annotation.RestrictTo;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpanTaskWorker.kt */
/* JADX INFO: loaded from: classes27.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface Timeout extends ScheduledAction {

    /* JADX INFO: compiled from: SpanTaskWorker.kt */
    public static final class DefaultImpls {
        public static int compareTo(Timeout timeout, Delayed other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return ScheduledAction.DefaultImpls.compareTo(timeout, other);
        }

        public static long getDelay(Timeout timeout, TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            return unit.convert(timeout.getRelativeMs(), TimeUnit.MILLISECONDS);
        }

        public static long getRelativeMs(Timeout timeout) {
            return timeout.getTarget() - SystemClock.elapsedRealtime();
        }
    }

    long getRelativeMs();

    long getTarget();
}
