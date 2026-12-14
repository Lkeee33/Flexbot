package com.google.common.cache;

import java.util.AbstractMap;

/* JADX INFO: loaded from: classes12.dex */
public final class RemovalNotification<K, V> extends AbstractMap.SimpleImmutableEntry<K, V> {
    private static final long serialVersionUID = 0;

    public RemovalNotification() {
        throw null;
    }

    public static <K, V> RemovalNotification<K, V> create(K k2, V v2, RemovalCause removalCause) {
        RemovalNotification<K, V> removalNotification = new RemovalNotification<>(k2, v2);
        return removalNotification;
    }
}
