package com.amazon.rabbit.magicstop;

import com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class MagicStopGenerationImprovementsGatingManagerImpl$$InjectAdapter extends Binding<MagicStopGenerationImprovementsGatingManagerImpl> implements Provider<MagicStopGenerationImprovementsGatingManagerImpl> {
    private Binding<WeblabMinimumTreatmentValidator> minimumTreatmentValidator;

    public MagicStopGenerationImprovementsGatingManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.magicstop.MagicStopGenerationImprovementsGatingManagerImpl", "members/com.amazon.rabbit.magicstop.MagicStopGenerationImprovementsGatingManagerImpl", false, MagicStopGenerationImprovementsGatingManagerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.minimumTreatmentValidator = linker.requestBinding("com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator", MagicStopGenerationImprovementsGatingManagerImpl.class, MagicStopGenerationImprovementsGatingManagerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public MagicStopGenerationImprovementsGatingManagerImpl get() {
        return new MagicStopGenerationImprovementsGatingManagerImpl(this.minimumTreatmentValidator.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.minimumTreatmentValidator);
    }
}
