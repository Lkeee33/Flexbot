package com.google.common.collect;

import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public interface ListMultimap<K, V> extends Multimap<K, V> {
    @Override // 
    List<V> get(K k2);

    @Override // 
    List<V> removeAll(Object obj);
}
