package dagger.internal;

import dagger.Lazy;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes19.dex */
public final class MapProviderLazyFactory<K, V> extends AbstractMapFactory<K, V, Provider<Lazy<V>>> {
    private static final Provider<Map<Object, Object>> EMPTY = InstanceFactory.create(Collections.EMPTY_MAP);

    public static final class Builder<K, V> extends AbstractMapFactory.Builder<K, V, Provider<Lazy<V>>> {
        private Builder(int i2) {
            super(i2);
        }

        public MapProviderLazyFactory<K, V> build() {
            return new MapProviderLazyFactory<>(this.map);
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
        public Builder<K, V> putAll(Provider<Map<K, Provider<Lazy<V>>>> provider) {
            super.putAll((Provider) provider);
            return this;
        }

        @Deprecated
        public Builder<K, V> putAll(javax.inject.Provider<Map<K, Provider<Lazy<V>>>> provider) {
            return putAll((Provider) Providers.asDaggerProvider(provider));
        }
    }

    private MapProviderLazyFactory(Map<K, Provider<V>> map) {
        super(map);
    }

    public static <K, V> Builder<K, V> builder(int i2) {
        return new Builder<>(i2);
    }

    public static <K, V> Provider<Map<K, Provider<Lazy<V>>>> emptyMapProvider() {
        return (Provider<Map<K, Provider<Lazy<V>>>>) EMPTY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Lazy lambda$get$0(Map.Entry entry) {
        return DoubleCheck.lazy((Provider) entry.getValue());
    }

    @Override // javax.inject.Provider
    public Map<K, Provider<Lazy<V>>> get() {
        LinkedHashMap linkedHashMapNewLinkedHashMapWithExpectedSize = DaggerCollections.newLinkedHashMapWithExpectedSize(contributingMap().size());
        for (final Map.Entry<K, Provider<V>> entry : contributingMap().entrySet()) {
            linkedHashMapNewLinkedHashMapWithExpectedSize.put(entry.getKey(), new Provider() { // from class: dagger.internal.MapProviderLazyFactory$$ExternalSyntheticLambda0
                @Override // javax.inject.Provider
                public final Object get() {
                    return MapProviderLazyFactory.lambda$get$0(entry);
                }
            });
        }
        return Collections.unmodifiableMap(linkedHashMapNewLinkedHashMapWithExpectedSize);
    }
}
