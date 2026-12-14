package dagger.internal;

import dagger.Lazy;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes19.dex */
public final class MapLazyFactory<K, V> extends AbstractMapFactory<K, V, Lazy<V>> {
    private static final Provider<Map<Object, Object>> EMPTY = InstanceFactory.create(Collections.EMPTY_MAP);

    public static final class Builder<K, V> extends AbstractMapFactory.Builder<K, V, Lazy<V>> {
        private Builder(int i2) {
            super(i2);
        }

        public MapLazyFactory<K, V> build() {
            return new MapLazyFactory<>(this.map);
        }

        @Override // dagger.internal.AbstractMapFactory.Builder
        public Builder<K, V> put(K k2, Provider<V> provider) {
            super.put((Object) k2, (Provider) provider);
            return this;
        }

        @Deprecated
        public Builder<K, V> put(K k2, javax.inject.Provider<V> provider) {
            return put((Object) k2, (Provider) Providers.asDaggerProvider(provider));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // dagger.internal.AbstractMapFactory.Builder
        public Builder<K, V> putAll(Provider<Map<K, Lazy<V>>> provider) {
            super.putAll((Provider) provider);
            return this;
        }

        @Deprecated
        public Builder<K, V> putAll(javax.inject.Provider<Map<K, Lazy<V>>> provider) {
            return putAll((Provider) Providers.asDaggerProvider(provider));
        }
    }

    private MapLazyFactory(Map<K, Provider<V>> map) {
        super(map);
    }

    public static <K, V> Builder<K, V> builder(int i2) {
        return new Builder<>(i2);
    }

    public static <K, V> Provider<Map<K, Lazy<V>>> emptyMapProvider() {
        return (Provider<Map<K, Lazy<V>>>) EMPTY;
    }

    @Override // javax.inject.Provider
    public Map<K, Lazy<V>> get() {
        LinkedHashMap linkedHashMapNewLinkedHashMapWithExpectedSize = DaggerCollections.newLinkedHashMapWithExpectedSize(contributingMap().size());
        for (Map.Entry<K, Provider<V>> entry : contributingMap().entrySet()) {
            linkedHashMapNewLinkedHashMapWithExpectedSize.put(entry.getKey(), DoubleCheck.lazy((Provider) entry.getValue()));
        }
        return Collections.unmodifiableMap(linkedHashMapNewLinkedHashMapWithExpectedSize);
    }
}
