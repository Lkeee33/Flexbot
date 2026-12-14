package com.google.android.datatransport.runtime.firebase.transport;

/* JADX INFO: loaded from: classes5.dex */
public final class GlobalMetrics {
    private static final GlobalMetrics DEFAULT_INSTANCE = new GlobalMetrics(new Builder().storage_metrics_);
    public final StorageMetrics storage_metrics_;

    public static final class Builder {
        public StorageMetrics storage_metrics_ = null;
    }

    public GlobalMetrics(StorageMetrics storageMetrics) {
        this.storage_metrics_ = storageMetrics;
    }

    public static GlobalMetrics getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return new Builder();
    }
}
