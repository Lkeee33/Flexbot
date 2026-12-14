package com.amazon.rabbit.returns;

import com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class ReturnsPolicyGatingManagerImpl$$InjectAdapter extends Binding<ReturnsPolicyGatingManagerImpl> implements Provider<ReturnsPolicyGatingManagerImpl> {
    private Binding<WeblabMinimumTreatmentValidator> minimumTreatmentValidator;

    public ReturnsPolicyGatingManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.returns.ReturnsPolicyGatingManagerImpl", "members/com.amazon.rabbit.returns.ReturnsPolicyGatingManagerImpl", false, ReturnsPolicyGatingManagerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.minimumTreatmentValidator = linker.requestBinding("com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator", ReturnsPolicyGatingManagerImpl.class, ReturnsPolicyGatingManagerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ReturnsPolicyGatingManagerImpl get() {
        return new ReturnsPolicyGatingManagerImpl(this.minimumTreatmentValidator.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.minimumTreatmentValidator);
    }
}
