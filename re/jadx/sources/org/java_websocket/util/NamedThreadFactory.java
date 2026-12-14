package org.java_websocket.util;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes21.dex */
public final class NamedThreadFactory implements ThreadFactory {
    public final boolean daemon;
    public final ThreadFactory defaultThreadFactory = Executors.defaultThreadFactory();
    public final AtomicInteger threadNumber = new AtomicInteger(1);
    public final String threadPrefix = "connectionLostChecker";

    public NamedThreadFactory(boolean z2) {
        this.daemon = z2;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.defaultThreadFactory.newThread(runnable);
        threadNewThread.setDaemon(this.daemon);
        threadNewThread.setName(this.threadPrefix + "-" + this.threadNumber);
        return threadNewThread;
    }
}
