package com.amazon.geo.client.navigation;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes24.dex */
public final class OnceTask {
    private final AtomicLong nativePtr;

    public OnceTask(long j2) {
        if (j2 == 0) {
            throw new RuntimeException("null task");
        }
        this.nativePtr = new AtomicLong(j2);
    }

    private static native void nativeDestroy(long j2);

    private static native void nativeExecuteAndDestroy(long j2);

    public void attemptDestroy() {
        try {
            destroy();
        } catch (IllegalStateException unused) {
        }
    }

    public void destroy() {
        long andSet = this.nativePtr.getAndSet(0L);
        if (andSet == 0) {
            throw new IllegalStateException("task already executed");
        }
        nativeDestroy(andSet);
    }

    public void executeAndDestroy() {
        long andSet = this.nativePtr.getAndSet(0L);
        if (andSet == 0) {
            throw new IllegalStateException("task already executed");
        }
        nativeExecuteAndDestroy(andSet);
    }
}
