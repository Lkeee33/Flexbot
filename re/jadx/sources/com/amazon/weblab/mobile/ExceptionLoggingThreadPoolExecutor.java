package com.amazon.weblab.mobile;

import android.util.Log;
import com.amazon.weblab.mobile.utils.Constants;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes18.dex */
class ExceptionLoggingThreadPoolExecutor extends ThreadPoolExecutor implements AutoCloseable {
    private final String mClientId;

    public ExceptionLoggingThreadPoolExecutor(int i2, int i3, long j2, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, String str) {
        super(i2, i3, j2, timeUnit, blockingQueue);
        this.mClientId = str;
    }

    public ExceptionLoggingThreadPoolExecutor(int i2, int i3, long j2, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, RejectedExecutionHandler rejectedExecutionHandler, String str) {
        super(i2, i3, j2, timeUnit, blockingQueue, rejectedExecutionHandler);
        this.mClientId = str;
    }

    public ExceptionLoggingThreadPoolExecutor(int i2, int i3, long j2, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, String str) {
        super(i2, i3, j2, timeUnit, blockingQueue, threadFactory);
        this.mClientId = str;
    }

    public ExceptionLoggingThreadPoolExecutor(int i2, int i3, long j2, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler, String str) {
        super(i2, i3, j2, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
        this.mClientId = str;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0047, please report this as an issue */
    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        String message;
        if (th != null) {
            message = th.getMessage();
        } else if (runnable instanceof Future) {
            Future future = (Future) runnable;
            if (future.isDone() && !future.isCancelled()) {
                try {
                    future.get(3L, TimeUnit.SECONDS);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                } catch (CancellationException e2) {
                    th = e2;
                    message = th.getMessage();
                } catch (ExecutionException | TimeoutException e3) {
                    th = e3.getCause();
                    if ((th instanceof RuntimeException) || (th instanceof Error)) {
                        message = th.getMessage();
                    }
                    if (message != null) {
                        Log.e(Constants.TAG, th.getClass().getSimpleName() + " message: " + message);
                    }
                }
            }
            message = null;
        } else {
            message = null;
        }
        if (message != null) {
            Log.e(Constants.TAG, th.getClass().getSimpleName() + " message: " + message);
        }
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
}
