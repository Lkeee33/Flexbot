package com.amazon.camel.droid.cleaner;

import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.disposables.Disposable;

/* JADX INFO: loaded from: classes23.dex */
public class LayerCleanerImpl implements LayerCleaner {
    private CompositeDisposable compositeDisposable;

    public LayerCleanerImpl(CompositeDisposable compositeDisposable) {
        if (compositeDisposable == null) {
            throw new NullPointerException("compositeDisposable is marked non-null but is null");
        }
        this.compositeDisposable = compositeDisposable;
    }

    @Override // com.amazon.camel.droid.cleaner.LayerCleaner
    public void addObserver(Disposable disposable) {
        this.compositeDisposable.add(disposable);
    }

    @Override // com.amazon.camel.droid.cleaner.LayerCleaner
    public void clean() {
        this.compositeDisposable.clear();
    }
}
