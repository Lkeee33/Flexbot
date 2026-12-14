package com.bugsnag.android.performance.internal.processing;

import android.os.SystemClock;
import androidx.annotation.RestrictTo;
import com.bugsnag.android.performance.Logger;
import com.bugsnag.android.performance.internal.metrics.AbstractSampledMetricsSource;
import java.util.concurrent.DelayQueue;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpanTaskWorker.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/bugsnag/android/performance/internal/processing/SpanTaskWorker;", "Ljava/lang/Runnable;", "Lcom/bugsnag/android/performance/internal/processing/TimeoutExecutor;", "", "<init>", "()V", "Sampler", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class SpanTaskWorker implements Runnable, TimeoutExecutor {
    public final DelayQueue<ScheduledAction> actions = new DelayQueue<>();
    public volatile boolean running;

    /* JADX INFO: compiled from: SpanTaskWorker.kt */
    public final class Sampler implements ScheduledAction {
        public long baseTime;
        public long runCount;
        public final AbstractSampledMetricsSource sampler;
        public final /* synthetic */ SpanTaskWorker this$0;

        public Sampler(SpanTaskWorker spanTaskWorker, AbstractSampledMetricsSource sampler) {
            Intrinsics.checkNotNullParameter(sampler, "sampler");
            this.this$0 = spanTaskWorker;
            this.sampler = sampler;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Delayed delayed) {
            return ScheduledAction.DefaultImpls.compareTo(this, delayed);
        }

        @Override // java.util.concurrent.Delayed
        public final long getDelay(TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            if (this.runCount == 0) {
                return 0L;
            }
            return unit.convert(((this.runCount * 1000) + this.baseTime) - SystemClock.elapsedRealtime(), TimeUnit.MILLISECONDS);
        }

        @Override // java.lang.Runnable
        public final void run() {
            SpanTaskWorker spanTaskWorker = this.this$0;
            try {
                if (this.runCount == 0) {
                    this.baseTime = SystemClock.elapsedRealtime();
                }
                this.sampler.run();
            } finally {
                this.runCount++;
                spanTaskWorker.actions.add(this);
            }
        }
    }

    @Override // com.bugsnag.android.performance.internal.processing.TimeoutExecutor
    public final void cancelTimeout(Timeout timeout) {
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.actions.remove(timeout);
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        while (this.running) {
            Delayed delayedTake = this.actions.take();
            Intrinsics.checkNotNullExpressionValue(delayedTake, "actions.take()");
            Runnable runnable = (Runnable) delayedTake;
            try {
                runnable.run();
            } catch (InterruptedException unused) {
            } catch (Exception e2) {
                Logger.Global.w("unhandled exception in span task: " + runnable, e2);
            }
        }
    }

    @Override // com.bugsnag.android.performance.internal.processing.TimeoutExecutor
    public final void scheduleTimeout(Timeout timeout) {
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.actions.add(timeout);
    }
}
