package com.amazon.accesspoint.security.commons.utils;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes22.dex */
public final class AuthenticationExecutorService {
    private static ExecutorService executorService = Executors.newCachedThreadPool();

    private AuthenticationExecutorService() {
    }

    public static ExecutorService getExecutorService() {
        return executorService;
    }
}
