package com.amazon.rabbit.android.business.tasks.callAgent;

import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class InitiateCallToAgentRequestManagerImpl$$InjectAdapter extends Binding<InitiateCallToAgentRequestManagerImpl> implements Provider<InitiateCallToAgentRequestManagerImpl> {
    private Binding<InitiateCallToAgentRunnableFactory> initiateCallToAgentRunnableFactory;
    private Binding<Executor> threadPool;

    public InitiateCallToAgentRequestManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.tasks.callAgent.InitiateCallToAgentRequestManagerImpl", "members/com.amazon.rabbit.android.business.tasks.callAgent.InitiateCallToAgentRequestManagerImpl", true, InitiateCallToAgentRequestManagerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.threadPool = linker.requestBinding("java.util.concurrent.Executor", InitiateCallToAgentRequestManagerImpl.class, InitiateCallToAgentRequestManagerImpl$$InjectAdapter.class.getClassLoader());
        this.initiateCallToAgentRunnableFactory = linker.requestBinding("com.amazon.rabbit.android.business.tasks.callAgent.InitiateCallToAgentRunnableFactory", InitiateCallToAgentRequestManagerImpl.class, InitiateCallToAgentRequestManagerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public InitiateCallToAgentRequestManagerImpl get() {
        return new InitiateCallToAgentRequestManagerImpl(this.threadPool.get(), this.initiateCallToAgentRunnableFactory.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.threadPool);
        set.add(this.initiateCallToAgentRunnableFactory);
    }
}
