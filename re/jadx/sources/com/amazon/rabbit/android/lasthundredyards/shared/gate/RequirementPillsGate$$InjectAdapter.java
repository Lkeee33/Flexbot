package com.amazon.rabbit.android.lasthundredyards.shared.gate;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class RequirementPillsGate$$InjectAdapter extends Binding<RequirementPillsGate> implements Provider<RequirementPillsGate> {
    private Binding<WeblabManager> weblabManager;

    public RequirementPillsGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.lasthundredyards.shared.gate.RequirementPillsGate", "members/com.amazon.rabbit.android.lasthundredyards.shared.gate.RequirementPillsGate", false, RequirementPillsGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", RequirementPillsGate.class, RequirementPillsGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RequirementPillsGate get() {
        return new RequirementPillsGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
