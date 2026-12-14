package com.amazon.nebulasdk.gate;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class NebulaKgsYatagarasuGate$$InjectAdapter extends Binding<NebulaKgsYatagarasuGate> implements Provider<NebulaKgsYatagarasuGate> {
    private Binding<WeblabManager> weblabManager;

    public NebulaKgsYatagarasuGate$$InjectAdapter() {
        super("com.amazon.nebulasdk.gate.NebulaKgsYatagarasuGate", "members/com.amazon.nebulasdk.gate.NebulaKgsYatagarasuGate", false, NebulaKgsYatagarasuGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", NebulaKgsYatagarasuGate.class, NebulaKgsYatagarasuGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public NebulaKgsYatagarasuGate get() {
        return new NebulaKgsYatagarasuGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
