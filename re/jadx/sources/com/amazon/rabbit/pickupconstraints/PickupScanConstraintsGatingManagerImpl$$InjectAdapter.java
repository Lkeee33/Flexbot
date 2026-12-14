package com.amazon.rabbit.pickupconstraints;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class PickupScanConstraintsGatingManagerImpl$$InjectAdapter extends Binding<PickupScanConstraintsGatingManagerImpl> implements Provider<PickupScanConstraintsGatingManagerImpl> {
    private Binding<WeblabManager> weblabManager;

    public PickupScanConstraintsGatingManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.pickupconstraints.PickupScanConstraintsGatingManagerImpl", "members/com.amazon.rabbit.pickupconstraints.PickupScanConstraintsGatingManagerImpl", false, PickupScanConstraintsGatingManagerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", PickupScanConstraintsGatingManagerImpl.class, PickupScanConstraintsGatingManagerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PickupScanConstraintsGatingManagerImpl get() {
        return new PickupScanConstraintsGatingManagerImpl(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
