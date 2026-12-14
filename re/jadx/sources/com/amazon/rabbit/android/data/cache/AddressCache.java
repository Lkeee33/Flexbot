package com.amazon.rabbit.android.data.cache;

import com.amazon.rabbit.android.data.stops.model.Address;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.LocalCache;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
public class AddressCache extends BaseCache<String, Address> {
    private static final int MAXIMUM_SIZE = 1000;

    @Inject
    public AddressCache() {
        CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
        cacheBuilderNewBuilder.getClass();
        cacheBuilderNewBuilder.setValueStrength(LocalCache.Strength.SOFT);
        cacheBuilderNewBuilder.maximumSize(1000L);
        this.mCache = cacheBuilderNewBuilder.build();
    }

    public void storeAddress(Address address) {
        put(address.getAddressId(), address);
    }
}
