package com.amazon.rabbit.android.onroad.core.gatherease;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class GatherEaseStoreImpl$$InjectAdapter extends Binding<GatherEaseStoreImpl> implements Provider<GatherEaseStoreImpl> {
    private Binding<Context> context;

    public GatherEaseStoreImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.core.gatherease.GatherEaseStoreImpl", "members/com.amazon.rabbit.android.onroad.core.gatherease.GatherEaseStoreImpl", true, GatherEaseStoreImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", GatherEaseStoreImpl.class, GatherEaseStoreImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public GatherEaseStoreImpl get() {
        return new GatherEaseStoreImpl(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
