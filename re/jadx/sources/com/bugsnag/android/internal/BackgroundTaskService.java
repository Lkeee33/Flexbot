package com.bugsnag.android.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: BackgroundTaskService.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/bugsnag/android/internal/BackgroundTaskService;", "", "SafeFuture", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BackgroundTaskService {
    public final ExecutorService defaultExecutor;
    public final ExecutorService errorExecutor;
    public final ExecutorService internalReportExecutor;
    public final ExecutorService ioExecutor;
    public final ExecutorService sessionExecutor;

    /* JADX INFO: compiled from: BackgroundTaskService.kt */
    public static final class SafeFuture<V> implements Future<V> {
        public final FutureTask<V> delegate;
        public final TaskType taskType;

        public SafeFuture(FutureTask<V> futureTask, TaskType taskType) {
            this.delegate = futureTask;
            this.taskType = taskType;
        }

        @Override // java.util.concurrent.Future
        public final boolean cancel(boolean z2) {
            return this.delegate.cancel(z2);
        }

        @Override // java.util.concurrent.Future
        public final V get() {
            FutureTask<V> futureTask = this.delegate;
            if (!futureTask.isDone() && BackgroundTaskServiceKt.getTaskType(Thread.currentThread()) == this.taskType) {
                futureTask.run();
            }
            return futureTask.get();
        }

        @Override // java.util.concurrent.Future
        public final V get(long j2, TimeUnit timeUnit) {
            FutureTask<V> futureTask = this.delegate;
            if (!futureTask.isDone() && BackgroundTaskServiceKt.getTaskType(Thread.currentThread()) == this.taskType) {
                futureTask.run();
            }
            return futureTask.get(j2, timeUnit);
        }

        @Override // java.util.concurrent.Future
        public final boolean isCancelled() {
            return this.delegate.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public final boolean isDone() {
            return this.delegate.isDone();
        }
    }

    /* JADX INFO: compiled from: BackgroundTaskService.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TaskType.values().length];
            try {
                iArr[TaskType.ERROR_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TaskType.SESSION_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TaskType.IO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TaskType.INTERNAL_REPORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TaskType.DEFAULT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public BackgroundTaskService() {
        ExecutorService executorServiceCreateExecutor = BackgroundTaskServiceKt.createExecutor("Bugsnag Error thread", TaskType.ERROR_REQUEST, true);
        ExecutorService executorServiceCreateExecutor2 = BackgroundTaskServiceKt.createExecutor("Bugsnag Session thread", TaskType.SESSION_REQUEST, true);
        ExecutorService executorServiceCreateExecutor3 = BackgroundTaskServiceKt.createExecutor("Bugsnag IO thread", TaskType.IO, true);
        ExecutorService executorServiceCreateExecutor4 = BackgroundTaskServiceKt.createExecutor("Bugsnag Internal Report thread", TaskType.INTERNAL_REPORT, false);
        ExecutorService executorServiceCreateExecutor5 = BackgroundTaskServiceKt.createExecutor("Bugsnag Default thread", TaskType.DEFAULT, false);
        this.errorExecutor = executorServiceCreateExecutor;
        this.sessionExecutor = executorServiceCreateExecutor2;
        this.ioExecutor = executorServiceCreateExecutor3;
        this.internalReportExecutor = executorServiceCreateExecutor4;
        this.defaultExecutor = executorServiceCreateExecutor5;
    }

    public final void execute(TaskType taskType, Runnable runnable) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[taskType.ordinal()];
        if (i2 == 1) {
            this.errorExecutor.execute(runnable);
            return;
        }
        if (i2 == 2) {
            this.sessionExecutor.execute(runnable);
            return;
        }
        if (i2 == 3) {
            this.ioExecutor.execute(runnable);
        } else if (i2 == 4) {
            this.internalReportExecutor.execute(runnable);
        } else {
            if (i2 != 5) {
                return;
            }
            this.defaultExecutor.execute(runnable);
        }
    }

    public final SafeFuture submitTask(TaskType taskType, Runnable runnable) throws RejectedExecutionException {
        return submitTask(taskType, Executors.callable(runnable));
    }

    public final SafeFuture submitTask(TaskType taskType, Callable callable) throws RejectedExecutionException {
        FutureTask futureTask = new FutureTask(callable);
        execute(taskType, futureTask);
        return new SafeFuture(futureTask, taskType);
    }
}
