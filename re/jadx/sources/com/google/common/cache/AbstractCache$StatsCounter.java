package com.google.common.cache;

/* JADX INFO: loaded from: classes12.dex */
public interface AbstractCache$StatsCounter {
    void recordEviction();

    void recordHits();

    void recordLoadException(long j2);

    void recordLoadSuccess(long j2);

    void recordMisses();
}
