package com.google.common.cache;

import com.google.common.base.Function;

/* JADX INFO: loaded from: classes12.dex */
public interface LoadingCache<K, V> extends Cache<K, V>, Function<K, V> {
}
