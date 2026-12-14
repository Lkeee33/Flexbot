package com.amazon.rabbit.routeassignment;

import com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class AwfConfigRecoveryGatingManagerImpl$$InjectAdapter extends Binding<AwfConfigRecoveryGatingManagerImpl> implements Provider<AwfConfigRecoveryGatingManagerImpl> {
    private Binding<WeblabMinimumTreatmentValidator> minimumTreatmentValidator;

    public AwfConfigRecoveryGatingManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.routeassignment.AwfConfigRecoveryGatingManagerImpl", "members/com.amazon.rabbit.routeassignment.AwfConfigRecoveryGatingManagerImpl", false, AwfConfigRecoveryGatingManagerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.minimumTreatmentValidator = linker.requestBinding("com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator", AwfConfigRecoveryGatingManagerImpl.class, AwfConfigRecoveryGatingManagerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public AwfConfigRecoveryGatingManagerImpl get() {
        return new AwfConfigRecoveryGatingManagerImpl(this.minimumTreatmentValidator.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.minimumTreatmentValidator);
    }
}
