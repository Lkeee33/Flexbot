package com.bugsnag.android.internal;

/* JADX INFO: compiled from: ThreadSampler.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class ThreadSampler {
    public final StackTreeNode sampleRoot = new StackTreeNode();
    public final Thread thread;

    public ThreadSampler(Thread thread) {
        this.thread = thread;
    }
}
