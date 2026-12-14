package com.amazon.geo.client.navigation;

/* JADX INFO: loaded from: classes24.dex */
public abstract class NetworkChangeListenersHolder {
    public abstract void addListener(NetworkChangeListener networkChangeListener);

    public abstract NetworkType getCurrentNetworkType();

    public abstract void removeListener(NetworkChangeListener networkChangeListener);
}
