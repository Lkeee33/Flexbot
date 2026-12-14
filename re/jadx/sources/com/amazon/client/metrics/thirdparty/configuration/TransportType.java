package com.amazon.client.metrics.thirdparty.configuration;

import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes23.dex */
public enum TransportType {
    HTTP("Http"),
    OUTPUT_STREAM("OutputStream");

    private final String mName;

    TransportType(String str) {
        this.mName = str;
    }

    public static TransportType fromString(String str) throws MetricsConfigurationException {
        for (TransportType transportType : values()) {
            if (transportType.getName().equalsIgnoreCase(str)) {
                return transportType;
            }
        }
        throw new MetricsConfigurationException(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, " is not a valid TransportType"));
    }

    public String getName() {
        return this.mName;
    }
}
