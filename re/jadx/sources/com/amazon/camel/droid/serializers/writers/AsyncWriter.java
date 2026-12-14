package com.amazon.camel.droid.serializers.writers;

import com.amazon.camel.droid.common.exceptions.CamelCoreException;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes23.dex */
public interface AsyncWriter<T> {
    ListenableFuture<Void> write(T t2) throws CamelCoreException;
}
