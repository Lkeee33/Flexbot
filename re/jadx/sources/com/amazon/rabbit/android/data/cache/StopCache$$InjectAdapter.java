package com.amazon.rabbit.android.data.cache;

import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StopCache$$InjectAdapter extends Binding<StopCache> implements Provider<StopCache>, MembersInjector<StopCache> {
    private Binding<BaseCache> supertype;

    public StopCache$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.cache.StopCache", "members/com.amazon.rabbit.android.data.cache.StopCache", true, StopCache.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.supertype = linker.requestBinding("members/com.amazon.rabbit.android.data.cache.BaseCache", StopCache.class, StopCache$$InjectAdapter.class.getClassLoader(), false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public StopCache get() {
        StopCache stopCache = new StopCache();
        injectMembers(stopCache);
        return stopCache;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.supertype);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(StopCache stopCache) {
        this.supertype.injectMembers(stopCache);
    }
}
