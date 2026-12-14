package com.amazon.rabbit.naviguidance.gating;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class ModernNaviGuidancesGate$$InjectAdapter extends Binding<ModernNaviGuidancesGate> implements Provider<ModernNaviGuidancesGate> {
    private Binding<WeblabManager> weblabManager;

    public ModernNaviGuidancesGate$$InjectAdapter() {
        super("com.amazon.rabbit.naviguidance.gating.ModernNaviGuidancesGate", "members/com.amazon.rabbit.naviguidance.gating.ModernNaviGuidancesGate", false, ModernNaviGuidancesGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", ModernNaviGuidancesGate.class, ModernNaviGuidancesGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ModernNaviGuidancesGate get() {
        return new ModernNaviGuidancesGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
