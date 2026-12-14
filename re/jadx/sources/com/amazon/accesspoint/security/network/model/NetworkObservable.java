package com.amazon.accesspoint.security.network.model;

import com.amazon.accesspoint.security.status.NetworkConnectionStatus;
import io.reactivex.rxjava3.core.Observable;

/* JADX INFO: loaded from: classes22.dex */
public class NetworkObservable {
    private Observable<NetworkConnectionStatus> networkConnectionStatus;
    private Observable<byte[]> networkData;

    public NetworkObservable(Observable<NetworkConnectionStatus> observable, Observable<byte[]> observable2) {
        if (observable == null) {
            throw new NullPointerException("networkConnectionStatus is marked non-null but is null");
        }
        if (observable2 == null) {
            throw new NullPointerException("networkData is marked non-null but is null");
        }
        this.networkConnectionStatus = observable;
        this.networkData = observable2;
    }

    public Observable<NetworkConnectionStatus> getNetworkConnectionStatus() {
        return this.networkConnectionStatus;
    }

    public Observable<byte[]> getNetworkData() {
        return this.networkData;
    }
}
