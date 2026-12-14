package com.amazon.client.metrics.thirdparty.configuration;

import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes23.dex */
public enum CodecType {
    PROTOCOL_BUFFERS("ProtocolBuffers"),
    STRING("String");

    private final String mName;

    CodecType(String str) {
        this.mName = str;
    }

    public static CodecType fromString(String str) throws MetricsConfigurationException {
        for (CodecType codecType : values()) {
            if (codecType.getName().equalsIgnoreCase(str)) {
                return codecType;
            }
        }
        throw new MetricsConfigurationException(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, " is not a valid Codec"));
    }

    public String getName() {
        return this.mName;
    }
}
