package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.system;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public interface Connectivity {
    boolean hasWAN();

    boolean hasWifi();

    boolean hasWired();

    boolean isConnected();
}
