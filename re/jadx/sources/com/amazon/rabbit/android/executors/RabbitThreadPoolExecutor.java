package com.amazon.rabbit.android.executors;

import android.os.AsyncTask;
import android.os.SystemClock;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.client.metrics.thirdparty.MetricEvent;
import com.amazon.rabbit.android.amxl.onroad.util.weight.WeightUnit;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.metrics.Metrics;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceMessageParser;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: RabbitThreadPoolExecutor.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0003\u0019\u001a\u001bB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016J\u0018\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000bH\u0014J\u001a\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0015H\u0014R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/executors/RabbitThreadPoolExecutor;", "Ljava/util/concurrent/ThreadPoolExecutor;", "corePoolSize", "", "maximumPoolSize", "executionListener", "Lcom/amazon/rabbit/android/executors/RabbitThreadPoolExecutor$ExecutionListener;", "<init>", "(IILcom/amazon/rabbit/android/executors/RabbitThreadPoolExecutor$ExecutionListener;)V", "executionStats", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Runnable;", "Lcom/amazon/rabbit/android/executors/RabbitThreadPoolExecutor$ExecutionStats;", "execute", "", LocationCadenceMessageParser.KEY_COMMAND, "beforeExecute", WeightUnit.TONS, "Ljava/lang/Thread;", "r", "afterExecute", "", "isIdle", "", "()Z", "Companion", "ExecutionListener", "ExecutionStats", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitThreadPoolExecutor extends ThreadPoolExecutor implements AutoCloseable {
    private static final String ERROR_COUNTER = "Error";
    private static final String REJECTED_EXECUTION_EVENT = "RejectedExecution";
    private final ExecutionListener executionListener;
    private final ConcurrentHashMap<Runnable, ExecutionStats> executionStats;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Executor delegatingSerialExecutor = new RabbitThreadPoolExecutor$$ExternalSyntheticLambda0();

    /* JADX INFO: compiled from: RabbitThreadPoolExecutor.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/executors/RabbitThreadPoolExecutor$Companion;", "", "<init>", "()V", "REJECTED_EXECUTION_EVENT", "", "ERROR_COUNTER", "delegatingSerialExecutor", "Ljava/util/concurrent/Executor;", "serialExecutor", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Executor serialExecutor() {
            return RabbitThreadPoolExecutor.delegatingSerialExecutor;
        }
    }

    /* JADX INFO: compiled from: RabbitThreadPoolExecutor.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/executors/RabbitThreadPoolExecutor$ExecutionListener;", "", "onPreExecute", "", "executionStats", "Lcom/amazon/rabbit/android/executors/RabbitThreadPoolExecutor$ExecutionStats;", "onPostExecute", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface ExecutionListener {
        void onPostExecute(ExecutionStats executionStats);

        void onPreExecute(ExecutionStats executionStats);
    }

    /* JADX INFO: compiled from: RabbitThreadPoolExecutor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\n\u0010\r\u001a\u00020\u000eH\u0096\u0080\u0004J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0010J\u0006\u0010\u0012\u001a\u00020\u0005J\u0006\u0010\u0013\u001a\u00020\u0005J\u0006\u0010\u0014\u001a\u00020\u0005J\u0006\u0010\u0015\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/executors/RabbitThreadPoolExecutor$ExecutionStats;", "", "taskCountAtEnqueue", "", "executionStartTime", "", "executionEndTime", "<init>", "(ILjava/lang/Long;Ljava/lang/Long;)V", "getTaskCountAtEnqueue", "()I", "Ljava/lang/Long;", "enqueueTime", "toString", "", "start", "", "end", "executionTime", "totalTime", "enqueueDelay", "ready", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ExecutionStats {
        public static final int $stable = 8;
        private final long enqueueTime;
        private Long executionEndTime;
        private Long executionStartTime;
        private final int taskCountAtEnqueue;

        public ExecutionStats(int i2, Long l2, Long l3) {
            this.taskCountAtEnqueue = i2;
            this.executionStartTime = l2;
            this.executionEndTime = l3;
            this.enqueueTime = SystemClock.elapsedRealtime();
        }

        public /* synthetic */ ExecutionStats(int i2, Long l2, Long l3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2, (i3 & 2) != 0 ? null : l2, (i3 & 4) != 0 ? null : l3);
        }

        public final synchronized void end() {
            this.executionEndTime = Long.valueOf(SystemClock.elapsedRealtime());
        }

        public final synchronized long enqueueDelay() {
            Long l2;
            l2 = this.executionStartTime;
            if (l2 == null) {
                throw new IllegalStateException("task has not started executing");
            }
            return l2.longValue() - this.enqueueTime;
        }

        public final synchronized long executionTime() {
            long jLongValue;
            Long l2;
            Long l3 = this.executionStartTime;
            if (l3 == null) {
                throw new IllegalStateException("task has not started executing");
            }
            jLongValue = l3.longValue();
            l2 = this.executionEndTime;
            if (l2 == null) {
                throw new IllegalStateException("task has not finished executing");
            }
            return l2.longValue() - jLongValue;
        }

        public final int getTaskCountAtEnqueue() {
            return this.taskCountAtEnqueue;
        }

        public final synchronized boolean ready() {
            return (this.executionStartTime == null || this.executionEndTime == null) ? false : true;
        }

        public final synchronized void start() {
            this.executionStartTime = Long.valueOf(SystemClock.elapsedRealtime());
        }

        public String toString() {
            long jExecutionTime = executionTime();
            long j2 = totalTime();
            long jEnqueueDelay = enqueueDelay();
            int i2 = this.taskCountAtEnqueue;
            StringBuilder sbM = CCMParameters$$ExternalSyntheticOutline0.m(jExecutionTime, "ExecutionStats executionTime: ", ", totalTime: ");
            sbM.append(j2);
            FloatFloatMap$$ExternalSyntheticOutline1.m(jEnqueueDelay, ", enqueueDelay: ", ", task count at enqueue: ", sbM);
            sbM.append(i2);
            return sbM.toString();
        }

        public final synchronized long totalTime() {
            Long l2;
            l2 = this.executionEndTime;
            if (l2 == null) {
                throw new IllegalStateException("task has not finished executing");
            }
            return l2.longValue() - this.enqueueTime;
        }
    }

    public RabbitThreadPoolExecutor(int i2, int i3, ExecutionListener executionListener) {
        super(i2, i3, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(128));
        this.executionListener = executionListener;
        this.executionStats = new ConcurrentHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final synchronized void delegatingSerialExecutor$lambda$0(Runnable runnable) {
        AsyncTask.SERIAL_EXECUTOR.execute(runnable);
    }

    @JvmStatic
    public static final Executor serialExecutor() {
        return INSTANCE.serialExecutor();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable r2, Throwable t2) {
        Intrinsics.checkNotNullParameter(r2, "r");
        super.afterExecute(r2, t2);
        ExecutionStats executionStatsRemove = this.executionStats.remove(r2);
        if (executionStatsRemove != null) {
            executionStatsRemove.end();
            ExecutionListener executionListener = this.executionListener;
            if (executionListener != null) {
                executionListener.onPostExecute(executionStatsRemove);
            }
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void beforeExecute(Thread t2, Runnable r2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        Intrinsics.checkNotNullParameter(r2, "r");
        ExecutionStats executionStats = this.executionStats.get(r2);
        if (executionStats != null) {
            executionStats.start();
            ExecutionListener executionListener = this.executionListener;
            if (executionListener != null) {
                executionListener.onPreExecute(executionStats);
            }
        }
        super.beforeExecute(t2, r2);
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        boolean zIsTerminated;
        if (this == ForkJoinPool.commonPool() || (zIsTerminated = isTerminated())) {
            return;
        }
        shutdown();
        boolean z2 = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z2) {
                    shutdownNow();
                    z2 = true;
                }
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public synchronized void execute(Runnable command) {
        Intrinsics.checkNotNullParameter(command, "command");
        this.executionStats.put(command, new ExecutionStats(getQueue().size(), null, null, 6, null));
        try {
            super.execute(command);
        } catch (RejectedExecutionException e2) {
            RLog.e("RabbitThreadPoolExecutor", "exceeding number of allowable tasks", e2);
            MetricEvent metricEventCreateEvent = Metrics.createEvent(REJECTED_EXECUTION_EVENT);
            metricEventCreateEvent.addCounter("Error", 1.0d);
            Metrics.record(metricEventCreateEvent);
        }
    }

    public final synchronized boolean isIdle() {
        return getActiveCount() == 0 && getQueue().isEmpty();
    }
}
