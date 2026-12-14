package com.amazon.flex.rabbit.sentinel.dao;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes23.dex */
public final class SentinelSessionSpecificDataStore$$InjectAdapter extends Binding<SentinelSessionSpecificDataStore> implements Provider<SentinelSessionSpecificDataStore> {
    private Binding<Context> context;

    public SentinelSessionSpecificDataStore$$InjectAdapter() {
        super("com.amazon.flex.rabbit.sentinel.dao.SentinelSessionSpecificDataStore", "members/com.amazon.flex.rabbit.sentinel.dao.SentinelSessionSpecificDataStore", true, SentinelSessionSpecificDataStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", SentinelSessionSpecificDataStore.class, SentinelSessionSpecificDataStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SentinelSessionSpecificDataStore get() {
        return new SentinelSessionSpecificDataStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
