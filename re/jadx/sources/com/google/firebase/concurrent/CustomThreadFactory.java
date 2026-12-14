package com.google.firebase.concurrent;

import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes14.dex */
public final class CustomThreadFactory implements ThreadFactory {
    private static final ThreadFactory DEFAULT = Executors.defaultThreadFactory();
    public final String namePrefix;
    public final StrictMode.ThreadPolicy policy;
    public final int priority;
    public final AtomicLong threadCount = new AtomicLong();

    public CustomThreadFactory(String str, int i2, StrictMode.ThreadPolicy threadPolicy) {
        this.namePrefix = str;
        this.priority = i2;
        this.policy = threadPolicy;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = DEFAULT.newThread(new CustomThreadFactory$$ExternalSyntheticLambda0(0, this, runnable));
        Locale locale = Locale.ROOT;
        threadNewThread.setName(this.namePrefix + " Thread #" + this.threadCount.getAndIncrement());
        return threadNewThread;
    }
}
