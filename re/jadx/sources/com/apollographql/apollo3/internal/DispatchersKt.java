package com.apollographql.apollo3.internal;

import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: dispatchers.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class DispatchersKt {
    private static final CoroutineDispatcher defaultDispatcher = Dispatchers.getIO();

    public static final void failOnNativeIfLegacyMemoryManager() {
    }

    public static final CoroutineDispatcher getDefaultDispatcher() {
        return defaultDispatcher;
    }
}
