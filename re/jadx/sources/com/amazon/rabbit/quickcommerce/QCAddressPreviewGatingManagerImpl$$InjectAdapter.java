package com.amazon.rabbit.quickcommerce;

import com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class QCAddressPreviewGatingManagerImpl$$InjectAdapter extends Binding<QCAddressPreviewGatingManagerImpl> implements Provider<QCAddressPreviewGatingManagerImpl> {
    private Binding<WeblabMinimumTreatmentValidator> minimumTreatmentValidator;

    public QCAddressPreviewGatingManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.quickcommerce.QCAddressPreviewGatingManagerImpl", "members/com.amazon.rabbit.quickcommerce.QCAddressPreviewGatingManagerImpl", false, QCAddressPreviewGatingManagerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.minimumTreatmentValidator = linker.requestBinding("com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator", QCAddressPreviewGatingManagerImpl.class, QCAddressPreviewGatingManagerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public QCAddressPreviewGatingManagerImpl get() {
        return new QCAddressPreviewGatingManagerImpl(this.minimumTreatmentValidator.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.minimumTreatmentValidator);
    }
}
