package com.google.common.collect;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
public interface BiMap<K, V> extends Map<K, V> {
    BiMap<V, K> inverse();

    @Override // java.util.Map
    Set<V> values();
}
