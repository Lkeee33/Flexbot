package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes12.dex */
public interface AsyncFunction<I, O> {
    ListenableFuture<O> apply(I i2) throws Exception;
}
