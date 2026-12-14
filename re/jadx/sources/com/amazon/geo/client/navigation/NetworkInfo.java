package com.amazon.geo.client.navigation;

/* JADX INFO: loaded from: classes24.dex */
public abstract class NetworkInfo {
    public abstract boolean isConnectedToWifi();

    public abstract boolean isSignalStrengthAvailable();

    public abstract int signalStrength();
}
