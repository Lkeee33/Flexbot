package com.amazon.minerva.client.thirdparty.utils;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes26.dex */
public class LRUCache<K, V> extends LinkedHashMap<K, V> {
    private final int CAPACITY;
    private LinkedHashMap<K, V> map;

    public LRUCache(int i2) {
        super(i2, 0.75f, true);
        this.CAPACITY = i2;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Objects.requireNonNull(obj, "Key cannot be null in get method.");
        if (containsKey(obj)) {
            return (V) super.get(obj);
        }
        return null;
    }

    public int getCapacity() {
        return this.CAPACITY;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K k2, V v2) {
        Objects.requireNonNull(k2, "Key cannot be null in put method.");
        Objects.requireNonNull(v2, "Value cannot be null in put method.");
        return (V) super.put(k2, v2);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry entry) {
        return size() > this.CAPACITY;
    }
}
