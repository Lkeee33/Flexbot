package com.reactnativecommunity.netinfo.types;

import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;

/* JADX INFO: loaded from: classes17.dex */
public enum ConnectionType {
    BLUETOOTH(DeviceInformationInspector.BLUETOOTH),
    CELLULAR("cellular"),
    ETHERNET("ethernet"),
    NONE("none"),
    UNKNOWN("unknown"),
    WIFI("wifi"),
    WIMAX("wimax"),
    VPN("vpn");

    public final String label;

    ConnectionType(String str) {
        this.label = str;
    }
}
