package com.amazon.rabbit.android.data.cache;

import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AddressCache$$InjectAdapter extends Binding<AddressCache> implements Provider<AddressCache>, MembersInjector<AddressCache> {
    private Binding<BaseCache> supertype;

    public AddressCache$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.cache.AddressCache", "members/com.amazon.rabbit.android.data.cache.AddressCache", true, AddressCache.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.supertype = linker.requestBinding("members/com.amazon.rabbit.android.data.cache.BaseCache", AddressCache.class, AddressCache$$InjectAdapter.class.getClassLoader(), false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public AddressCache get() {
        AddressCache addressCache = new AddressCache();
        injectMembers(addressCache);
        return addressCache;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.supertype);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(AddressCache addressCache) {
        this.supertype.injectMembers(addressCache);
    }
}
