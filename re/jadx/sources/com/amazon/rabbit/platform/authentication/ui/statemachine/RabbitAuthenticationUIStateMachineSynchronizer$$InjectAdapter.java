package com.amazon.rabbit.platform.authentication.ui.statemachine;

import android.content.Context;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class RabbitAuthenticationUIStateMachineSynchronizer$$InjectAdapter extends Binding<RabbitAuthenticationUIStateMachineSynchronizer> implements Provider<RabbitAuthenticationUIStateMachineSynchronizer>, MembersInjector<RabbitAuthenticationUIStateMachineSynchronizer> {
    private Binding<Context> context;

    public RabbitAuthenticationUIStateMachineSynchronizer$$InjectAdapter() {
        super("com.amazon.rabbit.platform.authentication.ui.statemachine.RabbitAuthenticationUIStateMachineSynchronizer", "members/com.amazon.rabbit.platform.authentication.ui.statemachine.RabbitAuthenticationUIStateMachineSynchronizer", false, RabbitAuthenticationUIStateMachineSynchronizer.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", RabbitAuthenticationUIStateMachineSynchronizer.class, RabbitAuthenticationUIStateMachineSynchronizer$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RabbitAuthenticationUIStateMachineSynchronizer get() {
        RabbitAuthenticationUIStateMachineSynchronizer rabbitAuthenticationUIStateMachineSynchronizer = new RabbitAuthenticationUIStateMachineSynchronizer();
        injectMembers(rabbitAuthenticationUIStateMachineSynchronizer);
        return rabbitAuthenticationUIStateMachineSynchronizer;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.context);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(RabbitAuthenticationUIStateMachineSynchronizer rabbitAuthenticationUIStateMachineSynchronizer) {
        rabbitAuthenticationUIStateMachineSynchronizer.context = this.context.get();
    }
}
