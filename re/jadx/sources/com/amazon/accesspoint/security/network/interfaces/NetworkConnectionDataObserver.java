package com.amazon.accesspoint.security.network.interfaces;

import io.reactivex.rxjava3.observers.ResourceObserver;

/* JADX INFO: loaded from: classes22.dex */
public abstract class NetworkConnectionDataObserver extends ResourceObserver<byte[]> {
    @Override // io.reactivex.rxjava3.core.Observer
    public void onComplete() {
    }

    @Override // io.reactivex.rxjava3.core.Observer
    public void onError(Throwable th) {
    }
}
