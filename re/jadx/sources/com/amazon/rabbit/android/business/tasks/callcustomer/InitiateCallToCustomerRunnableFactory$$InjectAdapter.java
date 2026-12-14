package com.amazon.rabbit.android.business.tasks.callcustomer;

import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class InitiateCallToCustomerRunnableFactory$$InjectAdapter extends Binding<InitiateCallToCustomerRunnableFactory> implements Provider<InitiateCallToCustomerRunnableFactory> {
    private Binding<Provider<InitiateCallToCustomerRequestExecutor>> initiateCallToCustomerRequestExecutorProvider;

    public InitiateCallToCustomerRunnableFactory$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.tasks.callcustomer.InitiateCallToCustomerRunnableFactory", "members/com.amazon.rabbit.android.business.tasks.callcustomer.InitiateCallToCustomerRunnableFactory", false, InitiateCallToCustomerRunnableFactory.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.initiateCallToCustomerRequestExecutorProvider = linker.requestBinding("javax.inject.Provider<com.amazon.rabbit.android.business.tasks.callcustomer.InitiateCallToCustomerRequestExecutor>", InitiateCallToCustomerRunnableFactory.class, InitiateCallToCustomerRunnableFactory$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public InitiateCallToCustomerRunnableFactory get() {
        return new InitiateCallToCustomerRunnableFactory(this.initiateCallToCustomerRequestExecutorProvider.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.initiateCallToCustomerRequestExecutorProvider);
    }
}
