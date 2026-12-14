package com.amazon.accesspoint.security.network.interfaces;

import com.amazon.accesspoint.security.status.NetworkConnectionStatus;
import io.reactivex.rxjava3.observers.ResourceObserver;

/* JADX INFO: loaded from: classes22.dex */
public abstract class NetworkConnectionStateObserver extends ResourceObserver<NetworkConnectionStatus> {
    @Override // io.reactivex.rxjava3.core.Observer
    public void onComplete() {
    }

    @Override // io.reactivex.rxjava3.core.Observer
    public void onError(Throwable th) {
    }
}
