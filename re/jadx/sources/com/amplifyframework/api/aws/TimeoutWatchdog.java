package com.amplifyframework.api.aws;

import android.os.Handler;
import android.os.Looper;
import com.amplifyframework.api.ApiException;

/* JADX INFO: loaded from: classes18.dex */
final class TimeoutWatchdog {
    private final Handler handler = new Handler(Looper.getMainLooper());
    private long timeoutMs = -1;
    private Runnable timeoutAction = null;

    public synchronized void reset() {
        Runnable runnable = this.timeoutAction;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
            this.handler.postDelayed(this.timeoutAction, this.timeoutMs);
        }
    }

    public synchronized void start(Runnable runnable, long j2) throws ApiException {
        try {
            if (runnable == null) {
                throw new ApiException("Passed null action to watchdog.", "Sorry, we don’t have a recovery suggestion for this error.");
            }
            if (j2 <= 0) {
                throw new ApiException("timeoutMs must be > 0.", "Make sure you didn't set a negative timeout");
            }
            stop();
            this.timeoutMs = j2;
            this.timeoutAction = runnable;
            this.handler.postDelayed(runnable, j2);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void stop() {
        try {
            Runnable runnable = this.timeoutAction;
            if (runnable != null) {
                this.handler.removeCallbacks(runnable);
            }
            this.timeoutAction = null;
            this.timeoutMs = -1L;
        } catch (Throwable th) {
            throw th;
        }
    }
}
