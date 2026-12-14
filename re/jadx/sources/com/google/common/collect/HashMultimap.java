package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
public final class HashMultimap<K, V> extends HashMultimapGwtSerializationDependencies<K, V> {
    private static final int DEFAULT_VALUES_PER_KEY = 2;
    private static final long serialVersionUID = 0;
    public transient int expectedValuesPerKey;

    private HashMultimap() {
        this(12, 2);
    }

    public HashMultimap(int i2, int i3) {
        super(Platform.newHashMapWithExpectedSize(i2));
        this.expectedValuesPerKey = 2;
        Preconditions.checkArgument(i3 >= 0);
        this.expectedValuesPerKey = i3;
    }

    public static <K, V> HashMultimap<K, V> create() {
        return new HashMultimap<>();
    }

    public static <K, V> HashMultimap<K, V> create(int i2, int i3) {
        return new HashMultimap<>(i2, i3);
    }

    public static <K, V> HashMultimap<K, V> create(Multimap<? extends K, ? extends V> multimap) {
        HashMultimap<K, V> hashMultimap = new HashMultimap<>(Platform.newHashMapWithExpectedSize(multimap.keySet().size()));
        hashMultimap.expectedValuesPerKey = 2;
        hashMultimap.putAll(multimap);
        return hashMultimap;
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
    public final Collection createCollection() {
        return Platform.newHashSetWithExpectedSize(this.expectedValuesPerKey);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
    public final Set<V> createCollection() {
        return Platform.newHashSetWithExpectedSize(this.expectedValuesPerKey);
    }
}
