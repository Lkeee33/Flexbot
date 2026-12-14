package com.amazon.accesspoint.security.network.implementation;

import com.amazon.accesspoint.security.network.interfaces.NetworkConnectionStateObserver;
import com.amazon.accesspoint.security.statemachine.interfaces.FSMStateChange;
import com.amazon.accesspoint.security.status.NetworkConnectionStatus;

/* JADX INFO: loaded from: classes22.dex */
public class NetworkConnectionStateObserverlmpl extends NetworkConnectionStateObserver {
    private FSMStateChange stateChange;

    public NetworkConnectionStateObserverlmpl(FSMStateChange fSMStateChange) {
        if (fSMStateChange == null) {
            throw new NullPointerException("stateChange is marked non-null but is null");
        }
        this.stateChange = fSMStateChange;
    }

    @Override // io.reactivex.rxjava3.core.Observer
    public void onNext(NetworkConnectionStatus networkConnectionStatus) {
        this.stateChange.onStateChange(networkConnectionStatus);
    }
}
