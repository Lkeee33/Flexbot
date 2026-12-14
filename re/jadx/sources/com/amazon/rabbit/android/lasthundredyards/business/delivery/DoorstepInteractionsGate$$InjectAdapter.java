package com.amazon.rabbit.android.lasthundredyards.business.delivery;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class DoorstepInteractionsGate$$InjectAdapter extends Binding<DoorstepInteractionsGate> implements Provider<DoorstepInteractionsGate> {
    private Binding<WeblabManager> weblabManager;

    public DoorstepInteractionsGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.lasthundredyards.business.delivery.DoorstepInteractionsGate", "members/com.amazon.rabbit.android.lasthundredyards.business.delivery.DoorstepInteractionsGate", false, DoorstepInteractionsGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", DoorstepInteractionsGate.class, DoorstepInteractionsGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DoorstepInteractionsGate get() {
        return new DoorstepInteractionsGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
