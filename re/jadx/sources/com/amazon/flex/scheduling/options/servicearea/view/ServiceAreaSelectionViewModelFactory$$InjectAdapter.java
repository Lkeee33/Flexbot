package com.amazon.flex.scheduling.options.servicearea.view;

import com.amazon.flex.scheduling.options.servicearea.business.ServiceAreaSelectionMediator;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes23.dex */
public final class ServiceAreaSelectionViewModelFactory$$InjectAdapter extends Binding<ServiceAreaSelectionViewModelFactory> implements Provider<ServiceAreaSelectionViewModelFactory> {
    private Binding<ServiceAreaSelectionMediator> mediator;

    public ServiceAreaSelectionViewModelFactory$$InjectAdapter() {
        super("com.amazon.flex.scheduling.options.servicearea.view.ServiceAreaSelectionViewModelFactory", "members/com.amazon.flex.scheduling.options.servicearea.view.ServiceAreaSelectionViewModelFactory", false, ServiceAreaSelectionViewModelFactory.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mediator = linker.requestBinding("com.amazon.flex.scheduling.options.servicearea.business.ServiceAreaSelectionMediator", ServiceAreaSelectionViewModelFactory.class, ServiceAreaSelectionViewModelFactory$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ServiceAreaSelectionViewModelFactory get() {
        return new ServiceAreaSelectionViewModelFactory(this.mediator.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mediator);
    }
}
