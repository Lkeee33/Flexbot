package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
public abstract class ImmutableMultimap<K, V> extends BaseImmutableMultimap<K, V> implements Serializable {
    private static final long serialVersionUID = 0;
    public final transient ImmutableMap<K, ? extends ImmutableCollection<V>> map;
    public final transient int size;

    /* JADX INFO: renamed from: com.google.common.collect.ImmutableMultimap$1, reason: invalid class name */
    public class AnonymousClass1 extends UnmodifiableIterator<Map.Entry<K, V>> {
        public final UnmodifiableIterator asMapItr;
        public K currentKey = null;
        public UnmodifiableIterator valueItr = Iterators.emptyIterator();

        public AnonymousClass1(ImmutableMultimap immutableMultimap) {
            this.asMapItr = immutableMultimap.map.entrySet().iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.valueItr.hasNext() || this.asMapItr.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (!this.valueItr.hasNext()) {
                Map.Entry entry = (Map.Entry) this.asMapItr.next();
                this.currentKey = (K) entry.getKey();
                this.valueItr = ((ImmutableCollection) entry.getValue()).iterator();
            }
            K k2 = this.currentKey;
            Objects.requireNonNull(k2);
            return Maps.immutableEntry(k2, this.valueItr.next());
        }
    }

    public static class Builder<K, V> {
        public Map<K, ImmutableCollection.Builder<V>> builderMap;

        public Builder() {
        }

        public Builder(int i2) {
            if (i2 > 0) {
                this.builderMap = Platform.preservesInsertionOrderOnPutsMapWithExpectedSize(i2);
            }
        }

        public final void combine(Builder builder) {
            Map<K, ImmutableCollection.Builder<V>> map = builder.builderMap;
            if (map != null) {
                for (Map.Entry<K, ImmutableCollection.Builder<V>> entry : map.entrySet()) {
                    K key = entry.getKey();
                    ImmutableCollection<V> immutableCollectionBuild = entry.getValue().build();
                    if (key == null) {
                        throw new NullPointerException("null key in entry: null=" + Iterables.toString(immutableCollectionBuild));
                    }
                    Iterator<V> it = immutableCollectionBuild.iterator();
                    if (it.hasNext()) {
                        Map<K, ImmutableCollection.Builder<V>> mapPreservesInsertionOrderOnPutsMap = this.builderMap;
                        if (mapPreservesInsertionOrderOnPutsMap == null) {
                            mapPreservesInsertionOrderOnPutsMap = Platform.preservesInsertionOrderOnPutsMap();
                            this.builderMap = mapPreservesInsertionOrderOnPutsMap;
                        }
                        ImmutableCollection.Builder<V> builderNewValueCollectionBuilderWithExpectedSize = mapPreservesInsertionOrderOnPutsMap.get(key);
                        if (builderNewValueCollectionBuilderWithExpectedSize == null) {
                            builderNewValueCollectionBuilderWithExpectedSize = newValueCollectionBuilderWithExpectedSize(expectedValueCollectionSize(immutableCollectionBuild));
                            Map<K, ImmutableCollection.Builder<V>> mapPreservesInsertionOrderOnPutsMap2 = this.builderMap;
                            if (mapPreservesInsertionOrderOnPutsMap2 == null) {
                                mapPreservesInsertionOrderOnPutsMap2 = Platform.preservesInsertionOrderOnPutsMap();
                                this.builderMap = mapPreservesInsertionOrderOnPutsMap2;
                            }
                            mapPreservesInsertionOrderOnPutsMap2.put(key, builderNewValueCollectionBuilderWithExpectedSize);
                        }
                        while (it.hasNext()) {
                            V next = it.next();
                            CollectPreconditions.checkEntryNotNull(key, next);
                            builderNewValueCollectionBuilderWithExpectedSize.add(next);
                        }
                    }
                }
            }
        }

        public int expectedValueCollectionSize(Iterable iterable) {
            if (iterable instanceof Collection) {
                return Math.max(4, ((Collection) iterable).size());
            }
            return 4;
        }

        public ImmutableCollection.Builder<V> newValueCollectionBuilderWithExpectedSize(int i2) {
            return ImmutableList.builderWithExpectedSize(i2);
        }

