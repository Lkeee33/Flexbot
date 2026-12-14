package com.amazon.rabbit.android.business.tasks.callAgent;

import com.amazon.rabbit.android.shared.callAgent.InitiateCallToAgentRequestExecutor;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class InitiateCallToAgentRunnableFactory$$InjectAdapter extends Binding<InitiateCallToAgentRunnableFactory> implements Provider<InitiateCallToAgentRunnableFactory> {
    private Binding<Provider<InitiateCallToAgentRequestExecutor>> initiateCallToAgentRequestExecutorProvider;

    public InitiateCallToAgentRunnableFactory$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.tasks.callAgent.InitiateCallToAgentRunnableFactory", "members/com.amazon.rabbit.android.business.tasks.callAgent.InitiateCallToAgentRunnableFactory", false, InitiateCallToAgentRunnableFactory.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.initiateCallToAgentRequestExecutorProvider = linker.requestBinding("javax.inject.Provider<com.amazon.rabbit.android.shared.callAgent.InitiateCallToAgentRequestExecutor>", InitiateCallToAgentRunnableFactory.class, InitiateCallToAgentRunnableFactory$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public InitiateCallToAgentRunnableFactory get() {
        return new InitiateCallToAgentRunnableFactory(this.initiateCallToAgentRequestExecutorProvider.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.initiateCallToAgentRequestExecutorProvider);
    }
}
