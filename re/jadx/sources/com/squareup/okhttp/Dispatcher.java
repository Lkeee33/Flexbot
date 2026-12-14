package com.squareup.okhttp;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes19.dex */
public final class Dispatcher {
    public final ArrayDeque executedCalls;

    public Dispatcher() {
        new ArrayDeque();
        new ArrayDeque();
        this.executedCalls = new ArrayDeque();
    }

    public final synchronized void finished(Call call) {
        if (!this.executedCalls.remove(call)) {
            throw new AssertionError("Call wasn't in-flight!");
        }
    }
}
