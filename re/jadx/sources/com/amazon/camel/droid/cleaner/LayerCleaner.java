package com.amazon.camel.droid.cleaner;

import io.reactivex.rxjava3.disposables.Disposable;

/* JADX INFO: loaded from: classes23.dex */
public interface LayerCleaner {
    void addObserver(Disposable disposable);

    void clean();
}
