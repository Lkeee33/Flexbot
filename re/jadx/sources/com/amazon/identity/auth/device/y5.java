package com.amazon.identity.auth.device;

import android.os.Handler;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class y5 {

    /* JADX INFO: compiled from: DCP */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f3021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f3022b;

        public a(Runnable runnable, CountDownLatch countDownLatch) {
            this.f3021a = runnable;
            this.f3022b = countDownLatch;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f3021a.run();
            } finally {
                this.f3022b.countDown();
            }
        }
    }

    public static void a(Handler handler, Runnable runnable) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        handler.post(new a(runnable, countDownLatch));
        try {
            countDownLatch.await();
        } catch (InterruptedException e2) {
            o7.a("HandlerHelpers", "Latch was interrupted.", e2);
        }
    }
}
