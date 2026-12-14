package com.amazon.flex.scheduling.reservations.workschedule.presentation;

import com.amazon.flex.scheduling.data.ApplicationIntentsProvider;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes24.dex */
public final class RDSSubstitutionAlertConfigurator$$InjectAdapter extends Binding<RDSSubstitutionAlertConfigurator> implements Provider<RDSSubstitutionAlertConfigurator> {
    private Binding<ApplicationIntentsProvider> applicationIntentsProvider;

    public RDSSubstitutionAlertConfigurator$$InjectAdapter() {
        super("com.amazon.flex.scheduling.reservations.workschedule.presentation.RDSSubstitutionAlertConfigurator", "members/com.amazon.flex.scheduling.reservations.workschedule.presentation.RDSSubstitutionAlertConfigurator", false, RDSSubstitutionAlertConfigurator.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.applicationIntentsProvider = linker.requestBinding("com.amazon.flex.scheduling.data.ApplicationIntentsProvider", RDSSubstitutionAlertConfigurator.class, RDSSubstitutionAlertConfigurator$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RDSSubstitutionAlertConfigurator get() {
        return new RDSSubstitutionAlertConfigurator(this.applicationIntentsProvider.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.applicationIntentsProvider);
    }
}
