package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes15.dex */
public final class MapField<K, V> {
    public final Converter<K, V> converter;
    public volatile boolean isMutable;
    public ArrayList listData;
    public MutatabilityAwareMap<K, V> mapData;
    public volatile StorageMode mode;

    public interface Converter<K, V> {
    }

    public static class ImmutableMessageConverter<K, V> implements Converter<K, V> {
        public final MapEntry<K, V> defaultEntry;

        public ImmutableMessageConverter(MapEntry<K, V> mapEntry) {
            this.defaultEntry = mapEntry;
        }
    }

    public static class MutatabilityAwareMap<K, V> implements Map<K, V> {
        public final Map<K, V> delegate;
        public final MapField mutabilityOracle;

        public static class MutatabilityAwareCollection<E> implements Collection<E> {
            public final Collection<E> delegate;
            public final MapField mutabilityOracle;

            public MutatabilityAwareCollection(MapField mapField, Collection collection) {
                this.mutabilityOracle = mapField;
                this.delegate = collection;
            }

            @Override // java.util.Collection
            public final boolean add(E e2) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Collection
            public final boolean addAll(Collection<? extends E> collection) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Collection
            public final void clear() {
                this.mutabilityOracle.ensureMutable();
                this.delegate.clear();
            }

            @Override // java.util.Collection
            public final boolean contains(Object obj) {
                return this.delegate.contains(obj);
            }

            @Override // java.util.Collection
            public final boolean containsAll(Collection<?> collection) {
                return this.delegate.containsAll(collection);
            }

            @Override // java.util.Collection
            public final boolean equals(Object obj) {
                return this.delegate.equals(obj);
            }

            @Override // java.util.Collection
            public final int hashCode() {
                return this.delegate.hashCode();
            }

            @Override // java.util.Collection
            public final boolean isEmpty() {
                return this.delegate.isEmpty();
            }

            @Override // java.util.Collection, java.lang.Iterable
            public final Iterator<E> iterator() {
                return new MutatabilityAwareIterator(this.mutabilityOracle, this.delegate.iterator());
            }

            @Override // java.util.Collection
            public final boolean remove(Object obj) {
                this.mutabilityOracle.ensureMutable();
                return this.delegate.remove(obj);
            }

            @Override // java.util.Collection
            public final boolean removeAll(Collection<?> collection) {
                this.mutabilityOracle.ensureMutable();
                return this.delegate.removeAll(collection);
            }

            @Override // java.util.Collection
            public final boolean retainAll(Collection<?> collection) {
                this.mutabilityOracle.ensureMutable();
                return this.delegate.retainAll(collection);
            }

            @Override // java.util.Collection
            public final int size() {
                return this.delegate.size();
            }

            @Override // java.util.Collection
            public final Object[] toArray() {
                return this.delegate.toArray();
            }

            @Override // java.util.Collection
            public final <T> T[] toArray(T[] tArr) {
                return (T[]) this.delegate.toArray(tArr);
            }

            public final String toString() {
                return this.delegate.toString();
            }
        }

        public static class MutatabilityAwareIterator<E> implements Iterator<E> {
            public final Iterator<E> delegate;
            public final MapField mutabilityOracle;

            public MutatabilityAwareIterator(MapField mapField, Iterator it) {
                this.mutabilityOracle = mapField;
                this.delegate = it;
            }

            public final boolean equals(Object obj) {
                return this.delegate.equals(obj);
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.delegate.hasNext();
            }

            public final int hashCode() {
                return this.delegate.hashCode();
            }

            @Override // java.util.Iterator
            public final E next() {
                return this.delegate.next();
            }

            @Override // java.util.Iterator
            public final void remove() {
                this.mutabilityOracle.ensureMutable();
                this.delegate.remove();
            }

            public final String toString() {
                return this.delegate.toString();
            }
        }

        public static class MutatabilityAwareSet<E> implements Set<E> {
            public final Set<E> delegate;
            public final MapField mutabilityOracle;

