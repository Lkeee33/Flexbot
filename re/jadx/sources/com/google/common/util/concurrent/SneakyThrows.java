package com.google.common.util.concurrent;

import java.lang.Throwable;

/* JADX INFO: loaded from: classes12.dex */
public final class SneakyThrows<T extends Throwable> {
    private SneakyThrows() {
    }

    public static Error sneakyThrow(Throwable th) throws Throwable {
        new SneakyThrows();
        throw th;
    }
}
