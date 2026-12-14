package com.amazon.rabbit.quickcommerce;

import com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class TezGatingManagerImpl$$InjectAdapter extends Binding<TezGatingManagerImpl> implements Provider<TezGatingManagerImpl> {
    private Binding<WeblabMinimumTreatmentValidator> minimumTreatmentValidator;

    public TezGatingManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.quickcommerce.TezGatingManagerImpl", "members/com.amazon.rabbit.quickcommerce.TezGatingManagerImpl", false, TezGatingManagerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.minimumTreatmentValidator = linker.requestBinding("com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator", TezGatingManagerImpl.class, TezGatingManagerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public TezGatingManagerImpl get() {
        return new TezGatingManagerImpl(this.minimumTreatmentValidator.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.minimumTreatmentValidator);
    }
}