        public Builder<K, V> put(K k2, V v2) {
            CollectPreconditions.checkEntryNotNull(k2, v2);
            Map<K, ImmutableCollection.Builder<V>> mapPreservesInsertionOrderOnPutsMap = this.builderMap;
            if (mapPreservesInsertionOrderOnPutsMap == null) {
                mapPreservesInsertionOrderOnPutsMap = Platform.preservesInsertionOrderOnPutsMap();
                this.builderMap = mapPreservesInsertionOrderOnPutsMap;
            }
            ImmutableCollection.Builder<V> builderNewValueCollectionBuilderWithExpectedSize = mapPreservesInsertionOrderOnPutsMap.get(k2);
            if (builderNewValueCollectionBuilderWithExpectedSize == null) {
                builderNewValueCollectionBuilderWithExpectedSize = newValueCollectionBuilderWithExpectedSize(4);
                Map<K, ImmutableCollection.Builder<V>> mapPreservesInsertionOrderOnPutsMap2 = this.builderMap;
                if (mapPreservesInsertionOrderOnPutsMap2 == null) {
                    mapPreservesInsertionOrderOnPutsMap2 = Platform.preservesInsertionOrderOnPutsMap();
                    this.builderMap = mapPreservesInsertionOrderOnPutsMap2;
                }
                mapPreservesInsertionOrderOnPutsMap2.put(k2, builderNewValueCollectionBuilderWithExpectedSize);
            }
            builderNewValueCollectionBuilderWithExpectedSize.add(v2);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void put(Map.Entry entry) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public static class EntryCollection<K, V> extends ImmutableCollection<Map.Entry<K, V>> {
        private static final long serialVersionUID = 0;
        public final ImmutableMultimap<K, V> multimap;

        public EntryCollection(ImmutableMultimap<K, V> immutableMultimap) {
            this.multimap = immutableMultimap;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.multimap.containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final UnmodifiableIterator<Map.Entry<K, V>> iterator() {
            ImmutableMultimap<K, V> immutableMultimap = this.multimap;
            immutableMultimap.getClass();
            return new AnonymousClass1(immutableMultimap);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return this.multimap.size;
        }
    }

    public ImmutableMultimap(int i2, ImmutableMap immutableMap) {
        this.map = immutableMap;
        this.size = i2;
    }

    public static <K, V> Builder<K, V> builder() {
        return new Builder<>();
    }

    public static <K, V> Builder<K, V> builderWithExpectedKeys(int i2) {
        CollectPreconditions.checkNonnegative(i2, "expectedKeys");
        return new Builder<>(i2);
    }

    public static <K, V> ImmutableMultimap<K, V> copyOf(Multimap<? extends K, ? extends V> multimap) {
        if (multimap instanceof ImmutableMultimap) {
            ImmutableMultimap<K, V> immutableMultimap = (ImmutableMultimap) multimap;
            if (!immutableMultimap.map.isPartialView()) {
                return immutableMultimap;
            }
        }
        return ImmutableListMultimap.copyOf((Multimap) multimap);
    }

    public static <K, V> ImmutableMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return ImmutableListMultimap.copyOf((Iterable) iterable);
    }

    public static <K, V> ImmutableMultimap<K, V> of() {
        return ImmutableListMultimap.of();
    }

    public static <K, V> ImmutableMultimap<K, V> of(K k2, V v2) {
        return ImmutableListMultimap.of((Object) k2, (Object) v2);
    }

    public static <K, V> ImmutableMultimap<K, V> of(K k2, V v2, K k3, V v3) {
        return ImmutableListMultimap.of((Object) k2, (Object) v2, (Object) k3, (Object) v3);
    }

    public static <K, V> ImmutableMultimap<K, V> of(K k2, V v2, K k3, V v3, K k4, V v4) {
        return ImmutableListMultimap.of((Object) k2, (Object) v2, (Object) k3, (Object) v3, (Object) k4, (Object) v4);
    }

    public static <K, V> ImmutableMultimap<K, V> of(K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        return ImmutableListMultimap.of((Object) k2, (Object) v2, (Object) k3, (Object) v3, (Object) k4, (Object) v4, (Object) k5, (Object) v5);
    }

    public static <K, V> ImmutableMultimap<K, V> of(K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6) {
        return ImmutableListMultimap.of((Object) k2, (Object) v2, (Object) k3, (Object) v3, (Object) k4, (Object) v4, (Object) k5, (Object) v5, (Object) k6, (Object) v6);
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public ImmutableMap<K, Collection<V>> asMap() {
        return this.map;
    }

    @Override // com.google.common.collect.Multimap
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multimap
    public final boolean containsKey(Object obj) {
        return this.map.containsKey(obj);
    }

    @Override // com.google.common.collect.AbstractMultimap
    public final Map<K, Collection<V>> createAsMap() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.AbstractMultimap
    public final Collection createEntries() {
        return new EntryCollection(this);
    }

    @Override // com.google.common.collect.AbstractMultimap
    public final Set<K> createKeySet() {
        throw new AssertionError("unreachable");
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public ImmutableCollection<Map.Entry<K, V>> entries() {
        return (ImmutableCollection) super.entries();
    }

    @Override // com.google.common.collect.AbstractMultimap
    public final UnmodifiableIterator<Map.Entry<K, V>> entryIterator() {
        return new AnonymousClass1(this);
    }

    @Override // com.google.common.collect.AbstractMultimap
    public final Iterator entryIterator() {
        return new AnonymousClass1(this);
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public abstract ImmutableCollection<V> get(K k2);

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public final Set keySet() {
        return this.map.keySet();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    @Deprecated
    public final boolean put(K k2, V v2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    @Deprecated
    public final boolean putAll(Multimap<? extends K, ? extends V> multimap) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    @Deprecated
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public ImmutableCollection removeAll() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    @Deprecated
    public /* bridge */ /* synthetic */ Collection removeAll(Object obj) {
        removeAll();
        throw null;
    }

    @Override // com.google.common.collect.Multimap
    public final int size() {
        return this.size;
    }
}
