package com.google.android.datatransport.runtime.firebase.transport;

/* JADX INFO: loaded from: classes5.dex */
public final class StorageMetrics {
    private static final StorageMetrics DEFAULT_INSTANCE;
    public final long current_cache_size_bytes_;
    public final long max_cache_size_bytes_;

    public static final class Builder {
        public long current_cache_size_bytes_ = 0;
        public long max_cache_size_bytes_ = 0;
    }

    static {
        Builder builder = new Builder();
        DEFAULT_INSTANCE = new StorageMetrics(builder.current_cache_size_bytes_, builder.max_cache_size_bytes_);
    }

    public StorageMetrics(long j2, long j3) {
        this.current_cache_size_bytes_ = j2;
        this.max_cache_size_bytes_ = j3;
    }

    public static StorageMetrics getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return new Builder();
    }
}