            public MutatabilityAwareSet(MapField mapField, Set set) {
                this.mutabilityOracle = mapField;
                this.delegate = set;
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean add(E e2) {
                this.mutabilityOracle.ensureMutable();
                return this.delegate.add(e2);
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean addAll(Collection<? extends E> collection) {
                this.mutabilityOracle.ensureMutable();
                return this.delegate.addAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public final void clear() {
                this.mutabilityOracle.ensureMutable();
                this.delegate.clear();
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean contains(Object obj) {
                return this.delegate.contains(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean containsAll(Collection<?> collection) {
                return this.delegate.containsAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean equals(Object obj) {
                return this.delegate.equals(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public final int hashCode() {
                return this.delegate.hashCode();
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean isEmpty() {
                return this.delegate.isEmpty();
            }

            @Override // java.util.Set, java.util.Collection, java.lang.Iterable
            public final Iterator<E> iterator() {
                return new MutatabilityAwareIterator(this.mutabilityOracle, this.delegate.iterator());
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean remove(Object obj) {
                this.mutabilityOracle.ensureMutable();
                return this.delegate.remove(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean removeAll(Collection<?> collection) {
                this.mutabilityOracle.ensureMutable();
                return this.delegate.removeAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean retainAll(Collection<?> collection) {
                this.mutabilityOracle.ensureMutable();
                return this.delegate.retainAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public final int size() {
                return this.delegate.size();
            }

            @Override // java.util.Set, java.util.Collection
            public final Object[] toArray() {
                return this.delegate.toArray();
            }

            @Override // java.util.Set, java.util.Collection
            public final <T> T[] toArray(T[] tArr) {
                return (T[]) this.delegate.toArray(tArr);
            }

            public final String toString() {
                return this.delegate.toString();
            }
        }

        public MutatabilityAwareMap(MapField mapField, Map map) {
            this.mutabilityOracle = mapField;
            this.delegate = map;
        }

        @Override // java.util.Map
        public final void clear() {
            this.mutabilityOracle.ensureMutable();
            this.delegate.clear();
        }

        @Override // java.util.Map
        public final boolean containsKey(Object obj) {
            return this.delegate.containsKey(obj);
        }

        @Override // java.util.Map
        public final boolean containsValue(Object obj) {
            return this.delegate.containsValue(obj);
        }

        @Override // java.util.Map
        public final Set<Map.Entry<K, V>> entrySet() {
            return new MutatabilityAwareSet(this.mutabilityOracle, this.delegate.entrySet());
        }

        @Override // java.util.Map
        public final boolean equals(Object obj) {
            return this.delegate.equals(obj);
        }

        @Override // java.util.Map
        public final V get(Object obj) {
            return this.delegate.get(obj);
        }

        @Override // java.util.Map
        public final int hashCode() {
            return this.delegate.hashCode();
        }

        @Override // java.util.Map
        public final boolean isEmpty() {
            return this.delegate.isEmpty();
        }

        @Override // java.util.Map
        public final Set<K> keySet() {
            return new MutatabilityAwareSet(this.mutabilityOracle, this.delegate.keySet());
        }

        @Override // java.util.Map
        public final V put(K k2, V v2) {
            this.mutabilityOracle.ensureMutable();
            Internal.checkNotNull(k2);
            Internal.checkNotNull(v2);
            return this.delegate.put(k2, v2);
        }

        @Override // java.util.Map
        public final void putAll(Map<? extends K, ? extends V> map) {
            this.mutabilityOracle.ensureMutable();
            for (K k2 : map.keySet()) {
                Internal.checkNotNull(k2);
                Internal.checkNotNull(map.get(k2));
            }
            this.delegate.putAll(map);
        }

        @Override // java.util.Map
        public final V remove(Object obj) {
            this.mutabilityOracle.ensureMutable();
            return this.delegate.remove(obj);
        }

        @Override // java.util.Map
        public final int size() {
            return this.delegate.size();
        }

        public final String toString() {
            return this.delegate.toString();
        }

        @Override // java.util.Map
        public final Collection<V> values() {
            return new MutatabilityAwareCollection(this.mutabilityOracle, this.delegate.values());
        }
    }

    public enum StorageMode {
        MAP,
        LIST,
        BOTH
    }

    public MapField(MapEntry<K, V> mapEntry, StorageMode storageMode, Map<K, V> map) {
        this(new ImmutableMessageConverter(mapEntry), storageMode, map);
    }

    public MapField(Converter<K, V> converter, StorageMode storageMode, Map<K, V> map) {
        this.converter = converter;
        this.isMutable = true;
        this.mode = storageMode;
        this.mapData = new MutatabilityAwareMap<>(this, map);
        this.listData = null;
    }

    public static <K, V> MapField<K, V> emptyMapField(MapEntry<K, V> mapEntry) {
        return new MapField<>(mapEntry, StorageMode.MAP, Collections.EMPTY_MAP);
    }

    public static <K, V> MapField<K, V> newMapField(MapEntry<K, V> mapEntry) {
        return new MapField<>(mapEntry, StorageMode.MAP, new LinkedHashMap());
    }

    public final void clear() {
        this.mapData = new MutatabilityAwareMap<>(this, new LinkedHashMap());
        this.mode = StorageMode.MAP;
    }

    public final MutatabilityAwareMap convertListToMap(ArrayList arrayList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Message message = (Message) it.next();
            ((ImmutableMessageConverter) this.converter).getClass();
            MapEntry mapEntry = (MapEntry) message;
            linkedHashMap.put(mapEntry.key, mapEntry.value);
        }
        return new MutatabilityAwareMap(this, linkedHashMap);
    }

    public final ArrayList convertMapToList(MutatabilityAwareMap mutatabilityAwareMap) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((MutatabilityAwareMap.MutatabilityAwareSet) mutatabilityAwareMap.entrySet()).iterator();
        while (true) {
            Iterator<E> it2 = ((MutatabilityAwareMap.MutatabilityAwareIterator) it).delegate;
            if (!it2.hasNext()) {
                return arrayList;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            K k2 = (K) entry.getKey();
            V v2 = (V) entry.getValue();
            MapEntry.Builder<K, V> builderNewBuilderForType = ((ImmutableMessageConverter) this.converter).defaultEntry.newBuilderForType();
            builderNewBuilderForType.key = k2;
            builderNewBuilderForType.hasKey = true;
            builderNewBuilderForType.value = v2;
            builderNewBuilderForType.hasValue = true;
            arrayList.add(new MapEntry(builderNewBuilderForType.metadata, k2, v2));
        }
    }

    public final MapField<K, V> copy() {
        return new MapField<>(this.converter, StorageMode.MAP, MapFieldLite.copy((Map) getMap()));
    }

    public final void ensureMutable() {
        if (!this.isMutable) {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof MapField) {
            return MapFieldLite.equals((Map) getMap(), (Map) ((MapField) obj).getMap());
        }
        return false;
    }

    public final List<Message> getList() {
        StorageMode storageMode = this.mode;
        StorageMode storageMode2 = StorageMode.MAP;
        if (storageMode == storageMode2) {
            synchronized (this) {
                try {
                    if (this.mode == storageMode2) {
                        this.listData = convertMapToList(this.mapData);
                        this.mode = StorageMode.BOTH;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Collections.unmodifiableList(this.listData);
    }

    public final Map<K, V> getMap() {
        StorageMode storageMode = this.mode;
        StorageMode storageMode2 = StorageMode.LIST;
        if (storageMode == storageMode2) {
            synchronized (this) {
                try {
                    if (this.mode == storageMode2) {
                        this.mapData = convertListToMap(this.listData);
                        this.mode = StorageMode.BOTH;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Collections.unmodifiableMap(this.mapData);
    }

    public final List<Message> getMutableList() {
        StorageMode storageMode = this.mode;
        StorageMode storageMode2 = StorageMode.LIST;
        if (storageMode != storageMode2) {
            if (this.mode == StorageMode.MAP) {
                this.listData = convertMapToList(this.mapData);
            }
            this.mapData = null;
            this.mode = storageMode2;
        }
        return this.listData;
    }

    public final MutatabilityAwareMap getMutableMap() {
        StorageMode storageMode = this.mode;
        StorageMode storageMode2 = StorageMode.MAP;
        if (storageMode != storageMode2) {
            if (this.mode == StorageMode.LIST) {
                this.mapData = convertListToMap(this.listData);
            }
            this.listData = null;
            this.mode = storageMode2;
        }
        return this.mapData;
    }

    public final int hashCode() {
        return MapFieldLite.calculateHashCodeForMap(getMap());
    }

    public final void mergeFrom(MapField<K, V> mapField) {
        getMutableMap().putAll(MapFieldLite.copy((Map) mapField.getMap()));
    }
}
