package com.amazon.rabbit.android.data.cache;

import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class TransportRequestCache$$InjectAdapter extends Binding<TransportRequestCache> implements Provider<TransportRequestCache>, MembersInjector<TransportRequestCache> {
    private Binding<BaseCache> supertype;

    public TransportRequestCache$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.cache.TransportRequestCache", "members/com.amazon.rabbit.android.data.cache.TransportRequestCache", true, TransportRequestCache.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.supertype = linker.requestBinding("members/com.amazon.rabbit.android.data.cache.BaseCache", TransportRequestCache.class, TransportRequestCache$$InjectAdapter.class.getClassLoader(), false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public TransportRequestCache get() {
        TransportRequestCache transportRequestCache = new TransportRequestCache();
        injectMembers(transportRequestCache);
        return transportRequestCache;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.supertype);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(TransportRequestCache transportRequestCache) {
        this.supertype.injectMembers(transportRequestCache);
    }
}
