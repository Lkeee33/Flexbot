package com.amazon.camel.droid.communication.model;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes23.dex */
public enum BluetoothStatus {
    BLUETOOTH_ENABLED("BLUETOOTH_ENABLED");

    private static Map bluetoothStatusMap = new HashMap();
    private String value;

    static {
        for (BluetoothStatus bluetoothStatus : values()) {
            bluetoothStatusMap.put(bluetoothStatus.value, bluetoothStatus);
        }
    }

    BluetoothStatus(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
