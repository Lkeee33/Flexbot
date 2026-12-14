package com.amazon.rabbit.android.delivery;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class DoorstepInteractionGate$$InjectAdapter extends Binding<DoorstepInteractionGate> implements Provider<DoorstepInteractionGate> {
    private Binding<WeblabManager> weblabManager;

    public DoorstepInteractionGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.delivery.DoorstepInteractionGate", "members/com.amazon.rabbit.android.delivery.DoorstepInteractionGate", false, DoorstepInteractionGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", DoorstepInteractionGate.class, DoorstepInteractionGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DoorstepInteractionGate get() {
        return new DoorstepInteractionGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
