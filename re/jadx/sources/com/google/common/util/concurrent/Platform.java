package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes12.dex */
public final class Platform {
    private Platform() {
    }

    public static <V> V get(AbstractFuture<V> abstractFuture) throws ExecutionException, InterruptedException {
        return abstractFuture.blockingGet();
    }

    public static <V> V get(AbstractFuture<V> abstractFuture, long j2, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return abstractFuture.blockingGet(j2, timeUnit);
    }

    public static void interruptCurrentThread() {
        Thread.currentThread().interrupt();
    }

    public static boolean isInstanceOfThrowableClass(Throwable th, Class<? extends Throwable> cls) {
        return cls.isInstance(th);
    }

    public static void restoreInterruptIfIsInterruptedException(Throwable th) {
        Preconditions.checkNotNull(th);
        if (th instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }

    public static void rethrowIfErrorOtherThanStackOverflow(Throwable th) {
        Preconditions.checkNotNull(th);
        if ((th instanceof Error) && !(th instanceof StackOverflowError)) {
            throw ((Error) th);
        }
    }
}
