package com.amazon.rabbit.android.onroad.deliverease;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class DeliverEaseStoreImpl$$InjectAdapter extends Binding<DeliverEaseStoreImpl> implements Provider<DeliverEaseStoreImpl> {
    private Binding<Context> context;

    public DeliverEaseStoreImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.deliverease.DeliverEaseStoreImpl", "members/com.amazon.rabbit.android.onroad.deliverease.DeliverEaseStoreImpl", true, DeliverEaseStoreImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", DeliverEaseStoreImpl.class, DeliverEaseStoreImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DeliverEaseStoreImpl get() {
        return new DeliverEaseStoreImpl(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
