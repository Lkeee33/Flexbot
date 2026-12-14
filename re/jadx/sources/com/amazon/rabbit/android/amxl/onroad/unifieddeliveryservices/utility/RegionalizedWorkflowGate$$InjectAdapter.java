package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class RegionalizedWorkflowGate$$InjectAdapter extends Binding<RegionalizedWorkflowGate> implements Provider<RegionalizedWorkflowGate> {
    private Binding<WeblabManager> weblabManager;

    public RegionalizedWorkflowGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility.RegionalizedWorkflowGate", "members/com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility.RegionalizedWorkflowGate", false, RegionalizedWorkflowGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", RegionalizedWorkflowGate.class, RegionalizedWorkflowGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RegionalizedWorkflowGate get() {
        return new RegionalizedWorkflowGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
