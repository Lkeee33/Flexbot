package com.amazon.identity.auth.device.metrics;

import com.amazonaws.cognito.clientcontext.datacollection.DataRecordKey;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public enum SSOMetrics$AccountProperties {
    DeviceName(DataRecordKey.MODEL),
    DeviceEmail("DeviceEmail"),
    General("General");

    private final String mName;

    SSOMetrics$AccountProperties(String str) {
        this.mName = str;
    }

    public String getName() {
        return this.mName;
    }
}
