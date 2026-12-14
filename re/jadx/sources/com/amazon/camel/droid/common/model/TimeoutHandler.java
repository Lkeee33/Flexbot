package com.amazon.camel.droid.common.model;

import android.os.Handler;

/* JADX INFO: loaded from: classes23.dex */
public class TimeoutHandler {
    private Handler handler;
    private Runnable timeoutCallback;

    public TimeoutHandler(Handler handler, Runnable runnable) {
        if (handler == null) {
            throw new NullPointerException("handler is marked non-null but is null");
        }
        if (runnable == null) {
            throw new NullPointerException("timeoutCallback is marked non-null but is null");
        }
        this.handler = handler;
        this.timeoutCallback = runnable;
    }

    public Handler getHandler() {
        return this.handler;
    }

    public Runnable getTimeoutCallback() {
        return this.timeoutCallback;
    }

    public void removeTimer() {
        this.handler.removeCallbacks(this.timeoutCallback);
    }

    public void startTimer(long j2) {
        this.handler.postDelayed(this.timeoutCallback, j2);
    }
}
