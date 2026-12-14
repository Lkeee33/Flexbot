package com.amazon.rabbit.routeassignment;

import com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class AwfResponseRecoveryGatingManagerImpl$$InjectAdapter extends Binding<AwfResponseRecoveryGatingManagerImpl> implements Provider<AwfResponseRecoveryGatingManagerImpl> {
    private Binding<WeblabMinimumTreatmentValidator> minimumTreatmentValidator;

    public AwfResponseRecoveryGatingManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.routeassignment.AwfResponseRecoveryGatingManagerImpl", "members/com.amazon.rabbit.routeassignment.AwfResponseRecoveryGatingManagerImpl", false, AwfResponseRecoveryGatingManagerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.minimumTreatmentValidator = linker.requestBinding("com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator", AwfResponseRecoveryGatingManagerImpl.class, AwfResponseRecoveryGatingManagerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public AwfResponseRecoveryGatingManagerImpl get() {
        return new AwfResponseRecoveryGatingManagerImpl(this.minimumTreatmentValidator.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.minimumTreatmentValidator);
    }
}
