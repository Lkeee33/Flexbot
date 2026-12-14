package com.amazon.rabbit.android.util;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
public final class VirtualPickupStore$$InjectAdapter extends Binding<VirtualPickupStore> implements Provider<VirtualPickupStore> {
    private Binding<Context> context;

    public VirtualPickupStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.util.VirtualPickupStore", "members/com.amazon.rabbit.android.util.VirtualPickupStore", true, VirtualPickupStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", VirtualPickupStore.class, VirtualPickupStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public VirtualPickupStore get() {
        return new VirtualPickupStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
