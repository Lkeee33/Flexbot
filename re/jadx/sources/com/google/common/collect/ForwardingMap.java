package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
public abstract class ForwardingMap<K, V> extends ForwardingObject implements Map<K, V> {
    @Override // java.util.Map
    public final void clear() {
        delegate().clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return delegate().containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return delegate().containsValue(obj);
    }

    @Override // com.google.common.collect.ForwardingObject
    public abstract Map<K, V> delegate();

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return delegate().entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // java.util.Map
    public final V get(Object obj) {
        return delegate().get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return delegate().hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return delegate().isEmpty();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return delegate().keySet();
    }

    @Override // java.util.Map
    public final V put(K k2, V v2) {
        return delegate().put(k2, v2);
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        delegate().putAll(map);
    }

    @Override // java.util.Map
    public final V remove(Object obj) {
        return delegate().remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        return delegate().size();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return delegate().values();
    }
}
