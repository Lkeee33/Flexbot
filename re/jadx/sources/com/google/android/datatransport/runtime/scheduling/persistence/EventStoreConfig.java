package com.google.android.datatransport.runtime.scheduling.persistence;

import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class EventStoreConfig {
    static final EventStoreConfig DEFAULT;
    private static final long DURATION_ONE_WEEK_MS = 604800000;
    private static final int LOAD_BATCH_SIZE = 200;
    private static final int LOCK_TIME_OUT_MS = 10000;
    private static final int MAX_BLOB_BYTE_SIZE_PER_ROW = 81920;
    private static final long MAX_DB_STORAGE_SIZE_IN_BYTES = 10485760;

    public static abstract class Builder {
        public abstract AutoValue_EventStoreConfig.Builder setMaxStorageSizeInBytes();
    }

    static {
        AutoValue_EventStoreConfig.Builder maxStorageSizeInBytes = builder().setMaxStorageSizeInBytes();
        maxStorageSizeInBytes.loadBatchSize = 200;
        maxStorageSizeInBytes.criticalSectionEnterTimeoutMs = 10000;
        maxStorageSizeInBytes.eventCleanUpAge = Long.valueOf(DURATION_ONE_WEEK_MS);
        maxStorageSizeInBytes.maxBlobByteSizePerRow = Integer.valueOf(MAX_BLOB_BYTE_SIZE_PER_ROW);
        String strM = maxStorageSizeInBytes.maxStorageSizeInBytes == null ? " maxStorageSizeInBytes" : "";
        if (maxStorageSizeInBytes.loadBatchSize == null) {
            strM = strM.concat(" loadBatchSize");
        }
        if (maxStorageSizeInBytes.criticalSectionEnterTimeoutMs == null) {
            strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, " criticalSectionEnterTimeoutMs");
        }
        if (maxStorageSizeInBytes.eventCleanUpAge == null) {
            strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, " eventCleanUpAge");
        }
        if (maxStorageSizeInBytes.maxBlobByteSizePerRow == null) {
            strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, " maxBlobByteSizePerRow");
        }
        if (!strM.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(strM));
        }
        DEFAULT = new AutoValue_EventStoreConfig(maxStorageSizeInBytes.loadBatchSize.intValue(), maxStorageSizeInBytes.criticalSectionEnterTimeoutMs.intValue(), maxStorageSizeInBytes.maxBlobByteSizePerRow.intValue(), maxStorageSizeInBytes.maxStorageSizeInBytes.longValue(), maxStorageSizeInBytes.eventCleanUpAge.longValue());
    }

    public static Builder builder() {
        return new AutoValue_EventStoreConfig.Builder();
    }

    public abstract int getCriticalSectionEnterTimeoutMs();

    public abstract long getEventCleanUpAge();

    public abstract int getLoadBatchSize();

    public abstract int getMaxBlobByteSizePerRow();

    public abstract long getMaxStorageSizeInBytes();
}
