package com.amazon.rabbit.pickup.statemachine.datasyncs;

import android.content.Context;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class PickupRefactorStateMachineDataSynchronizer$$InjectAdapter extends Binding<PickupRefactorStateMachineDataSynchronizer> implements Provider<PickupRefactorStateMachineDataSynchronizer>, MembersInjector<PickupRefactorStateMachineDataSynchronizer> {
    private Binding<Context> context;

    public PickupRefactorStateMachineDataSynchronizer$$InjectAdapter() {
        super("com.amazon.rabbit.pickup.statemachine.datasyncs.PickupRefactorStateMachineDataSynchronizer", "members/com.amazon.rabbit.pickup.statemachine.datasyncs.PickupRefactorStateMachineDataSynchronizer", false, PickupRefactorStateMachineDataSynchronizer.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", PickupRefactorStateMachineDataSynchronizer.class, PickupRefactorStateMachineDataSynchronizer$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PickupRefactorStateMachineDataSynchronizer get() {
        PickupRefactorStateMachineDataSynchronizer pickupRefactorStateMachineDataSynchronizer = new PickupRefactorStateMachineDataSynchronizer();
        injectMembers(pickupRefactorStateMachineDataSynchronizer);
        return pickupRefactorStateMachineDataSynchronizer;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.context);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(PickupRefactorStateMachineDataSynchronizer pickupRefactorStateMachineDataSynchronizer) {
        pickupRefactorStateMachineDataSynchronizer.context = this.context.get();
    }
}
