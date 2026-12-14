package com.amazon.accesspoint.security.statemachine.states;

import com.amazon.accesspoint.security.exception.AuthenticationCoreException;
import com.amazon.accesspoint.security.exception.IOTDeviceException;
import com.amazon.accesspoint.security.status.NetworkConnectionStatus;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes22.dex */
public abstract class State {
    public ListenableFuture<Void> networkDataChange(byte[] bArr) throws AuthenticationCoreException, IOTDeviceException {
        throw new IOTDeviceException("Incorrect data call by device");
    }

    public ListenableFuture<Void> networkStateChange(NetworkConnectionStatus networkConnectionStatus) throws AuthenticationCoreException, IOTDeviceException {
        throw new IOTDeviceException("Incorrect StateEnum Transition", networkConnectionStatus != null ? networkConnectionStatus.getReason() : null);
    }
}
