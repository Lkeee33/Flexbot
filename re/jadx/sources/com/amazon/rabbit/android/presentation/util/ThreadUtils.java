package com.amazon.rabbit.android.presentation.util;

import android.os.Handler;
import android.os.Looper;
import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes27.dex */
public class ThreadUtils {
    private static final int CACHED_EXECUTOR_CORE_POOL_SIZE = 2;
    private static final long CACHED_EXECUTOR_KEEP_ALIVE_SECONDS = 60;
    private static final int SCHEDULED_EXECUTOR_CORE_POOL_SIZE = 1;
    private static final String TAG = "ThreadUtils";
    private static final ThreadUtils instance = new ThreadUtils();
    private static final Looper mainLooper;
    private static final Handler mainThreadHandler;
    private ThreadPoolExecutor executor;
    private NamedThreadFactory namedThreadFactory;
    private final ScheduledExecutorService scheduledExecutor;

    public class NamedThreadFactory implements ThreadFactory {
        private final String TAG;
        private final ThreadGroup group;
        private final String namePrefix;
        private final AtomicInteger poolNumber;
        private final AtomicInteger threadNumber;

        private NamedThreadFactory(ThreadUtils threadUtils) {
            this("");
        }

        public NamedThreadFactory(String str) {
            this.TAG = NamedThreadFactory.class.getSimpleName();
            AtomicInteger atomicInteger = new AtomicInteger(1);
            this.poolNumber = atomicInteger;
            this.threadNumber = new AtomicInteger(1);
            StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m(str);
            sbM.append(atomicInteger.getAndIncrement());
            sbM.append("-thread-");
            this.namePrefix = sbM.toString();
            SecurityManager securityManager = System.getSecurityManager();
            this.group = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.group, runnable, this.namePrefix + this.threadNumber.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            return thread;
        }
    }

    static {
        Looper mainLooper2 = Looper.getMainLooper();
        mainLooper = mainLooper2;
        mainThreadHandler = new Handler(mainLooper2);
    }

    private ThreadUtils() {
        this.executor = null;
        this.namedThreadFactory = null;
        String str = TAG;
        this.namedThreadFactory = new NamedThreadFactory(str);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.executor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 60L, timeUnit, new SynchronousQueue(), this.namedThreadFactory);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "-scheduled")));
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, timeUnit);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.scheduledExecutor = scheduledThreadPoolExecutor;
    }

    public static ThreadUtils getInstance() {
        return instance;
    }

    private String getThreadPoolState() {
        return "Active " + this.executor.getActiveCount() + "/" + this.executor.getPoolSize() + " largest was " + this.executor.getLargestPoolSize() + " total ever " + this.executor.getTaskCount();
    }

    public static boolean runOnUiThread(Runnable runnable) {
        if (Looper.myLooper() != mainLooper) {
            return mainThreadHandler.post(runnable);
        }
        runnable.run();
        return true;
    }

    public ScheduledFuture<?> schedule(Runnable runnable, long j2, TimeUnit timeUnit) {
        return this.scheduledExecutor.schedule(runnable, j2, timeUnit);
    }

    public Future<?> submit(Runnable runnable) {
        return this.executor.submit(runnable);
    }

    public <T> Future<T> submit(Runnable runnable, T t2) {
        return this.executor.submit(runnable, t2);
    }

    public <T> Future<T> submit(Callable<T> callable) {
        return this.executor.submit(callable);
    }
}
