package com.amazon.rabbit.android.business.tasks.callcustomer;

import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class InitiateCallToCustomerRequestManagerImpl$$InjectAdapter extends Binding<InitiateCallToCustomerRequestManagerImpl> implements Provider<InitiateCallToCustomerRequestManagerImpl> {
    private Binding<InitiateCallToCustomerRunnableFactory> initiateCallToCustomerRunnableFactory;
    private Binding<Executor> threadPool;

    public InitiateCallToCustomerRequestManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.tasks.callcustomer.InitiateCallToCustomerRequestManagerImpl", "members/com.amazon.rabbit.android.business.tasks.callcustomer.InitiateCallToCustomerRequestManagerImpl", true, InitiateCallToCustomerRequestManagerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.threadPool = linker.requestBinding("java.util.concurrent.Executor", InitiateCallToCustomerRequestManagerImpl.class, InitiateCallToCustomerRequestManagerImpl$$InjectAdapter.class.getClassLoader());
        this.initiateCallToCustomerRunnableFactory = linker.requestBinding("com.amazon.rabbit.android.business.tasks.callcustomer.InitiateCallToCustomerRunnableFactory", InitiateCallToCustomerRequestManagerImpl.class, InitiateCallToCustomerRequestManagerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public InitiateCallToCustomerRequestManagerImpl get() {
        return new InitiateCallToCustomerRequestManagerImpl(this.threadPool.get(), this.initiateCallToCustomerRunnableFactory.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.threadPool);
        set.add(this.initiateCallToCustomerRunnableFactory);
    }
}
