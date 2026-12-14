package com.bugsnag.android.internal;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: BackgroundTaskService.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class BackgroundTaskServiceKt {
    private static final long KEEP_ALIVE_SECS = 30;
    private static final long SHUTDOWN_WAIT_MS = 1500;
    private static final int TASK_QUEUE_SIZE = 128;
    private static final int THREAD_POOL_SIZE = 1;

    public static final ExecutorService createExecutor(final String str, final TaskType taskType, boolean z2) {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(128);
        ThreadFactory threadFactory = new ThreadFactory() { // from class: com.bugsnag.android.internal.BackgroundTaskServiceKt$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return BackgroundTaskServiceKt.createExecutor$lambda$0(str, taskType, runnable);
            }
        };
        return new ThreadPoolExecutor(z2 ? 1 : 0, 1, KEEP_ALIVE_SECS, TimeUnit.SECONDS, linkedBlockingQueue, threadFactory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread createExecutor$lambda$0(String str, TaskType taskType, Runnable runnable) {
        return new TaskTypeThread(str, taskType, runnable);
    }

    public static final TaskType getTaskType(Thread thread) {
        TaskTypeThread taskTypeThread = thread instanceof TaskTypeThread ? (TaskTypeThread) thread : null;
        if (taskTypeThread != null) {
            return taskTypeThread.taskType;
        }
        return null;
    }
}
