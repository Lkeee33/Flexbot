package com.amazon.rabbit.lse;

import com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class LSEModeGatingManagerImpl$$InjectAdapter extends Binding<LSEModeGatingManagerImpl> implements Provider<LSEModeGatingManagerImpl> {
    private Binding<WeblabMinimumTreatmentValidator> minimumTreatmentValidator;

    public LSEModeGatingManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.lse.LSEModeGatingManagerImpl", "members/com.amazon.rabbit.lse.LSEModeGatingManagerImpl", false, LSEModeGatingManagerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.minimumTreatmentValidator = linker.requestBinding("com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator", LSEModeGatingManagerImpl.class, LSEModeGatingManagerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LSEModeGatingManagerImpl get() {
        return new LSEModeGatingManagerImpl(this.minimumTreatmentValidator.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.minimumTreatmentValidator);
    }
}
