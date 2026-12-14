package com.amazon.rabbit.pickup.enhancements;

import com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class PickupEnhancementsGatingManagerImpl$$InjectAdapter extends Binding<PickupEnhancementsGatingManagerImpl> implements Provider<PickupEnhancementsGatingManagerImpl> {
    private Binding<WeblabMinimumTreatmentValidator> minimumTreatmentValidator;

    public PickupEnhancementsGatingManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.pickup.enhancements.PickupEnhancementsGatingManagerImpl", "members/com.amazon.rabbit.pickup.enhancements.PickupEnhancementsGatingManagerImpl", false, PickupEnhancementsGatingManagerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.minimumTreatmentValidator = linker.requestBinding("com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator", PickupEnhancementsGatingManagerImpl.class, PickupEnhancementsGatingManagerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PickupEnhancementsGatingManagerImpl get() {
        return new PickupEnhancementsGatingManagerImpl(this.minimumTreatmentValidator.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.minimumTreatmentValidator);
    }
}
