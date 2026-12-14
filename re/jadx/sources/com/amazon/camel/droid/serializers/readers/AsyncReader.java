package com.amazon.camel.droid.serializers.readers;

import io.reactivex.rxjava3.core.ObservableSource;

/* JADX INFO: loaded from: classes23.dex */
public interface AsyncReader<S> extends ObservableSource<S> {
    void close();
}
