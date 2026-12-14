package com.amazon.accesspoint.security.statemachine.interfaces;

import com.amazon.accesspoint.security.status.NetworkConnectionStatus;

/* JADX INFO: loaded from: classes22.dex */
public interface FSMStateChange {
    void onStateChange(NetworkConnectionStatus networkConnectionStatus);
}
