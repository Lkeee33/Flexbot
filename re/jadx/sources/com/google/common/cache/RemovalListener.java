package com.google.common.cache;

/* JADX INFO: loaded from: classes12.dex */
public interface RemovalListener<K, V> {
    void onRemoval(RemovalNotification<K, V> removalNotification);
}
