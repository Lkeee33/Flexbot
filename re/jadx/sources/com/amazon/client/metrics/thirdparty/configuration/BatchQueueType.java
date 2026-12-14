package com.amazon.client.metrics.thirdparty.configuration;

import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes23.dex */
public enum BatchQueueType {
    VOLATILE("Volatile"),
    NON_VOLATILE("NonVolatile"),
    SEMI_VOLATILE("SemiVolatile");

    private final String mName;

    BatchQueueType(String str) {
        this.mName = str;
    }

    public static BatchQueueType fromString(String str) throws MetricsConfigurationException {
        for (BatchQueueType batchQueueType : values()) {
            if (batchQueueType.getName().equalsIgnoreCase(str)) {
                return batchQueueType;
            }
        }
        throw new MetricsConfigurationException(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, " is not a valid BatchQueueType"));
    }

    public String getName() {
        return this.mName;
    }
}
