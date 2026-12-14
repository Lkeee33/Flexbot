package com.amazon.identity.auth.device.callback;

import com.amazon.identity.auth.device.o7;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public abstract class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile CountDownLatch f1417a = new CountDownLatch(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicBoolean f1418b = new AtomicBoolean(false);

    public void asyncOperationComplete() {
        this.f1417a.countDown();
    }

    public void interruptAsyncOperation() {
    }

    public void onTimeout() {
    }

    @Override // java.lang.Runnable
    public synchronized void run() {
        run(null, null, null);
    }

    public synchronized void run(Long l2, TimeUnit timeUnit, String str) {
        if (this.f1418b.getAndSet(true)) {
            o7.a("AsyncToSyncAdapter", "Attempted to call run() more than once on the same object.");
            return;
        }
        o7.a("Starting the operation %s and waiting for it to finish", str);
        startAsyncOperation();
        do {
            if (l2 != null) {
                try {
                    if (!this.f1417a.await(l2.longValue(), timeUnit)) {
                        onTimeout();
                    }
                } catch (InterruptedException unused) {
                    interruptAsyncOperation();
                }
            } else {
                this.f1417a.await();
            }
        } while (this.f1417a.getCount() > 0);
        o7.a("Completed the operation %s", str);
    }

    public abstract void startAsyncOperation();
}
