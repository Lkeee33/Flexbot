package com.amazon.rabbit.android.presentation.pickup.fsm;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class FSMPickupStore$$InjectAdapter extends Binding<FSMPickupStore> implements Provider<FSMPickupStore> {
    private Binding<Context> context;

    public FSMPickupStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.pickup.fsm.FSMPickupStore", "members/com.amazon.rabbit.android.presentation.pickup.fsm.FSMPickupStore", true, FSMPickupStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", FSMPickupStore.class, FSMPickupStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public FSMPickupStore get() {
        return new FSMPickupStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
