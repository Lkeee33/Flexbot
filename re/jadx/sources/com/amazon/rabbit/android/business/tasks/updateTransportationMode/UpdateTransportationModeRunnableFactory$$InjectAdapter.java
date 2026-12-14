package com.amazon.rabbit.android.business.tasks.updateTransportationMode;

import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class UpdateTransportationModeRunnableFactory$$InjectAdapter extends Binding<UpdateTransportationModeRunnableFactory> implements Provider<UpdateTransportationModeRunnableFactory> {
    private Binding<Provider<UpdateTransportationModeRequestExecutor>> updateTransportationModeRequestExecutorProvider;

    public UpdateTransportationModeRunnableFactory$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.tasks.updateTransportationMode.UpdateTransportationModeRunnableFactory", "members/com.amazon.rabbit.android.business.tasks.updateTransportationMode.UpdateTransportationModeRunnableFactory", false, UpdateTransportationModeRunnableFactory.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.updateTransportationModeRequestExecutorProvider = linker.requestBinding("javax.inject.Provider<com.amazon.rabbit.android.business.tasks.updateTransportationMode.UpdateTransportationModeRequestExecutor>", UpdateTransportationModeRunnableFactory.class, UpdateTransportationModeRunnableFactory$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public UpdateTransportationModeRunnableFactory get() {
        return new UpdateTransportationModeRunnableFactory(this.updateTransportationModeRequestExecutorProvider.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.updateTransportationModeRequestExecutorProvider);
    }
}
