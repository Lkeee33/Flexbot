package com.amazon.camel.droid.serializers.requesthandlers;

import com.amazon.camel.droid.common.exceptions.CamelCoreException;
import com.amazon.camel.droid.serializers.IdManagerException;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes23.dex */
public interface RequestHandler<T, S> {
    void close();

    ListenableFuture<S> send(T t2) throws CamelCoreException, IdManagerException;
}
