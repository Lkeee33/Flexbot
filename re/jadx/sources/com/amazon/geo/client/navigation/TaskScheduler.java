package com.amazon.geo.client.navigation;

/* JADX INFO: loaded from: classes24.dex */
public abstract class TaskScheduler {
    public abstract void assertOnBackgroundThread();

    public abstract void assertOnMainThread();

    public abstract void enqueueOnceTask(TaskQueueIdentifier taskQueueIdentifier, OnceTask onceTask);

    public abstract boolean isMainThread();
}
