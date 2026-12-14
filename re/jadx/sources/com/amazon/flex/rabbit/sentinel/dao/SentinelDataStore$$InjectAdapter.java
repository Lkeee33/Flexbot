package com.amazon.flex.rabbit.sentinel.dao;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes23.dex */
public final class SentinelDataStore$$InjectAdapter extends Binding<SentinelDataStore> implements Provider<SentinelDataStore> {
    private Binding<Context> context;

    public SentinelDataStore$$InjectAdapter() {
        super("com.amazon.flex.rabbit.sentinel.dao.SentinelDataStore", "members/com.amazon.flex.rabbit.sentinel.dao.SentinelDataStore", true, SentinelDataStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", SentinelDataStore.class, SentinelDataStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SentinelDataStore get() {
        return new SentinelDataStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
