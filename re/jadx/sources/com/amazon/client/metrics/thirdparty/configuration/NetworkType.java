package com.amazon.client.metrics.thirdparty.configuration;

import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes23.dex */
public enum NetworkType {
    WIFI("Wifi"),
    ETHERNET("Ethernet"),
    WAN("Wan");

    private final String mName;

    NetworkType(String str) {
        this.mName = str;
    }

    public static NetworkType fromString(String str) throws MetricsConfigurationException {
        for (NetworkType networkType : values()) {
            if (networkType.getName().equalsIgnoreCase(str)) {
                return networkType;
            }
        }
        throw new MetricsConfigurationException(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, " is not a valid NetworkType"));
    }

    public String getName() {
        return this.mName;
    }
}
