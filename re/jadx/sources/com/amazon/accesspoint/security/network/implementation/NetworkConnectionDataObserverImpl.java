package com.amazon.accesspoint.security.network.implementation;

import com.amazon.accesspoint.security.network.interfaces.NetworkConnectionDataObserver;
import com.amazon.accesspoint.security.statemachine.interfaces.FSMDataReceived;

/* JADX INFO: loaded from: classes22.dex */
public class NetworkConnectionDataObserverImpl extends NetworkConnectionDataObserver {
    private FSMDataReceived fsmDataReceived;

    public NetworkConnectionDataObserverImpl(FSMDataReceived fSMDataReceived) {
        if (fSMDataReceived == null) {
            throw new NullPointerException("fsmDataReceived is marked non-null but is null");
        }
        this.fsmDataReceived = fSMDataReceived;
    }

    @Override // io.reactivex.rxjava3.core.Observer
    public void onNext(byte[] bArr) {
        this.fsmDataReceived.onDataReceived(bArr);
    }
}
