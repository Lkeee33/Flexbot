package com.google.firebase.messaging;

import androidx.annotation.GuardedBy;
import androidx.collection.ArrayMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes14.dex */
public final class RequestDeduplicator {
    public final Executor executor;

    @GuardedBy("this")
    public final ArrayMap getTokenRequests = new ArrayMap();

    public RequestDeduplicator(ExecutorService executorService) {
        this.executor = executorService;
    }
}
