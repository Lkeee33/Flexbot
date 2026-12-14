package com.birbit.android.jobqueue.timer;

import com.birbit.android.jobqueue.log.JqLog;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes26.dex */
public class SystemTimer implements Timer {
    public final long startNs;
    public final long startWallClock;

    public SystemTimer() {
        JqLog.d("creating system timer", new Object[0]);
        this.startWallClock = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        this.startNs = System.nanoTime();
    }

    public final long nanoTime() {
        return (System.nanoTime() - this.startNs) + this.startWallClock;
    }
}
